package com.ttnet.org.chromium.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;

/* loaded from: classes3.dex */
public class Log {
    public static boolean isDebug() {
        return false;
    }

    public static String getCallOrigin() {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        String name = Log.class.getName();
        int i = 0;
        while (true) {
            if (i >= stackTrace.length) {
                break;
            }
            if (stackTrace[i].getClassName().equals(name)) {
                i += 3;
                break;
            }
            i++;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stackTrace[i].getFileName());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(stackTrace[i].getLineNumber());
        return StringBuilderCache.release(sb);
    }

    public static String getStackTraceString(Throwable th) {
        return android.util.Log.getStackTraceString(th);
    }

    public static Throwable getThrowableToLog(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        Object obj = objArr[objArr.length - 1];
        if (!(obj instanceof Throwable)) {
            return null;
        }
        return (Throwable) obj;
    }

    public static String normalizeTag(String str) {
        int i;
        if (str.startsWith("cr_")) {
            return str;
        }
        if (str.startsWith("cr.")) {
            i = 3;
        } else {
            i = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cr_");
        sb.append(str.substring(i, str.length()));
        return StringBuilderCache.release(sb);
    }

    public static boolean isLoggable(String str, int i) {
        if (!isDebug() && i <= 4) {
            return false;
        }
        return android.util.Log.isLoggable(str, i);
    }

    public static void e(String str, String str2, Object... objArr) {
        formatLog(str2, getThrowableToLog(objArr), objArr);
    }

    public static void i(String str, String str2, Object... objArr) {
        formatLog(str2, getThrowableToLog(objArr), objArr);
    }

    public static void w(String str, String str2, Object... objArr) {
        formatLog(str2, getThrowableToLog(objArr), objArr);
    }

    public static void d(String str, String str2, Object... objArr) {
        if (!isDebug()) {
            return;
        }
        formatLogWithStack(str2, getThrowableToLog(objArr), objArr);
    }

    public static void v(String str, String str2, Object... objArr) {
        if (!isDebug()) {
            return;
        }
        formatLogWithStack(str2, getThrowableToLog(objArr), objArr);
    }

    public static String formatLog(String str, Throwable th, Object... objArr) {
        if (objArr != null) {
            if ((th == null && objArr.length > 0) || objArr.length > 1) {
                return String.format(Locale.US, str, objArr);
            }
            return str;
        }
        return str;
    }

    public static void wtf(String str, String str2, Object... objArr) {
        Throwable throwableToLog = getThrowableToLog(objArr);
        formatLog(str2, throwableToLog, objArr);
        if (throwableToLog != null) {
            normalizeTag(str);
        } else {
            normalizeTag(str);
        }
    }

    public static String formatLogWithStack(String str, Throwable th, Object... objArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(getCallOrigin());
        sb.append("] ");
        sb.append(formatLog(str, th, objArr));
        return StringBuilderCache.release(sb);
    }
}
