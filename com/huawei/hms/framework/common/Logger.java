package com.huawei.hms.framework.common;

import O.O;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.util.Arrays;
import java.util.IllegalFormatException;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class Logger {
    public static ExtLogger extLogger = null;
    public static boolean kitPrint = true;

    public static class ThrowableWrapper extends Throwable {
        public static final long serialVersionUID = 7129050843360571879L;
        public String message;
        public Throwable ownerThrowable;
        public Throwable thisCause;

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            Throwable th = this.thisCause;
            if (th == this) {
                return null;
            }
            return th;
        }

        @Override // java.lang.Throwable
        public String toString() {
            Throwable th = this.ownerThrowable;
            if (th == null) {
                return "";
            }
            String name = th.getClass().getName();
            if (this.message != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name);
                sb.append(": ");
                String strRelease = StringBuilderCache.release(sb);
                if (this.message.startsWith(strRelease)) {
                    return this.message;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(this.message);
                return StringBuilderCache.release(sb2);
            }
            return name;
        }

        public void setCause(Throwable th) {
            this.thisCause = th;
        }

        public void setMessage(String str) {
            this.message = str;
        }

        public ThrowableWrapper(Throwable th) {
            int i;
            this.ownerThrowable = th;
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (!(th instanceof IOException) && !(th instanceof JSONException)) {
                i = 20;
            } else {
                i = 8;
            }
            if (stackTrace.length > i) {
                setStackTrace((StackTraceElement[]) Arrays.copyOf(stackTrace, i));
            } else {
                setStackTrace(stackTrace);
            }
            setMessage(StringUtils.anonymizeMessage(th.getMessage()));
        }
    }

    public static boolean isLoggable(int i) {
        return Log.isLoggable("NetworkKit_", i);
    }

    public static boolean isAPPLoggable(int i) {
        if (extLogger != null && i >= 3) {
            return true;
        }
        return false;
    }

    public static boolean isKitLoggable(int i) {
        if (kitPrint && isLoggable(i)) {
            return true;
        }
        return false;
    }

    public static String complexAppTag(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetworkSdk_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String complexTag(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetworkKit_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String getCallMethodInfo(int i) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length > i) {
            StackTraceElement stackTraceElement = stackTrace[i];
            new StringBuilder();
            return O.C(Thread.currentThread().getName(), "|", stackTraceElement.getFileName(), "|", stackTraceElement.getClassName(), "|", stackTraceElement.getMethodName(), "|", Integer.valueOf(stackTraceElement.getLineNumber()));
        }
        return "";
    }

    public static Throwable getNewThrowable(Throwable th) {
        if (isLoggable(3)) {
            return th;
        }
        if (th == null) {
            return null;
        }
        ThrowableWrapper throwableWrapper = new ThrowableWrapper(th);
        Throwable cause = th.getCause();
        ThrowableWrapper throwableWrapper2 = throwableWrapper;
        while (cause != null) {
            ThrowableWrapper throwableWrapper3 = new ThrowableWrapper(cause);
            throwableWrapper2.setCause(throwableWrapper3);
            cause = cause.getCause();
            throwableWrapper2 = throwableWrapper3;
        }
        return throwableWrapper;
    }

    public static void d(String str, Object obj) {
        println(3, str, obj);
    }

    public static void e(String str, Object obj) {
        println(6, str, obj);
    }

    public static void i(String str, Object obj) {
        println(4, str, obj);
    }

    public static void v(String str, Object obj) {
        println(2, str, obj);
    }

    public static void w(String str, Object obj) {
        println(5, str, obj);
    }

    public static void setExtLogger(ExtLogger extLogger2, boolean z) {
        extLogger = extLogger2;
        kitPrint = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logger = ");
        sb.append(extLogger2);
        sb.append(z);
        i("NetworkKit_Logger", StringBuilderCache.release(sb));
    }

    public static String complexMsg(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getCallMethodInfo(i));
            sb.append("|");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return getCallMethodInfo(i);
    }

    public static void d(String str, String str2, Object... objArr) {
        println(3, str, str2, objArr);
    }

    public static void e(String str, String str2, Object... objArr) {
        println(6, str, str2, objArr);
    }

    public static void i(String str, String str2, Object... objArr) {
        println(4, str, str2, objArr);
    }

    public static void v(String str, String str2, Object... objArr) {
        println(2, str, str2, objArr);
    }

    public static void w(String str, String str2, Object... objArr) {
        println(5, str, str2, objArr);
    }

    public static void e(String str, String str2, Throwable th) {
        if (isAPPLoggable(6)) {
            extLogger.e(complexAppTag(str), complexMsg(str2, 5), getNewThrowable(th));
        }
    }

    public static void println(int i, String str, Object obj) {
        String string;
        if (i < 3) {
            return;
        }
        if (obj == null) {
            string = "null";
        } else {
            string = obj.toString();
        }
        logPrintln(i, str, string);
    }

    public static void w(String str, String str2, Throwable th) {
        if (isAPPLoggable(5)) {
            extLogger.w(complexAppTag(str), complexMsg(str2, 5), getNewThrowable(th));
        }
    }

    public static void extLogPrintln(int i, String str, String str2) {
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            extLogger.e(str, str2);
                            return;
                        }
                        return;
                    }
                    extLogger.w(str, str2);
                    return;
                }
                extLogger.i(str, str2);
                return;
            }
            extLogger.d(str, str2);
            return;
        }
        extLogger.v(str, str2);
    }

    public static int logPrintln(int i, String str, String str2) {
        if (isAPPLoggable(i)) {
            extLogPrintln(i, complexAppTag(str), complexMsg(str2, 7));
        }
        if (isKitLoggable(i)) {
            complexTag(str);
            complexMsg(str2, 7);
            return 0;
        }
        return 1;
    }

    public static void println(int i, String str, String str2, Object... objArr) {
        if (i < 3 || str2 == null) {
            return;
        }
        try {
            logPrintln(i, str, StringUtils.format(str2, objArr));
        } catch (IllegalFormatException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("log format error");
            sb.append(str2);
            w("NetworkKit_Logger", StringBuilderCache.release(sb), e);
        }
    }
}
