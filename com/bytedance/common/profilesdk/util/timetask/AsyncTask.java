package com.bytedance.common.profilesdk.util.timetask;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes21.dex */
public abstract class AsyncTask implements Runnable {
    public CallbackRunnable _d_p;
    public final long mInitialDelay;
    public boolean mIsLoop;
    public long mLoopInterval;

    public final long getInitialDelay() {
        return this.mInitialDelay;
    }

    public final long getLoopInterval() {
        return this.mLoopInterval;
    }

    public final boolean isLoop() {
        return this.mIsLoop;
    }

    public AsyncTask() {
        this(0L);
    }

    public AsyncTask(long j) {
        this(j, 0L);
    }

    public AsyncTask(long j, long j2) {
        this.mInitialDelay = j;
        this.mLoopInterval = j2;
        if (j2 > 0) {
            this.mIsLoop = true;
        }
    }
}
