package io.reactivex.internal.schedulers;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes27.dex */
public final class RxThreadFactory extends AtomicLong implements ThreadFactory {
    public static final long serialVersionUID = -7789753024099756196L;
    public final boolean nonBlocking;
    public final String prefix;
    public final int priority;

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RxThreadFactory[");
        sb.append(this.prefix);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public RxThreadFactory(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        TransmitThread transmitThread;
        final String str = this.prefix + '-' + incrementAndGet();
        if (this.nonBlocking) {
            transmitThread = new TransmitThread(runnable, str) { // from class: X.0sWj
                public CallbackRunnable _d_p;
            };
        } else {
            transmitThread = new TransmitThread(runnable, str);
        }
        ThreadMethodProxy.setPriority(transmitThread, this.priority);
        transmitThread.setDaemon(true);
        return transmitThread;
    }

    public RxThreadFactory(String str, int i) {
        this(str, i, false);
    }

    public RxThreadFactory(String str, int i, boolean z) {
        this.prefix = str;
        this.priority = i;
        this.nonBlocking = z;
    }
}
