package com.bytedance.crash;

import X.C1264010itA;
import X.C1264050itE;
import X.C1264460itt;
import X.C1264610iu8;
import X.C1264620iu9;
import X.C1265010ium;
import X.C1266870ixm;
import X.C1278270jGA;
import X.RunnableC1264070itG;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.event.EnsureReportData;
import com.bytedance.crash.monitor.EventMonitor;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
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
import org.apache.http.conn.ConnectTimeoutException;

/* loaded from: classes21.dex */
public class Ensure {
    public static boolean isEnableUploadCustomJavaCrash;
    public static EventMonitor sAppMonitor;
    public static final C1266870ixm sInstance = new Object() { // from class: X.0ixm
    };
    public static int customJavaCrashCount = 0;

    public static boolean ensureFalse(boolean z) {
        return false;
    }

    public static boolean ensureFalse(boolean z, String str) {
        return false;
    }

    public static boolean ensureFalse(boolean z, String str, Map<String, String> map) {
        return false;
    }

    public static boolean ensureNotEmpty(Collection collection) {
        return false;
    }

    public static boolean ensureNotNull(Object obj) {
        return false;
    }

    public static boolean ensureNotNull(Object obj, String str) {
        return false;
    }

    public static boolean ensureTrue(boolean z) {
        return false;
    }

    public static boolean ensureTrue(boolean z, String str) {
        return false;
    }

    public static boolean ensureTrue(boolean z, String str, Map<String, String> map) {
        return false;
    }

    public static C1266870ixm getInstance() {
        return sInstance;
    }

    public static EventMonitor getMonitor() {
        if (sAppMonitor == null) {
            sAppMonitor = MonitorManager.getAppMonitor();
        }
        return sAppMonitor;
    }

    public static void ensureNotReachHere() {
        MonitorManager.getAppEnsureManager().LJ(4);
    }

    public static void setUploadCustomJavaCrashEnable(boolean z) {
        isEnableUploadCustomJavaCrash = z;
    }

    public static void ensureNotReachHere(String str) {
        MonitorManager.getAppEnsureManager().LJFF(4, str);
    }

    public static boolean filterException(Throwable th) {
        if (th == null) {
            return true;
        }
        try {
            if ((th instanceof ConnectTimeoutException) || (th instanceof SocketTimeoutException) || (th instanceof BindException) || (th instanceof ConnectException) || (th instanceof NoRouteToHostException) || (th instanceof PortUnreachableException) || (th instanceof SocketException) || (th instanceof UnknownHostException) || (th instanceof ProtocolException)) {
                return true;
            }
            if (th instanceof SSLException) {
                return true;
            }
            return false;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cr.Ensure", "filterException", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            return false;
        }
    }

    public static void ensureNotReachHere(Throwable th) {
        if (filterException(th)) {
            return;
        }
        RunnableC1264070itG appEnsureManager = MonitorManager.getAppEnsureManager();
        if (!appEnsureManager.LIZJ("core_exception_monitor", null)) {
            appEnsureManager.LJIIIZ(null, "core_exception_monitor", th, null);
        }
    }

    public static void ensureNotReachHere(String str, Map<String, String> map) {
        MonitorManager.getAppEnsureManager().LJI(4, str, map);
    }

    public static void reportCustomJavaCrash(Thread thread, Throwable th) {
        C1264050itE c1264050itE;
        C1265010ium c1265010ium = C1265010ium.LJ;
        if (c1265010ium == null) {
            c1264050itE = null;
        } else {
            c1264050itE = c1265010ium.LIZJ;
        }
        c1264050itE.LIZLLL(thread, th);
    }

    public static void reportJavaCrash(Thread thread, Throwable th) {
        C1264050itE c1264050itE;
        if (!C1264620iu9.LIZLLL()) {
            C1264610iu8.LIZ();
            return;
        }
        int i = customJavaCrashCount;
        if (i >= 3) {
            C1264610iu8.LIZ();
            return;
        }
        if (!isEnableUploadCustomJavaCrash) {
            C1264610iu8.LIZ();
            return;
        }
        C1265010ium c1265010ium = C1265010ium.LJ;
        if (c1265010ium != null && (c1264050itE = c1265010ium.LIZJ) != null) {
            customJavaCrashCount = i + 1;
            c1264050itE.LIZLLL(thread, th);
        }
    }

    public static void ensureNotReachHere(Throwable th, String str) {
        if (filterException(th)) {
            return;
        }
        MonitorManager.getAppEnsureManager().LJIIIZ(str, "core_exception_monitor", th, null);
    }

    public static void ensureNotReachHereWithLogType(String str, Throwable th, String str2) {
        if (filterException(th)) {
            return;
        }
        MonitorManager.getAppEnsureManager().LJIIIZ(str2, str, th, null);
    }

    public static void ensureNotReachHereWithLogTypeDirect(String str, Throwable th, String str2) {
        if (filterException(th)) {
            return;
        }
        MonitorManager.getAppEnsureManager().LJIIIZ(str2, str, th, null);
    }

    public static void ensureNotReachHere(Throwable th, String str, Map<String, String> map) {
        if (filterException(th)) {
            return;
        }
        MonitorManager.getAppEnsureManager().LJIIIZ(str, "core_exception_monitor", th, map);
    }

    public static void ensureNotReachHere(String str, Throwable th, String str2, Map<String, String> map) {
        if (filterException(th)) {
            return;
        }
        MonitorManager.getAppEnsureManager().LIZLLL(th, str2, null, ThreadMethodProxy.currentThread().getName(), str, null);
    }

    public static void ensureNotReachHere(Throwable th, String str, String str2, String str3) {
        if (filterException(th)) {
            return;
        }
        MonitorManager.getAppEnsureManager().LIZLLL(th, str2, null, str, str3, null);
    }

    public static void ensureNativeNotReachHere(String str, String str2, String str3, String str4, String str5) {
        MonitorManager.getAppEnsureManager().LJII(str, str2, str3, str4, str5, null);
    }

    public static void ensureNativeStack(String str, String str2, String str3, String str4, Map<String, String> map) {
        MonitorManager.getAppEnsureManager().LJII(str, str2, str3, str4, null, map);
    }

    public static void ensureNativeStackWithLogTypeDirect(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        MonitorManager.getAppEnsureManager().LJII(str2, str3, str4, str5, str, map);
    }

    public static void ensureNativeStack(String str, String str2, String str3, String str4, Map<String, String> map, String str5) {
        MonitorManager.getAppEnsureManager().LJII(str, str2, str3, str4, str5, map);
    }

    public static void reportCustomExceptionReasonDirect(String str, Throwable th, String str2, String str3, Map<String, String> map, String str4, File file) {
        if (!filterException(th) && str4 != null && file != null) {
            C1264010itA c1264010itA = C1264010itA.LIZIZ;
            try {
                if (TextUtils.isEmpty(str)) {
                    str = "core_exception_monitor";
                }
                if (!C1264460itt.LJIIIIZZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exception has been discard due to not sampled: ");
                    sb.append(str);
                    StringBuilderCache.release(sb);
                    return;
                }
                c1264010itA.LIZ = str3;
                if (th.getStackTrace()[0] != null) {
                    String strLIZ = C1278270jGA.LIZ(th);
                    if (!TextUtils.isEmpty(strLIZ)) {
                        c1264010itA.LIZ(new EnsureReportData(strLIZ, str4, str2, map, ThreadMethodProxy.currentThread().getName(), ProfileManager.VERSION, "native_exception", Process.myPid()), file);
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.ev.SLIExceptionManager", "rexc", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
