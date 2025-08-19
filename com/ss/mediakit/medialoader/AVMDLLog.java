package com.ss.mediakit.medialoader;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.Locale;

/* loaded from: classes49.dex */
public class AVMDLLog {
    public static int LogTurnOn = 112;
    public static int enableLogOptimization;

    public interface LogMessageSupplier {
        String get();
    }

    public static /* synthetic */ String LIZ(String str) {
        lambda$track$4(str);
        return str;
    }

    public static /* synthetic */ String LIZIZ(String str) {
        lambda$d$0(str);
        return str;
    }

    public static /* synthetic */ String LIZJ(String str) {
        lambda$w$1(str);
        return str;
    }

    public static /* synthetic */ String LIZLLL(String str) {
        lambda$kill$5(str);
        return str;
    }

    public static /* synthetic */ String LJ(String str) {
        lambda$v$3(str);
        return str;
    }

    public static /* synthetic */ String LJFF(String str) {
        lambda$e$2(str);
        return str;
    }

    public static /* synthetic */ String lambda$d$0(String str) {
        return str;
    }

    public static /* synthetic */ String lambda$e$2(String str) {
        return str;
    }

    public static /* synthetic */ String lambda$kill$5(String str) {
        return str;
    }

    public static /* synthetic */ String lambda$track$4(String str) {
        return str;
    }

    public static /* synthetic */ String lambda$v$3(String str) {
        return str;
    }

    public static /* synthetic */ String lambda$w$1(String str) {
        return str;
    }

    public static boolean isLogLevelEnabled(int i) {
        if (i < 0 || i > 6 || ((LogTurnOn >> i) & 1) != 1) {
            return false;
        }
        return true;
    }

    public static void d(String str, LogMessageSupplier logMessageSupplier) {
        log(1, str, logMessageSupplier);
    }

    public static void e(String str, LogMessageSupplier logMessageSupplier) {
        log(6, str, logMessageSupplier);
    }

    public static void i(String str, LogMessageSupplier logMessageSupplier) {
        log(2, str, logMessageSupplier);
    }

    public static void kill(String str, LogMessageSupplier logMessageSupplier) {
        log(4, str, logMessageSupplier);
    }

    public static void track(String str, LogMessageSupplier logMessageSupplier) {
        log(3, str, logMessageSupplier);
    }

    public static void v(String str, LogMessageSupplier logMessageSupplier) {
        log(0, str, logMessageSupplier);
    }

    public static void w(String str, LogMessageSupplier logMessageSupplier) {
        log(5, str, logMessageSupplier);
    }

    public static void d(String str, final String str2) {
        log(1, str, new LogMessageSupplier() { // from class: X.1HzV
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                String str3 = str2;
                AVMDLLog.LIZIZ(str3);
                return str3;
            }
        });
    }

    public static void e(String str, final String str2) {
        log(6, str, new LogMessageSupplier() { // from class: X.1HzS
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                String str3 = str2;
                AVMDLLog.LJFF(str3);
                return str3;
            }
        });
    }

    public static void kill(String str, final String str2) {
        log(4, str, new LogMessageSupplier() { // from class: X.1HzX
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                String str3 = str2;
                AVMDLLog.LIZLLL(str3);
                return str3;
            }
        });
    }

    public static void track(String str, final String str2) {
        log(3, str, new LogMessageSupplier() { // from class: X.1HzU
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                String str3 = str2;
                AVMDLLog.LIZ(str3);
                return str3;
            }
        });
    }

    public static final void turnOn(int i, int i2) {
        LogTurnOn = (i2 << i) | ((~(1 << i)) & LogTurnOn);
    }

    public static void v(String str, final String str2) {
        log(0, str, new LogMessageSupplier() { // from class: X.1HzW
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                String str3 = str2;
                AVMDLLog.LJ(str3);
                return str3;
            }
        });
    }

    public static void w(String str, final String str2) {
        log(5, str, new LogMessageSupplier() { // from class: X.1HzT
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                String str3 = str2;
                AVMDLLog.LIZJ(str3);
                return str3;
            }
        });
    }

    public static void log(int i, String str, LogMessageSupplier logMessageSupplier) {
        String str2;
        int i2 = enableLogOptimization;
        if (i2 == 0) {
            str2 = logMessageSupplier.get();
        } else if (i2 == 2) {
            return;
        } else {
            str2 = null;
        }
        if (isLogLevelEnabled(i)) {
            if (str2 == null) {
                str2 = logMessageSupplier.get();
            }
            printLog(i, str, str2);
        }
    }

    public static void printLog(int i, String str, String str2) {
        String str3 = String.format(Locale.US, "<%s>%s", str, str2);
        if (i == 4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[KILL] ");
            sb.append(str3);
            StringBuilderCache.release(sb);
        }
    }
}
