package com.ss.android.anrmonitor;

import com.GlobalProxyLancet;
import com.ss.android.anrmonitor.ANRError$$;
import com.ss.android.anrmonitor.ANRError$$._Thread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes39.dex */
public class ANRError extends Error {
    public static final long serialVersionUID = 1;
    public final Map<Thread, StackTraceElement[]> stackTraces;

    public Map<Thread, StackTraceElement[]> getStackTraces() {
        return this.stackTraces;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public static ANRError NewMainOnly() {
        Thread looperThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        StackTraceElement[] stackTrace = looperThread.getStackTrace();
        HashMap map = new HashMap(1);
        map.put(looperThread, stackTrace);
        return new ANRError(new ANRError$$(looperThread.getName(), stackTrace).new _Thread(null, null), map);
    }

    public ANRError(ANRError$$._Thread _thread, Map<Thread, StackTraceElement[]> map) {
        super("Application Not Responding", _thread);
        this.stackTraces = map;
    }
}
