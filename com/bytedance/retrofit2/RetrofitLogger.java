package com.bytedance.retrofit2;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public class RetrofitLogger {
    public static int mLevel = 4;
    public static ILogWritter sLogWritter;

    public static abstract class ILogWritter {
        public void logE(String str, String str2) {
        }

        public void logE(String str, String str2, Throwable th) {
        }

        public void logI(String str, String str2) {
        }

        public void logI(String str, String str2, Throwable th) {
        }

        public void logK(String str, String str2) {
        }

        public void logW(String str, String str2) {
        }

        public void logW(String str, String str2, Throwable th) {
        }
    }

    public static void d(String str, String str2) {
    }

    public static void d(String str, String str2, Throwable th) {
    }

    public static void v(String str, String str2) {
    }

    public static void v(String str, String str2, Throwable th) {
    }

    public static int getLogLevel() {
        return mLevel;
    }

    public static boolean debug() {
        if (mLevel <= 3) {
            return true;
        }
        return false;
    }

    public static void registerLogHandler(ILogWritter iLogWritter) {
        sLogWritter = iLogWritter;
    }

    public static void setLogLevel(int i) {
        mLevel = i;
    }

    public static void d(String str) {
        d("Logger", str);
    }

    public static void e(String str) {
        e("Logger", str);
    }

    public static void i(String str) {
        i("Logger", str);
    }

    public static void v(String str) {
        v("Logger", str);
    }

    public static void w(String str) {
        w("Logger", str);
    }

    public static void alertErrorInfo(String str) {
        if (!debug()) {
        } else {
            throw new IllegalStateException(str);
        }
    }

    public static String getSimpleClassName(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return str;
        }
        return str.substring(iLastIndexOf + 1);
    }

    public static void k(String str) {
        k("Logger", str);
    }

    public static void throwException(Throwable th) {
        if (th == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        if (!debug()) {
        } else {
            throw new RuntimeException("Error! Now in debug, we alert to you to correct it !", th);
        }
    }

    public static void k(String str, String str2) {
        ILogWritter iLogWritter = sLogWritter;
        if (iLogWritter != null) {
            iLogWritter.logK(str, str2);
        }
    }

    public static void e(String str, String str2) {
        ILogWritter iLogWritter;
        if (str2 != null && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logE(str, str2);
        }
    }

    public static void i(String str, String str2) {
        ILogWritter iLogWritter;
        if (str2 != null && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logI(str, str2);
        }
    }

    public static void w(String str, String str2) {
        ILogWritter iLogWritter;
        if (str2 != null && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logW(str, str2);
        }
    }

    public static void st(String str, int i) throws Exception {
        try {
            throw new Exception();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.RetrofitLogger", "st", "java/lang/Exception", ProfileManager.VERSION);
            StackTraceElement[] stackTrace = e.getStackTrace();
            StringBuilder sb = new StringBuilder();
            for (int i2 = 1; i2 < Math.min(i, stackTrace.length); i2++) {
                if (i2 > 1) {
                    sb.append("\n");
                }
                sb.append(getSimpleClassName(stackTrace[i2].getClassName()));
                sb.append(".");
                sb.append(stackTrace[i2].getMethodName());
            }
            v(str, sb.toString());
        }
    }

    public static void e(String str, String str2, Throwable th) {
        ILogWritter iLogWritter;
        if ((str2 != null || th != null) && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logE(str, str2, th);
        }
    }

    public static void i(String str, String str2, Throwable th) {
        ILogWritter iLogWritter;
        if ((str2 != null || th != null) && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logI(str, str2, th);
        }
    }

    public static void w(String str, String str2, Throwable th) {
        ILogWritter iLogWritter;
        if ((str2 != null || th != null) && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logW(str, str2, th);
        }
    }
}
