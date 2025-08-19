package com.relax.embedding;

import X.C0H30;
import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes30.dex */
public class LLog {
    public static int LOG_LEVEL_DEBUG = 1;
    public static int LOG_LEVEL_ERROR = 4;
    public static int LOG_LEVEL_FATAL = 5;
    public static int LOG_LEVEL_INFO = 2;
    public static int LOG_LEVEL_VERBOSE = 0;
    public static int LOG_LEVEL_WARNING = 3;
    public static String RELAX_TAG = "relax";
    public static boolean alogEnable;
    public static long alogNativePtr;
    public static int sALogMinLogLevel;

    public static native void nativeInitALogNative(long j);

    public static native void nativeInternalLog(int i, String str, String str2);

    static {
        int i;
        if (C0H30.LIZ.booleanValue()) {
            i = LOG_LEVEL_DEBUG;
        } else {
            i = LOG_LEVEL_INFO;
        }
        sALogMinLogLevel = i;
    }

    public static void setMinimumLoggingLevel(int i) {
        sALogMinLogLevel = i;
    }

    public static void d(String str) {
        int i = sALogMinLogLevel;
        int i2 = LOG_LEVEL_DEBUG;
        if (i <= i2 && alogEnable) {
            nativeInternalLog(i2, RELAX_TAG, str);
        }
    }

    public static void i(String str) {
        int i = sALogMinLogLevel;
        int i2 = LOG_LEVEL_INFO;
        if (i <= i2 && alogEnable) {
            nativeInternalLog(i2, RELAX_TAG, str);
        }
    }

    public static void v(String str) {
        int i = sALogMinLogLevel;
        int i2 = LOG_LEVEL_VERBOSE;
        if (i <= i2 && alogEnable) {
            nativeInternalLog(i2, RELAX_TAG, str);
        }
    }

    public static void w(String str) {
        int i = sALogMinLogLevel;
        int i2 = LOG_LEVEL_WARNING;
        if (i <= i2 && alogEnable) {
            nativeInternalLog(i2, RELAX_TAG, str);
        }
    }

    public static void e(String str) {
        if (sALogMinLogLevel <= LOG_LEVEL_WARNING && alogEnable) {
            nativeInternalLog(LOG_LEVEL_ERROR, RELAX_TAG, str);
        }
    }

    public static void Initialize(Context context) {
        long jLongValue;
        try {
            try {
                jLongValue = ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog").getMethod("getALogSimpleWriteFuncAddr", new Class[0]), null, new Object[0])).longValue();
            } catch (Exception unused) {
                jLongValue = 0;
            }
            alogNativePtr = jLongValue;
            if (jLongValue != 0) {
                alogEnable = true;
                nativeInitALogNative(jLongValue);
            }
        } catch (Throwable unused2) {
        }
    }
}
