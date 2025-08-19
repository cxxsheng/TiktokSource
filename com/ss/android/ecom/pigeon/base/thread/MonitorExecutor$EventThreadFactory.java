package com.ss.android.ecom.pigeon.base.thread;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttm.player.MediaPlayer;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS108S1000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class MonitorExecutor$EventThreadFactory implements ThreadFactory {
    public static final AtomicInteger d = new AtomicInteger(1);
    public final Lazy a;
    public final AtomicInteger b;
    public final Lazy c;

    public MonitorExecutor$EventThreadFactory(String poolName) {
        Intrinsics.checkNotNullParameter(poolName, "poolName");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.b = new AtomicInteger(1);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS108S1000000_10(poolName, 0));
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = (ThreadGroup) this.a.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) this.c.getValue());
        sb.append(this.b.getAndIncrement());
        TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L);
        if (transmitThread.isDaemon()) {
            transmitThread.setDaemon(false);
        }
        if (transmitThread.getPriority() != 10) {
            ThreadMethodProxy.setPriority(transmitThread, 10);
        }
        return transmitThread;
    }
}
