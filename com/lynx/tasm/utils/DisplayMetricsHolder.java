package com.lynx.tasm.utils;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.Assertions;
import com.lynx.tasm.base.LLog;

/* loaded from: classes32.dex */
public class DisplayMetricsHolder {
    public static boolean hasNativeUpdateDeviceInfo = false;
    public static boolean isCacheInvalid = false;
    public static int sOrientation = -1;
    public static float sScaleDensity = -1.0f;
    public static DisplayMetrics sScreenDisplayMetrics;
    public static DisplayMetrics sWindowDisplayMetrics;

    public static native void nativeUpdateDevice(int i, int i2, float f);

    public static DisplayMetrics getScreenDisplayMetrics() {
        synchronized (DisplayMetricsHolder.class) {
            if (sScreenDisplayMetrics == null) {
                return null;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            displayMetrics.setTo(sScreenDisplayMetrics);
            return displayMetrics;
        }
    }

    public static DisplayMetrics getWindowDisplayMetrics() {
        synchronized (DisplayMetricsHolder.class) {
            if (sWindowDisplayMetrics == null) {
                return null;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            displayMetrics.setTo(sWindowDisplayMetrics);
            return displayMetrics;
        }
    }

    public static boolean updateOrInitDisplayMetrics(Context context) {
        return updateOrInitDisplayMetrics(context, null);
    }

    public static boolean isScaleDensityChange(DisplayMetrics displayMetrics) {
        if (sScaleDensity != displayMetrics.scaledDensity) {
            return true;
        }
        return false;
    }

    public static boolean isDensityChanged(Float f) {
        DisplayMetrics displayMetrics = sScreenDisplayMetrics;
        if (displayMetrics != null && f != null && displayMetrics.density != f.floatValue()) {
            return true;
        }
        return false;
    }

    public static boolean isOrientationChanged(Context context) {
        if (sOrientation != context.getResources().getConfiguration().orientation) {
            return true;
        }
        return false;
    }

    public static void setScreenDisplayMetrics(DisplayMetrics displayMetrics) {
        boolean zIsNativeLibraryLoaded = LynxEnv.inst().isNativeLibraryLoaded();
        synchronized (DisplayMetricsHolder.class) {
            sScreenDisplayMetrics = displayMetrics;
            if (zIsNativeLibraryLoaded) {
                hasNativeUpdateDeviceInfo = true;
                nativeUpdateDevice(displayMetrics.widthPixels, displayMetrics.heightPixels, displayMetrics.density);
            }
        }
    }

    public static void setWindowDisplayMetrics(DisplayMetrics displayMetrics) {
        synchronized (DisplayMetricsHolder.class) {
            if (sWindowDisplayMetrics == null) {
                sWindowDisplayMetrics = new DisplayMetrics();
            }
            sWindowDisplayMetrics.setTo(displayMetrics);
        }
    }

    public static void updateCurrentProps(Context context) {
        sScaleDensity = context.getResources().getDisplayMetrics().scaledDensity;
        sOrientation = context.getResources().getConfiguration().orientation;
    }

    public static DisplayMetrics getRealScreenDisplayMetrics(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (getWindowDisplayMetrics() != null) {
            displayMetrics.setTo(getWindowDisplayMetrics());
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Assertions.assertNotNull(windowManager, "WindowManager is null!");
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        return displayMetrics;
    }

    public static void updateScreenDisplayMetrics(Context context, Float f) {
        DisplayMetrics realScreenDisplayMetrics = getRealScreenDisplayMetrics(context);
        if (f != null) {
            realScreenDisplayMetrics.density = f.floatValue();
        }
        setScreenDisplayMetrics(realScreenDisplayMetrics);
    }

    public static void updateDisplayMetrics(int i, int i2) {
        synchronized (DisplayMetricsHolder.class) {
            isCacheInvalid = true;
            DisplayMetrics displayMetrics = sWindowDisplayMetrics;
            if (displayMetrics != null) {
                displayMetrics.widthPixels = i;
                displayMetrics.heightPixels = i2;
            }
            DisplayMetrics displayMetrics2 = sScreenDisplayMetrics;
            if (displayMetrics2 != null) {
                displayMetrics2.widthPixels = i;
                displayMetrics2.heightPixels = i2;
            }
        }
    }

    public static void updateWindowDisplayMetrics(Context context, Float f) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (f != null) {
            displayMetrics.density = f.floatValue();
        }
        setWindowDisplayMetrics(displayMetrics);
    }

    public static boolean shouldUpdateScreenMetrics(Context context, Float f) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (getScreenDisplayMetrics() != null && !isOrientationChanged(context) && !isScaleDensityChange(displayMetrics) && hasNativeUpdateDeviceInfo && !isDensityChanged(f)) {
            return false;
        }
        return true;
    }

    public static boolean updateOrInitDisplayMetrics(Context context, Float f) {
        if (context == null) {
            LLog.w("Lynx", "updateOrInitDisplayMetrics context parameter is null, fallback to updateOrInitDisplayMetrics by ApplicationContext");
            context = LynxEnv.inst().getAppContext();
        }
        updateWindowDisplayMetrics(context, f);
        boolean zShouldUpdateScreenMetrics = shouldUpdateScreenMetrics(context, f);
        if (zShouldUpdateScreenMetrics || isCacheInvalid) {
            updateScreenDisplayMetrics(context, f);
            isCacheInvalid = false;
        }
        updateCurrentProps(context);
        return zShouldUpdateScreenMetrics;
    }
}
