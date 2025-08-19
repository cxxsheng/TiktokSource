package com.ss.android.ugc.bytex.pthread.base.convergence.hook;

import android.os.HandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadMonitor;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.PriorityProvider;
import java.lang.Thread;

/* loaded from: classes21.dex */
public abstract class HandlerThreadProxyWrapper extends HandlerThread implements IThreadProxyProvider, PriorityProvider {
    public int enableType;
    public int priorityValue;

    public HandlerThreadProxyWrapper(String str) {
        super(str);
        this.priorityValue = 6;
    }

    public HandlerThreadProxyWrapper(String str, int i) {
        super(str, i);
        this.priorityValue = 6;
    }

    @Override // java.lang.Thread
    public int countStackFrames() {
        Thread attachThread;
        IThreadProxy proxy = getProxy();
        return (proxy == null || (attachThread = proxy.getAttachThread()) == null) ? super.countStackFrames() : attachThread.countStackFrames();
    }

    @Override // java.lang.Thread
    public StackTraceElement[] getStackTrace() {
        Thread attachThread;
        StackTraceElement[] stackTrace;
        IThreadProxy proxy = getProxy();
        return (proxy == null || (attachThread = proxy.getAttachThread()) == null || (stackTrace = attachThread.getStackTrace()) == null) ? super.getStackTrace() : stackTrace;
    }

    @Override // java.lang.Thread
    public Thread.State getState() {
        Thread.State state;
        IThreadProxy proxy = getProxy();
        return (proxy == null || (state = proxy.getState()) == null) ? super.getState() : state;
    }

    @Override // java.lang.Thread
    public void interrupt() {
        Thread attachThread;
        IThreadProxy proxy = getProxy();
        if (proxy == null || (attachThread = proxy.getAttachThread()) == null) {
            super.interrupt();
        } else {
            attachThread.interrupt();
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxyProvider
    public boolean isEnable() {
        return this.enableType == 1;
    }

    @Override // java.lang.Thread
    public boolean isInterrupted() {
        Thread attachThread;
        IThreadProxy proxy = getProxy();
        return (proxy == null || (attachThread = proxy.getAttachThread()) == null) ? super.isInterrupted() : attachThread.isInterrupted();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.PriorityProvider
    public int priorityAffinity() {
        return this.priorityValue;
    }

    @Override // java.lang.Thread
    public void setContextClassLoader(ClassLoader classLoader) {
        super.setContextClassLoader(classLoader);
        IThreadProxy proxy = getProxy();
        if (proxy != null) {
            proxy.setContextClassLoader(classLoader);
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxyProvider
    public void setEnable(int i) {
        if (this.enableType == -1) {
            return;
        }
        this.enableType = i;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxyProvider
    public void setPriorityAffinity(int i) {
        this.priorityValue = i;
    }

    @Override // java.lang.Thread
    public void setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        super.setUncaughtExceptionHandler(uncaughtExceptionHandler);
        IThreadProxy proxy = getProxy();
        if (proxy != null) {
            proxy.setUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
    }

    @Override // java.lang.Thread
    public void start() {
        IThreadMonitor threadMonitor = SuperThreadPool.INSTANCE.getThreadMonitor();
        if (threadMonitor != null) {
            threadMonitor.onThreadStart(this, 4);
        }
        if (!isEnable()) {
            super.start();
            return;
        }
        IThreadProxy proxy = getProxy();
        if (proxy != null) {
            proxy.start();
        } else {
            super.start();
        }
    }
}
