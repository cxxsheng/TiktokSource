package org.greenrobot.eventbus;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.logging.Level;

/* loaded from: classes46.dex */
public final class BackgroundPoster implements Runnable, Poster {
    public CallbackRunnable _d_p;
    public final EventBus eventBus;
    public volatile boolean executorRunning;
    public final PendingPostQueue queue = new PendingPostQueue();

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                PendingPost pendingPostPoll = this.queue.poll(1000);
                if (pendingPostPoll == null) {
                    synchronized (this) {
                        pendingPostPoll = this.queue.poll();
                        if (pendingPostPoll == null) {
                            return;
                        }
                    }
                }
                this.eventBus.invokeSubscriber(pendingPostPoll);
            } catch (InterruptedException e) {
                Logger logger = this.eventBus.getLogger();
                Level level = Level.WARNING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(ThreadMethodProxy.currentThread().getName());
                sb.append(" was interruppted");
                logger.log(level, StringBuilderCache.release(sb), e);
                return;
            } finally {
                this.executorRunning = false;
            }
        }
    }

    public BackgroundPoster(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    @Override // org.greenrobot.eventbus.Poster
    public void enqueue(Subscription subscription, Object obj) {
        PendingPost pendingPostObtainPendingPost = PendingPost.obtainPendingPost(subscription, obj);
        synchronized (this) {
            this.queue.enqueue(pendingPostObtainPendingPost);
            if (!this.executorRunning) {
                this.executorRunning = true;
                this.eventBus.getExecutorService().execute(this);
            }
        }
    }
}
