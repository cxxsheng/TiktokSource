package com.bytedance.im.core.internal.task.db;

import X.InterfaceC20424114pA;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes37.dex */
public final class ThreadControlExecutor implements InterfaceC20424114pA, ThreadFactory {
    public final IMSdkContext a;
    public final AtomicInteger b;
    public final AtomicLong c;
    public ThreadPoolExecutor d;
    public volatile boolean e;
    public final String f;
    public final String g;

    public final boolean LIZ() {
        if (ThreadUtils.LIZIZ()) {
            return false;
        }
        String name = ThreadMethodProxy.currentThread().getName();
        Intrinsics.checkNotNull(name);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(this.f);
        if (!StringsKt__StringsJVMKt.startsWith$default(name, StringBuilderCache.release(sb), false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(name, this.f, false, 2, null)) {
            return false;
        }
        return true;
    }

    public final void LIZIZ() {
        IMLogInternal iMLogInternal = this.a.getIMLogInternal();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DbTask executor ");
        sb.append(this.g);
        sb.append(" shutdown");
        iMLogInternal.i(StringBuilderCache.release(sb));
        ThreadPoolExecutor threadPoolExecutor = this.d;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
        }
        this.e = true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Executor(name='");
        sb.append(this.g);
        sb.append("', group='");
        sb.append(this.f);
        sb.append("', taskCount=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.g);
        sb.append('-');
        sb.append(this.b.getAndIncrement());
        TransmitThread transmitThread = new TransmitThread(null, runnable, StringBuilderCache.release(sb));
        ThreadMethodProxy.setPriority(transmitThread, 10);
        return transmitThread;
    }

    public ThreadControlExecutor(IMSdkContext imSdkContext, String name) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = imSdkContext;
        this.b = new AtomicInteger(0);
        this.c = new AtomicLong(0L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK-DB-");
        sb.append(name);
        String strRelease = StringBuilderCache.release(sb);
        this.f = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append('-');
        sb2.append(System.currentTimeMillis());
        String strRelease2 = StringBuilderCache.release(sb2);
        this.g = strRelease2;
        IMLogInternal iMLogInternal = imSdkContext.getIMLogInternal();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("DbTask new executor ");
        sb3.append(strRelease2);
        iMLogInternal.i(StringBuilderCache.release(sb3));
    }
}
