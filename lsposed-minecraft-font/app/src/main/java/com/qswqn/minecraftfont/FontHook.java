package com.qswqn.minecraftfont;

import android.app.Application;
import android.graphics.Typeface;
import android.widget.TextView;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.AndroidAppHelper;
import de.robv.android.xposed.XModuleResources;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public final class FontHook implements IXposedHookLoadPackage {
    private static final String MODULE_PACKAGE = "com.qswqn.minecraftfont";
    private static volatile Typeface minecraft;

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lp) {
        if (MODULE_PACKAGE.equals(lp.packageName)) return;
        try {
            XposedHelpers.findAndHookMethod(TextView.class, "setTypeface",
                Typeface.class, new de.robv.android.xposed.XC_MethodHook() {
                    @Override protected void beforeHookedMethod(MethodHookParam param) {
                        Typeface custom = loadFont();
                        if (custom != null && param.args[0] != null) {
                            param.args[0] = Typeface.create(custom,
                                ((Typeface)param.args[0]).getStyle());
                        }
                    }
                });
            XposedHelpers.findAndHookMethod(TextView.class, "setTypeface",
                Typeface.class, int.class, new de.robv.android.xposed.XC_MethodHook() {
                    @Override protected void beforeHookedMethod(MethodHookParam param) {
                        Typeface custom = loadFont();
                        if (custom != null) param.args[0] = Typeface.create(custom,
                            (Integer)param.args[1]);
                    }
                });
        } catch (Throwable t) {
            XposedBridge.log("MinecraftFont: hook failed in " + lp.packageName + ": " + t);
        }
    }

    private static Typeface loadFont() {
        if (minecraft != null) return minecraft;
        synchronized (FontHook.class) {
            if (minecraft != null) return minecraft;
            try {
                Application app = AndroidAppHelper.currentApplication();
                if (app == null) return null;
                String apk = app.getPackageManager()
                    .getApplicationInfo(MODULE_PACKAGE, 0).sourceDir;
                minecraft = Typeface.createFromAsset(
                    XModuleResources.createInstance(apk, null).getAssets(),
                    "Minecraft.ttf");
            } catch (Throwable t) {
                XposedBridge.log("MinecraftFont: cannot load bundled font: " + t);
            }
            return minecraft;
        }
    }
}
