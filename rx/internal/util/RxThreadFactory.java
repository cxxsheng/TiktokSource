package rx.internal.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes41.dex */
public final class RxThreadFactory extends AtomicLong implements ThreadFactory {
    public static final ThreadFactory NONE = new ThreadFactory() { // from class: X.19nI
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            throw new AssertionError("No threads allowed.");
        }
    };
    public static final long serialVersionUID = -8841098858898482335L;
    public final String prefix;

    public RxThreadFactory(String str) {
        this.prefix = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.prefix);
        sb.append(incrementAndGet());
        TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
        transmitThread.setDaemon(true);
        return transmitThread;
    }
}
