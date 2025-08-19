package com.ss.android.ugc.bytex.pthread.base.convergence.core;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Set;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes3.dex */
public final class ExemptThreadFactory implements ThreadFactory {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final boolean debugMode;
    public final boolean enableMonitor;
    public final ThreadGroup group;
    public String namePrefix;
    public final AtomicInteger threadNumber;
    public final Lazy threadSet$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ExemptThreadFactory.class), "threadSet", "getThreadSet()Ljava/util/Set;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public ExemptThreadFactory(String str, boolean z, boolean z2) {
        ThreadGroup threadGroup;
        this.namePrefix = str;
        this.debugMode = z;
        this.enableMonitor = z2;
        this.threadNumber = new AtomicInteger(1);
        this.threadSet$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(285));
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            threadGroup = securityManager.getThreadGroup();
        } else {
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            threadGroup = threadCurrentThread.getThreadGroup();
        }
        this.group = threadGroup;
    }

    private final Set<Thread> getThreadSet() {
        Lazy lazy = this.threadSet$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Set) lazy.getValue();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        ThreadGroup threadGroup = this.group;
        Runnable runnable2 = new Runnable() { // from class: com.ss.android.ugc.bytex.pthread.base.convergence.core.ExemptThreadFactory$newThread$t$1
            @Override // java.lang.Runnable
            public final void run() {
                IThreadMonitor threadMonitor = this.this$0.enableMonitor ? SuperThreadPool.INSTANCE.getThreadMonitor() : null;
                if (threadMonitor != null) {
                    Thread threadCurrentThread = Thread.currentThread();
                    Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
                    threadMonitor.onThreadRunning(threadCurrentThread);
                }
                try {
                    Runnable runnable3 = runnable;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                } finally {
                    if (threadMonitor != null) {
                        Thread threadCurrentThread2 = Thread.currentThread();
                        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread2, "Thread.currentThread()");
                        threadMonitor.onThreadExit(threadCurrentThread2);
                    }
                }
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.namePrefix);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(this.threadNumber.getAndIncrement());
        CoreThread coreThread = new CoreThread(threadGroup, runnable2, StringBuilderCache.release(sb), 0L);
        if (coreThread.isDaemon()) {
            coreThread.setDaemon(false);
        }
        if (coreThread.getPriority() != 5) {
            coreThread.setPriority(5);
        }
        if (this.debugMode) {
            synchronized (getThreadSet()) {
                getThreadSet().add(coreThread);
            }
        }
        return coreThread;
    }

    public final void printAllThreadStackTrace(String str) {
        if (this.debugMode) {
            synchronized (getThreadSet()) {
                for (Thread thread : getThreadSet()) {
                }
            }
        }
    }

    public ExemptThreadFactory() {
        this(null, false, false);
    }
}
