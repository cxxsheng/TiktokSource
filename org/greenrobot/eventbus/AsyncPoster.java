package org.greenrobot.eventbus;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes46.dex */
public class AsyncPoster implements Runnable, Poster {
    public CallbackRunnable _d_p;
    public final EventBus eventBus;
    public final PendingPostQueue queue = new PendingPostQueue();

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        PendingPost pendingPostPoll = this.queue.poll();
        if (pendingPostPoll != null) {
            this.eventBus.invokeSubscriber(pendingPostPoll);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }

    public AsyncPoster(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    @Override // org.greenrobot.eventbus.Poster
    public void enqueue(Subscription subscription, Object obj) {
        this.queue.enqueue(PendingPost.obtainPendingPost(subscription, obj));
        this.eventBus.getExecutorService().execute(this);
    }
}
