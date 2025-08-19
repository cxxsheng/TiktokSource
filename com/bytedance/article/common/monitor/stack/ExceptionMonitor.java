package com.bytedance.article.common.monitor.stack;

import X.C1249450iVg;
import X.C1279930jIq;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.BindException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Collection;
import java.util.Map;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ExceptionMonitor {
    public static boolean sDebug;

    public static void ensureNotReachHere() {
        if (EnsureManager.getEnsureImpl() != null) {
            EnsureManager.ensureNotReachHere();
        } else {
            ensureNotReachHereDefault();
        }
    }

    public static void ensureNotReachHereDefault() {
        report(3, ThreadMethodProxy.currentThread().getStackTrace(), null, true, null);
    }

    public static void setDebug(boolean z) {
        sDebug = z;
    }

    public static boolean ensureNotEmpty(Collection collection) {
        if (EnsureManager.getEnsureImpl() != null) {
            return EnsureManager.ensureNotEmpty(collection);
        }
        return ensureNotEmptyDefault(collection);
    }

    public static boolean ensureNotNull(Object obj) {
        if (EnsureManager.getEnsureImpl() != null) {
            return EnsureManager.ensureNotNull(obj);
        }
        return ensureNotNullDefault(obj);
    }

    public static void ensureNotReachHereDefault(String str) {
        report(3, ThreadMethodProxy.currentThread().getStackTrace(), str, true, null);
    }

    public static void setUploadUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            C1279930jIq.h = str;
        }
    }

    public static boolean ensureFalse(boolean z) {
        if (EnsureManager.getEnsureImpl() != null) {
            EnsureManager.ensureFalse(z);
            return z;
        }
        ensureFalseDefault(z);
        return z;
    }

    public static boolean ensureNotEmptyDefault(Collection collection) {
        if (collection != null && collection.size() != 0) {
            return true;
        }
        report(3, ThreadMethodProxy.currentThread().getStackTrace(), null, true, null);
        return false;
    }

    public static boolean ensureNotNullDefault(Object obj) {
        if (obj != null) {
            return true;
        }
        report(3, ThreadMethodProxy.currentThread().getStackTrace(), null, true, null);
        return false;
    }

    public static boolean ensureTrue(boolean z) {
        if (EnsureManager.getEnsureImpl() != null) {
            EnsureManager.ensureTrue(z);
            return z;
        }
        ensureTrueDefault(z);
        return z;
    }

    public static boolean ensureFalseDefault(boolean z) {
        if (z) {
            report(3, ThreadMethodProxy.currentThread().getStackTrace(), null, true, null);
        }
        return z;
    }

    public static void ensureNotReachHere(String str) {
        if (EnsureManager.getEnsureImpl() != null) {
            EnsureManager.ensureNotReachHere(str);
        } else {
            ensureNotReachHereDefault(str);
        }
    }

    public static void ensureNotReachHereDefault(Throwable th) {
        if (!needReport(th)) {
            return;
        }
        reportException(3, ThreadMethodProxy.currentThread().getStackTrace(), th, null, true, true, null);
    }

    public static boolean ensureTrueDefault(boolean z) {
        if (!z) {
            report(3, ThreadMethodProxy.currentThread().getStackTrace(), null, true, null);
        }
        return z;
    }

    public static void ensureNotReachHere(Throwable th) {
        if (EnsureManager.getEnsureImpl() != null) {
            EnsureManager.ensureNotReachHere(th);
        } else {
            ensureNotReachHereDefault(th);
        }
    }

    public static boolean needReport(Throwable th) {
        C1279930jIq.LIZIZ().getClass();
        boolean z = false;
        if (!ApmDelegate.getInstance().isConfigReady() || ApmDelegate.getInstance().getLogTypeSwitch("exception_filter_network")) {
            return true;
        }
        if (th != null) {
            try {
                if (!(th instanceof ConnectTimeoutException) && !(th instanceof SocketTimeoutException) && !(th instanceof BindException) && !(th instanceof ConnectException) && !(th instanceof NoRouteToHostException) && !(th instanceof PortUnreachableException) && !(th instanceof SocketException) && !(th instanceof UnknownHostException) && !(th instanceof NoRouteToHostException) && !(th instanceof ProtocolException) && !(th instanceof SSLException) && !(th instanceof ConnectTimeoutException)) {
                    if (th instanceof SSLHandshakeException) {
                        z = true;
                    }
                } else {
                    z = true;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.art1.com.mon.stack.FilterNetworkException", "filterException", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
        return !z;
    }

    public static void ensureNotReachHereDefault(String str, Map<String, String> map) {
        report(str, map);
    }

    public static void report(String str, Map<String, String> map) {
        report(3, ThreadMethodProxy.currentThread().getStackTrace(), str, false, map);
    }

    public static boolean ensureFalseDefault(boolean z, String str) {
        if (z) {
            report(3, ThreadMethodProxy.currentThread().getStackTrace(), str, true, null);
        }
        return z;
    }

    public static boolean ensureNotNull(Object obj, String str) {
        if (EnsureManager.getEnsureImpl() != null) {
            return EnsureManager.ensureNotNull(obj, str);
        }
        return ensureNotNullDefault(obj, str);
    }

    public static boolean ensureTrueDefault(boolean z, String str) {
        if (!z) {
            report(3, ThreadMethodProxy.currentThread().getStackTrace(), str, true, null);
        }
        return z;
    }

    public static void appendData(Map<String, String> map, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (map != null) {
                for (String str : map.keySet()) {
                    jSONObject2.put(str, map.get(str));
                }
                jSONObject.put("custom", jSONObject2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.art1.com.mon.stack.ExceptionMonitor", "appendData", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static boolean ensureFalse(boolean z, String str) {
        if (EnsureManager.getEnsureImpl() != null) {
            EnsureManager.ensureFalse(z, str);
            return z;
        }
        ensureFalseDefault(z, str);
        return z;
    }

    public static boolean ensureNotNullDefault(Object obj, String str) {
        if (obj != null) {
            return true;
        }
        report(3, ThreadMethodProxy.currentThread().getStackTrace(), str, true, null);
        return false;
    }

    public static boolean ensureTrue(boolean z, String str) {
        if (EnsureManager.getEnsureImpl() != null) {
            EnsureManager.ensureTrue(z, str);
            return z;
        }
        ensureTrueDefault(z, str);
        return z;
    }

    public static void ensureNotReachHereDefault(Throwable th, String str) {
        if (!needReport(th)) {
            return;
        }
        reportException(3, ThreadMethodProxy.currentThread().getStackTrace(), th, str, true, true, null);
    }

    public static void ensureNotReachHere(Throwable th, String str) {
        if (EnsureManager.getEnsureImpl() != null) {
            EnsureManager.ensureNotReachHere(th, str);
        } else {
            ensureNotReachHereDefault(th, str);
        }
    }

    public static void ensureNotReachHere(String str, Map<String, String> map) {
        if (EnsureManager.getEnsureImpl() != null) {
            EnsureManager.ensureNotReachHere(str, map);
        } else {
            ensureNotReachHereDefault(str, map);
        }
    }

    public static boolean ensureFalseDefault(boolean z, String str, Map<String, String> map) {
        if (z) {
            report(str, map);
        }
        return z;
    }

    public static boolean ensureTrueDefault(boolean z, String str, Map<String, String> map) {
        if (!z) {
            report(str, map);
        }
        return z;
    }

    public static boolean ensureFalse(boolean z, String str, Map<String, String> map) {
        if (EnsureManager.getEnsureImpl() != null) {
            EnsureManager.ensureFalse(z, str, map);
            return z;
        }
        ensureFalseDefault(z, str, map);
        return z;
    }

    public static boolean ensureTrue(boolean z, String str, Map<String, String> map) {
        if (EnsureManager.getEnsureImpl() != null) {
            EnsureManager.ensureTrue(z, str, map);
            return z;
        }
        ensureTrueDefault(z, str, map);
        return z;
    }

    public static void ensureNotReachHere(Throwable th, String str, Map<String, String> map) {
        if (EnsureManager.getEnsureImpl() != null) {
            EnsureManager.ensureNotReachHere(th, str, map);
        } else {
            ensureNotReachHereDefault(th, str, map);
        }
    }

    public static void ensureNotReachHereDefault(Throwable th, String str, Map<String, String> map) {
        if (!needReport(th)) {
            return;
        }
        reportException(3, ThreadMethodProxy.currentThread().getStackTrace(), th, str, true, false, map);
    }

    public static void reportLogEException(int i, Throwable th, String str, boolean z) {
        if (EnsureManager.getEnsureImpl() != null) {
            EnsureManager.reportLogEException(i, th, str, z);
        } else {
            reportLogEExceptionDefault(i, th, str, z);
        }
    }

    public static void reportLogEExceptionDefault(int i, Throwable th, String str, boolean z) {
        if (!needReport(th)) {
            return;
        }
        reportException(i + 2, ThreadMethodProxy.currentThread().getStackTrace(), th, str, z, false, null);
    }

    public static void report(int i, StackTraceElement[] stackTraceElementArr, String str, boolean z, Map<String, String> map) {
        StackTraceElement stackTraceElement;
        if (stackTraceElementArr != null) {
            try {
                if (stackTraceElementArr.length <= i + 1 || (stackTraceElement = stackTraceElementArr[i]) == null) {
                    return;
                }
                String className = stackTraceElement.getClassName();
                String methodName = stackTraceElement.getMethodName();
                int lineNumber = stackTraceElement.getLineNumber();
                String strLIZIZ = C1249450iVg.LIZIZ(stackTraceElementArr);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("event_type", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
                jSONObject.put("timestamp", System.currentTimeMillis());
                jSONObject.put("class_ref", className);
                jSONObject.put("method", methodName);
                jSONObject.put("line_num", lineNumber);
                jSONObject.put("stack", strLIZIZ);
                jSONObject.put("exception_type", 1);
                jSONObject.put("is_core", 1);
                if (!TextUtils.isEmpty(str)) {
                    if (str.length() <= 1024) {
                        jSONObject.put("message", str);
                    } else {
                        jSONObject.put("message", str.substring(0, 1024));
                    }
                }
                appendData(map, jSONObject);
                C1279930jIq.LIZIZ().LIZ("core_exception_monitor", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), str, z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.art1.com.mon.stack.ExceptionMonitor", "r", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static void reportException(int i, StackTraceElement[] stackTraceElementArr, Throwable th, String str, boolean z, boolean z2, Map<String, String> map) {
        if (th == null) {
            return;
        }
        try {
            StackTraceElement stackTraceElement = stackTraceElementArr[i];
            String className = stackTraceElement.getClassName();
            String methodName = stackTraceElement.getMethodName();
            int lineNumber = stackTraceElement.getLineNumber();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            Throwable cause = th.getCause();
            if (cause != null) {
                cause.printStackTrace(printWriter);
                Throwable cause2 = cause.getCause();
                if (cause2 != null) {
                    cause2.printStackTrace(printWriter);
                }
            }
            String string = stringWriter.toString();
            printWriter.close();
            if (string.length() > 1024) {
                string = string.substring(0, 1024);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("class_ref", className);
            jSONObject.put("method", methodName);
            jSONObject.put("line_num", lineNumber);
            jSONObject.put("stack", string);
            jSONObject.put("exception_type", 0);
            if (!z2) {
                jSONObject.put("is_core", 0);
            } else {
                jSONObject.put("is_core", 1);
            }
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 1024) {
                    jSONObject.put("message", str);
                } else {
                    jSONObject.put("message", str.substring(0, 1024));
                }
            }
            appendData(map, jSONObject);
            C1279930jIq.LIZIZ().LIZ("core_exception_monitor", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), str, z);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.art1.com.mon.stack.ExceptionMonitor", "rexc", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }
}
