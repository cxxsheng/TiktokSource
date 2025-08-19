package com.ss.videoarch.liveplayer.log;

import com.ss.videoarch.liveplayer.log.VeLivePlayerLogConfig;

/* loaded from: classes3.dex */
public final class MyLog {
    public static VeLivePlayerLogConfig.VeLivePlayerLogLevel mLogLevel = VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelInfo;

    public static void setLogLevel(VeLivePlayerLogConfig.VeLivePlayerLogLevel veLivePlayerLogLevel) {
        mLogLevel = veLivePlayerLogLevel;
    }

    public static void d(String str, String str2) {
        VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelDebug.compareTo(mLogLevel);
    }

    public static void e(String str, String str2) {
        VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelError.compareTo(mLogLevel);
    }

    public static void i(String str, String str2) {
        VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelInfo.compareTo(mLogLevel);
    }

    public static void w(String str, String str2) {
        VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelWarn.compareTo(mLogLevel);
    }

    public static void t(String str, String str2) {
        int i;
        if (VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelInfo.compareTo(mLogLevel) >= 0 && str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            int length = str2.length();
            if (length <= 3072) {
                i(str, str2);
                return;
            }
            int i2 = 0;
            do {
                int i3 = i2 + 3072;
                if (i3 <= length) {
                    i = i3;
                } else {
                    i = length;
                }
                i(str, str2.substring(i2, i));
                i2 = i3;
            } while (i2 < length);
        }
    }
}
