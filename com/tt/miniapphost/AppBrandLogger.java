package com.tt.miniapphost;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Objects;

/* loaded from: classes35.dex */
public class AppBrandLogger {
    public static Boolean isGsonSupport;
    public static ILogger sFeedbackLogger;
    public static ILogger sLogger;
    public static boolean sShowMoreLogInfo = false;
    public static boolean sLoggerDisable = true;

    public interface ILogger {
        void flush();

        void logD(String str, String str2);

        void logE(String str, String str2);

        void logE(String str, String str2, Throwable th);

        void logI(String str, String str2);

        void logW(String str, String str2);
    }

    public static boolean debug() {
        return sShowMoreLogInfo;
    }

    public static boolean isShowMoreLogInfo() {
        return sShowMoreLogInfo;
    }

    public static void flush() {
        ILogger iLogger = sLogger;
        if (iLogger != null) {
            iLogger.flush();
        }
    }

    public static void updateLoggerEnableState() {
        boolean z;
        if (sLogger == null && sFeedbackLogger == null) {
            z = true;
        } else {
            z = false;
        }
        sLoggerDisable = z;
    }

    public static void registerFeedbackLogger(ILogger iLogger) {
        sFeedbackLogger = iLogger;
        updateLoggerEnableState();
    }

    public static void registerLogger(ILogger iLogger) {
        sLogger = iLogger;
        updateLoggerEnableState();
    }

    public static String formatTag(String str) {
        if (str == null) {
            return "tma";
        }
        if (!str.startsWith("tma_")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tma_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static void setShowMoreLogInfo(boolean z) {
        sShowMoreLogInfo = z;
        i("AppBrandLogger", "setShowMoreLogInfo:", Boolean.valueOf(z));
    }

    public static String createLog(Object[] objArr) {
        int lineNumber;
        String fileName;
        String methodName;
        if (objArr == null) {
            return "empty_log";
        }
        StringBuilder sb = new StringBuilder();
        if (sShowMoreLogInfo) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length > 2) {
                fileName = stackTrace[2].getFileName();
                methodName = stackTrace[2].getMethodName();
                lineNumber = stackTrace[2].getLineNumber();
            } else {
                lineNumber = -1;
                fileName = "unknown file";
                methodName = "unknown";
            }
            sb.append(methodName);
            sb.append('(');
            sb.append(fileName);
            sb.append(':');
            sb.append(lineNumber);
            sb.append(") ");
        }
        for (Object obj : objArr) {
            sb.append(' ');
            if (obj != null) {
                sb.append(obj);
            } else {
                sb.append("null");
            }
        }
        return sb.toString();
    }

    public static String prettifyJson(String str) {
        Boolean bool = isGsonSupport;
        if (bool == Boolean.FALSE) {
            return str;
        }
        if (bool == null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.google.gson.Gson");
                isGsonSupport = Boolean.TRUE;
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.app55", "pre29j", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                isGsonSupport = Boolean.FALSE;
                return str;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.min1.app55", "pre29j", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return str;
            }
        }
        JsonObject asJsonObject = new JsonParser().parse(str).getAsJsonObject();
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setPrettyPrinting();
        str = gsonBuilder.create().toJson((JsonElement) asJsonObject);
        return str;
    }

    public static void i(String str, Object... objArr) {
        if (sLoggerDisable) {
            return;
        }
        String tag = formatTag(str);
        String strCreateLog = createLog(objArr);
        ILogger iLogger = sLogger;
        if (iLogger != null) {
            iLogger.logI(tag, strCreateLog);
        }
        ILogger iLogger2 = sFeedbackLogger;
        if (iLogger2 != null) {
            iLogger2.logI(tag, strCreateLog);
        }
    }

    public static void w(String str, Object... objArr) {
        if (sLoggerDisable) {
            return;
        }
        String tag = formatTag(str);
        String strCreateLog = createLog(objArr);
        ILogger iLogger = sLogger;
        if (iLogger != null) {
            iLogger.logW(tag, strCreateLog);
        }
        ILogger iLogger2 = sFeedbackLogger;
        if (iLogger2 != null) {
            iLogger2.logW(tag, strCreateLog);
        }
    }

    public static void d(String str, Object... objArr) {
        String tag;
        String strCreateLog;
        if (sLoggerDisable) {
            if (sShowMoreLogInfo) {
                formatTag(str);
                createLog(objArr);
                return;
            }
            return;
        }
        if (sShowMoreLogInfo) {
            tag = formatTag(str);
            strCreateLog = createLog(objArr);
            ILogger iLogger = sLogger;
            if (iLogger != null) {
                iLogger.logD(tag, strCreateLog);
            }
        } else {
            tag = null;
            strCreateLog = null;
        }
        if (sFeedbackLogger != null) {
            if (tag == null) {
                tag = formatTag(str);
            }
            if (strCreateLog == null) {
                strCreateLog = createLog(objArr);
            }
            sFeedbackLogger.logD(tag, strCreateLog);
        }
    }

    public static void e(String str, Object... objArr) {
        boolean z;
        if (objArr != null && objArr.length > 0 && (objArr[objArr.length - 1] instanceof Throwable)) {
            z = true;
        } else {
            z = false;
        }
        if (sLoggerDisable) {
            if (sShowMoreLogInfo) {
                createLog(objArr);
                return;
            }
            return;
        }
        String tag = formatTag(str);
        String strCreateLog = createLog(objArr);
        if (z) {
            eWithThrowable(tag, strCreateLog, (Throwable) objArr[objArr.length - 1]);
            return;
        }
        ILogger iLogger = sLogger;
        if (iLogger != null) {
            iLogger.logE(tag, strCreateLog);
        }
        ILogger iLogger2 = sFeedbackLogger;
        if (iLogger2 != null) {
            iLogger2.logE(tag, strCreateLog);
        }
    }

    public static void eWithThrowable(String str, String str2, Throwable th) {
        if (sLoggerDisable) {
            return;
        }
        String tag = formatTag(str);
        ILogger iLogger = sLogger;
        if (iLogger != null) {
            iLogger.logE(tag, str2, th);
        }
        ILogger iLogger2 = sFeedbackLogger;
        if (iLogger2 != null) {
            iLogger2.logE(tag, str2, th);
        }
    }

    public static void stacktrace(int i, String str, StackTraceElement[] stackTraceElementArr) {
        int i2 = 0;
        if (sLoggerDisable) {
            if (sShowMoreLogInfo && stackTraceElementArr != null) {
                int length = stackTraceElementArr.length;
                while (i2 < length) {
                    Objects.toString(stackTraceElementArr[i2]);
                    i2++;
                }
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (stackTraceElementArr != null) {
            int length2 = stackTraceElementArr.length;
            while (i2 < length2) {
                sb.append(stackTraceElementArr[i2]);
                sb.append("\n");
                i2++;
            }
        }
        String string = sb.toString();
        String tag = formatTag(str);
        ILogger iLogger = sLogger;
        if (iLogger != null) {
            iLogger.logE(tag, string);
        }
        ILogger iLogger2 = sFeedbackLogger;
        if (iLogger2 != null) {
            iLogger2.logE(tag, string);
        }
    }
}
