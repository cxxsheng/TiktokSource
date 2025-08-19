package com.bytedance.ies.util.thread;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public abstract class ApiThread implements Runnable, Comparable<ApiThread> {
    public CallbackRunnable _d_p;

    public enum Priority {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    static {
        new Object() { // from class: X.0IHp
            {
                new PriorityBlockingQueue();
                new PriorityBlockingQueue();
            }
        };
        new AtomicBoolean(false);
        new AtomicInteger();
    }

    @Override // java.lang.Comparable
    public final int compareTo(ApiThread apiThread) {
        apiThread.getClass();
        return 0;
    }
}
