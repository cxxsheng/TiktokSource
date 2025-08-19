package javax.jmdns.impl.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes3.dex */
public class NamedThreadFactory implements ThreadFactory {
    public final ThreadFactory _delegate = Executors.defaultThreadFactory();
    public final String _namePrefix;

    public NamedThreadFactory(String str) {
        this._namePrefix = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = this._delegate.newThread(runnable);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this._namePrefix);
        sb.append(' ');
        sb.append(threadNewThread.getName());
        ThreadMethodProxy.setName(threadNewThread, StringBuilderCache.release(sb));
        return threadNewThread;
    }
}
