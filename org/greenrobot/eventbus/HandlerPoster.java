package org.greenrobot.eventbus;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import org.greenrobot.eventbus.performance.PerformanceConfig;

/* loaded from: classes46.dex */
public class HandlerPoster extends TransmitHandler implements Poster {
    public final EventBus eventBus;
    public boolean handlerActive;
    public final PendingPostQueue queue;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            org_greenrobot_eventbus_HandlerPoster_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public void org_greenrobot_eventbus_HandlerPoster_fork_by_async_handleMessage(Message message) {
        int i;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            PerformanceConfig performanceConfig = EventBus.PERFORMANCE_CONFIG;
            if (performanceConfig != null && performanceConfig.enableOptMainThreadPost) {
                i = performanceConfig.maxMainThreadCost;
            } else {
                i = 10;
            }
            do {
                PendingPost pendingPostPoll = this.queue.poll();
                if (pendingPostPoll == null) {
                    synchronized (this) {
                        pendingPostPoll = this.queue.poll();
                        if (pendingPostPoll == null) {
                            return;
                        }
                    }
                }
                this.eventBus.invokeSubscriber(pendingPostPoll);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < i);
            if (sendMessage(obtainMessage())) {
                this.handlerActive = true;
                return;
            }
            throw new EventBusException("Could not send handler message");
        } finally {
            this.handlerActive = false;
        }
    }

    public HandlerPoster(EventBus eventBus, Looper looper) {
        super(looper);
        this.eventBus = eventBus;
        this.queue = new PendingPostQueue();
    }

    @Override // org.greenrobot.eventbus.Poster
    public void enqueue(Subscription subscription, Object obj) {
        PendingPost pendingPostObtainPendingPost = PendingPost.obtainPendingPost(subscription, obj);
        synchronized (this) {
            this.queue.enqueue(pendingPostObtainPendingPost);
            if (!this.handlerActive) {
                this.handlerActive = true;
                if (!sendMessage(obtainMessage())) {
                    throw new EventBusException("Could not send handler message");
                }
            }
        }
    }
}
