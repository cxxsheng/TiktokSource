package com.bytedance.pangle.log;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.apm.ApmUtils;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class ZeusLogger {
    public static boolean sDebug = true;
    public static boolean sEnableTrace;

    public static boolean isDebug() {
        return sDebug;
    }

    public static boolean isEnableTrace() {
        return sEnableTrace;
    }

    public static String getTraceInfo() {
        StackTraceElement stackTraceElement;
        String strC = "\t\t[No Trace Info]";
        try {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int i = 1;
            while (true) {
                if (i < stackTrace.length) {
                    if (!TextUtils.equals(stackTrace[i].getClassName(), ZeusLogger.class.getName())) {
                        stackTraceElement = stackTrace[i];
                        break;
                    }
                    i++;
                } else {
                    stackTraceElement = null;
                    break;
                }
            }
            if (stackTraceElement != null) {
                strC = O.C("\t\t[", stackTraceElement.toString(), "]");
                return strC;
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return strC;
    }

    public static void setDebug(boolean z) {
        sDebug = z;
    }

    public static void setEnableTrace(boolean z) {
        sEnableTrace = z;
    }

    public static void d(String str) {
        d(null, str);
    }

    public static void i(String str) {
        i(null, str);
    }

    public static void v(String str) {
        v(null, str);
    }

    public static void w(String str) {
        w(null, str);
    }

    public static String prefixTraceInfo(String str) {
        if (sEnableTrace) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(getTraceInfo());
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static void d(String str, String str2) {
        i(str, str2);
    }

    public static void errReport(String str, String str2) {
        RuntimeException runtimeException = new RuntimeException();
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, 1, stackTrace.length - 1));
        errReport(str, str2, runtimeException, false);
    }

    public static void i(String str, String str2) {
        String strPrefixTraceInfo = prefixTraceInfo(str2);
        if (!sDebug && GlobalParam.getInstance().getLogger() != null) {
            GlobalParam.getInstance().getLogger().i(str, strPrefixTraceInfo);
        }
    }

    public static void v(String str, String str2) {
        String strPrefixTraceInfo = prefixTraceInfo(str2);
        if (!sDebug && GlobalParam.getInstance().getLogger() != null) {
            GlobalParam.getInstance().getLogger().v(str, strPrefixTraceInfo);
        }
    }

    public static void w(String str, String str2) {
        String strPrefixTraceInfo = prefixTraceInfo(str2);
        if (!sDebug && GlobalParam.getInstance().getLogger() != null) {
            GlobalParam.getInstance().getLogger().w(str, strPrefixTraceInfo);
        }
    }

    public static void errReport(String str, String str2, Throwable th) {
        errReport(str, str2, th, true);
    }

    public static void w(String str, String str2, Throwable th) {
        String strPrefixTraceInfo = prefixTraceInfo(str2);
        if (!sDebug && GlobalParam.getInstance().getLogger() != null) {
            GlobalParam.getInstance().getLogger().w(str, strPrefixTraceInfo, th);
        }
    }

    public static void errReport(String str, String str2, Throwable th, boolean z) {
        Throwable th2;
        if (!sDebug && GlobalParam.getInstance().getLogger() != null) {
            IZeusLogger logger = GlobalParam.getInstance().getLogger();
            if (z) {
                th2 = th;
            } else {
                th2 = null;
            }
            logger.e(str, str2, th2);
        }
        ApmUtils.getApmInstance().reportError(str2, th);
    }
}
