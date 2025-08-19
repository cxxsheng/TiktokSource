package com.ss.android.ugc.bytex.pthread.base.convergence.external;

/* loaded from: classes21.dex */
public interface IThreadMonitor {

    public static final class DefaultImpls {
        public static void afterLooperPrepared(IThreadMonitor iThreadMonitor, Thread thread) {
        }
    }

    void afterLooperPrepared(Thread thread);

    void onThreadExit(Thread thread);

    void onThreadRunning(Thread thread);

    void onThreadStart(Thread thread, int i);
}
