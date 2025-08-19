package com.bytedance.apm;

import X.C1285780jSH;
import X.C1286010jSe;
import X.C1286230jT0;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes21.dex */
public class MonitorCoreExceptionManager {
    public ExceptionCallBack mExceptionCallBack;
    public HashSet<String> mOnceMessages;

    public interface ExceptionCallBack {
        void directReportError(StackTraceElement stackTraceElement, String str, String str2);

        void directReportError(Throwable th, String str);

        void ensureNotReachHere(String str);

        void ensureNotReachHere(Throwable th, String str);

        void ensureNotReachHere(Throwable th, String str, Map<String, String> map);
    }

    public static MonitorCoreExceptionManager getInstance() {
        return C1285780jSH.LIZ;
    }

    public MonitorCoreExceptionManager() {
        this.mOnceMessages = new HashSet<>();
    }

    private void setExceptionCallbackForAsyncTask() {
        C1286230jT0.LIZ.LJ = new C1286010jSe(this);
    }

    public /* synthetic */ MonitorCoreExceptionManager(C1286010jSe c1286010jSe) {
        this();
    }

    public void setExceptionCallback(ExceptionCallBack exceptionCallBack) {
        this.mExceptionCallBack = exceptionCallBack;
        setExceptionCallbackForAsyncTask();
    }

    public void ensureNotReachHere(String str) {
        if (this.mExceptionCallBack != null && !this.mOnceMessages.contains(str)) {
            this.mOnceMessages.add(str);
            ExceptionCallBack exceptionCallBack = this.mExceptionCallBack;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("apm_");
            sb.append(str);
            exceptionCallBack.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }

    public void directReportError(Throwable th, String str) {
        try {
            ExceptionCallBack exceptionCallBack = this.mExceptionCallBack;
            if (exceptionCallBack != null) {
                exceptionCallBack.directReportError(th, str);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.apm.MonitorCoreExceptionManager", "directReportError", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!ApmContext.isDebugMode() && !ApmContext.isLocalChannel()) {
        } else {
            throw new RuntimeException(th);
        }
    }

    public void ensureNotReachHere(Throwable th, String str) {
        if (this.mExceptionCallBack != null && !this.mOnceMessages.contains(str)) {
            this.mOnceMessages.add(str);
            ExceptionCallBack exceptionCallBack = this.mExceptionCallBack;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("apm_");
            sb.append(str);
            exceptionCallBack.ensureNotReachHere(th, StringBuilderCache.release(sb));
        }
        if (ApmContext.isDebugMode()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void ensureNotReachHere(Throwable th, String str, Map<String, String> map) {
        if (this.mExceptionCallBack != null && !this.mOnceMessages.contains(str)) {
            this.mOnceMessages.add(str);
            ExceptionCallBack exceptionCallBack = this.mExceptionCallBack;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("apm_");
            sb.append(str);
            exceptionCallBack.ensureNotReachHere(th, StringBuilderCache.release(sb), map);
        }
    }
}
