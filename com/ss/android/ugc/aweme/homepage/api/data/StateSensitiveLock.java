package com.ss.android.ugc.aweme.homepage.api.data;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes36.dex */
public class StateSensitiveLock extends ReentrantLock {
    public volatile boolean mReleased;

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public boolean tryLock() {
        if (!this.mReleased) {
            return super.tryLock();
        }
        return true;
    }

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public void unlock() {
        this.mReleased = true;
        if (isHeldByCurrentThread()) {
            super.unlock();
        }
    }

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public boolean tryLock(long j, TimeUnit timeUnit) {
        if (!this.mReleased) {
            return super.tryLock(j, timeUnit);
        }
        return true;
    }
}
