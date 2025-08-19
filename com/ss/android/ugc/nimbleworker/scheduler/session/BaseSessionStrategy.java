package com.ss.android.ugc.nimbleworker.scheduler.session;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes21.dex */
public abstract class BaseSessionStrategy implements SessionStrategy {
    public static final AtomicLong auto = new AtomicLong(0);
    public volatile long id;

    @Override // com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy
    public final long id() {
        return this.id;
    }

    public BaseSessionStrategy() {
        AtomicLong atomicLong = auto;
        this.id = atomicLong.incrementAndGet();
        if (this.id < 0) {
            synchronized (this) {
                this.id = atomicLong.incrementAndGet();
                if (this.id < 0) {
                    atomicLong.set(0L);
                    this.id = atomicLong.incrementAndGet();
                }
            }
        }
    }
}
