package com.lynx.canvas;

/* loaded from: classes30.dex */
public class Settings {
    public static KryptonSettingsService LIZ(KryptonApp kryptonApp) {
        if (kryptonApp != null) {
            return (KryptonSettingsService) kryptonApp.LIZIZ(KryptonSettingsService.class);
        }
        return null;
    }

    public static boolean booleanValueForKey(KryptonApp kryptonApp, String str, boolean z) {
        KryptonSettingsService kryptonSettingsServiceLIZ = LIZ(kryptonApp);
        if (kryptonSettingsServiceLIZ == null) {
            return z;
        }
        return kryptonSettingsServiceLIZ.booleanValueForKey(str, z);
    }

    public static double doubleValueForKey(KryptonApp kryptonApp, String str, double d) {
        KryptonSettingsService kryptonSettingsServiceLIZ = LIZ(kryptonApp);
        if (kryptonSettingsServiceLIZ == null) {
            return d;
        }
        return kryptonSettingsServiceLIZ.doubleValueForKey(str, d);
    }

    public static int integerValueForKey(KryptonApp kryptonApp, String str, int i) {
        KryptonSettingsService kryptonSettingsServiceLIZ = LIZ(kryptonApp);
        if (kryptonSettingsServiceLIZ == null) {
            return i;
        }
        return kryptonSettingsServiceLIZ.integerValueForKey(str, i);
    }

    public static String stringValueForKey(KryptonApp kryptonApp, String str, String str2) {
        KryptonSettingsService kryptonSettingsServiceLIZ = LIZ(kryptonApp);
        if (kryptonSettingsServiceLIZ == null) {
            return str2;
        }
        return kryptonSettingsServiceLIZ.stringValueForKey(str, str2);
    }
}
