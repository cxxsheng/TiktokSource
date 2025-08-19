package com.ss.android.ugc.bytex.pthread.base.convergence.hook;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadMonitor;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.ThreadUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.PriorityProvider;
import java.lang.Thread;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public abstract class ThreadProxyWrapper extends Thread implements IThreadProxyProvider, PriorityProvider {
    public int enableType;
    public int priorityValue;
    public int threadType;

    public ThreadProxyWrapper() {
        this((ThreadGroup) null, (Runnable) null);
    }

    public ThreadProxyWrapper(Runnable runnable) {
        this((ThreadGroup) null, runnable);
    }

    public ThreadProxyWrapper(Runnable runnable, String str) {
        this(null, runnable, str);
    }

    public ThreadProxyWrapper(String str) {
        this(null, null, str);
    }

    public ThreadProxyWrapper(ThreadGroup threadGroup, Runnable runnable) {
        super(ThreadUtils.getThreadInitGroup(threadGroup), runnable);
        this.priorityValue = 6;
        this.threadType = 1;
    }

    public ThreadProxyWrapper(ThreadGroup threadGroup, Runnable runnable, String str) {
        this(threadGroup, runnable, str, 0L);
    }

    public ThreadProxyWrapper(ThreadGroup threadGroup, Runnable runnable, String str, long j) {
        super(ThreadUtils.getThreadInitGroup(threadGroup), runnable, str, j);
        this.priorityValue = 6;
        this.threadType = 1;
    }

    public ThreadProxyWrapper(ThreadGroup threadGroup, String str) {
        this(threadGroup, null, str);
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

    public final int getThreadType() {
        return this.threadType;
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

    public final void setThreadType(int i) {
        this.threadType = i;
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
            threadMonitor.onThreadStart(this, this.threadType);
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

    @Override // java.lang.Thread
    public String toString() {
        if (!SuperThreadPool.INSTANCE.getEnableThreadToStringOpt()) {
            String string = super.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "super<Thread>.toString()");
            return string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Thread[");
        sb.append(getName());
        sb.append(',');
        sb.append(getPriority());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }
}
