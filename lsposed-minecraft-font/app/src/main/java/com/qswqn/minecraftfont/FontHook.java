package com.qswqn.minecraftfont;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public final class FontHook implements IXposedHookLoadPackage {
    private static final String MODULE_PACKAGE = "com.qswqn.minecraftfont";
    private static volatile Typeface minecraft;

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lp) {
        if (MODULE_PACKAGE.equals(lp.packageName)) return;
        try {
            XposedHelpers.findAndHookMethod(TextView.class, "setTypeface",
                Typeface.class, new XC_MethodHook() {
                    @Override protected void beforeHookedMethod(MethodHookParam param) {
                        TextView view = (TextView) param.thisObject;
                        Typeface custom = loadFont(view);
                        if (custom != null) {
                            Typeface original = (Typeface) param.args[0];
                            int style = original != null ? original.getStyle() : Typeface.NORMAL;
                            param.args[0] = Typeface.create(custom, style);
                        }
                    }
                });

            XposedHelpers.findAndHookMethod(TextView.class, "setTypeface",
                Typeface.class, int.class, new XC_MethodHook() {
                    @Override protected void beforeHookedMethod(MethodHookParam param) {
                        TextView view = (TextView) param.thisObject;
                        Typeface custom = loadFont(view);
                        if (custom != null) {
                            param.args[0] = Typeface.create(custom, (Integer) param.args[1]);
                        }
                    }
                });
            XposedBridge.log("MinecraftFont: hooks installed in " + lp.packageName);
        } catch (Throwable t) {
            XposedBridge.log("MinecraftFont: hook failed in " + lp.packageName + ": " + t);
        }
    }

    private static Typeface loadFont(TextView view) {
        if (minecraft != null) return minecraft;
        synchronized (FontHook.class) {
            if (minecraft != null) return minecraft;
            try {
                Context moduleContext = view.getContext().createPackageContext(
                    MODULE_PACKAGE, Context.CONTEXT_IGNORE_SECURITY);
                minecraft = Typeface.createFromAsset(moduleContext.getAssets(), "Minecraft.ttf");
                XposedBridge.log("MinecraftFont: Minecraft.ttf loaded successfully");
            } catch (Throwable t) {
                XposedBridge.log("MinecraftFont: cannot load bundled font: " + t);
            }
            return minecraft;
        }
    }
}
