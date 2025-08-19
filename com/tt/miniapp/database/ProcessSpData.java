package com.tt.miniapp.database;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.process.bdpipc.host.CommonHostProcessBridge;

/* loaded from: classes4.dex */
public class ProcessSpData {
    public static void removeSpData(String str) {
        CommonHostProcessBridge.removeSpData("MiniAppSpData", str);
    }

    public static void removeSpData(String str, String str2) {
        CommonHostProcessBridge.removeSpData(str, str2);
    }

    public static void saveSpData(String str, String str2, String str3) {
        CommonHostProcessBridge.saveSpData(str, str2, str3);
    }

    public static void saveString(String str, String str2, String str3) {
        saveSpData(str, str2, str3);
    }

    public static String getSpData(String str, String str2, String str3) {
        return CommonHostProcessBridge.getSpData(str, str2, str3);
    }

    public static String getString(String str, String str2, String str3) {
        return getSpData(str, str2, str3);
    }

    public static void saveBoolean(String str, String str2, boolean z) {
        saveSpData(str, str2, String.valueOf(z));
    }

    public static void saveDouble(String str, String str2, double d) {
        saveSpData(str, str2, String.valueOf(d));
    }

    public static void saveFloat(String str, String str2, float f) {
        saveSpData(str, str2, String.valueOf(f));
    }

    public static void saveInt(String str, String str2, int i) {
        saveSpData(str, str2, String.valueOf(i));
    }

    public static void saveLong(String str, String str2, long j) {
        saveSpData(str, str2, String.valueOf(j));
    }

    public static boolean getBoolean(String str, String str2, boolean z) {
        try {
            return Boolean.parseBoolean(getSpData(str, str2, String.valueOf(z)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.dat1.pro45", "gboo", "java/lang/Exception", ProfileManager.VERSION);
            return z;
        }
    }

    public static double getDouble(String str, String str2, double d) {
        try {
            return Double.parseDouble(getSpData(str, str2, String.valueOf(d)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.dat1.pro45", "gdou1", "java/lang/Exception", ProfileManager.VERSION);
            return d;
        }
    }

    public static float getFloat(String str, String str2, float f) {
        try {
            return Float.parseFloat(getSpData(str, str2, String.valueOf(f)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.dat1.pro45", "gfl", "java/lang/Exception", ProfileManager.VERSION);
            return f;
        }
    }

    public static int getInt(String str, String str2, int i) {
        try {
            return Integer.parseInt(getSpData(str, str2, String.valueOf(i)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.dat1.pro45", "gint3", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public static long getLong(String str, String str2, long j) {
        try {
            return Long.parseLong(getSpData(str, str2, String.valueOf(j)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.dat1.pro45", "glon", "java/lang/Exception", ProfileManager.VERSION);
            return j;
        }
    }
}
