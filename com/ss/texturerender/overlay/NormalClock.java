package com.ss.texturerender.overlay;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TextureRenderLog;

/* loaded from: classes46.dex */
public class NormalClock {
    public int mTexType;
    public final String TAG = TextureRenderLog.getLogTag(this);
    public long mPts = 0;
    public long mUpdateTime = 0;
    public int mStatus = 3;
    public boolean mIsUpdated = false;

    public synchronized void pause() {
        this.mStatus = 2;
        this.mUpdateTime = 0L;
    }

    public synchronized void start() {
        this.mStatus = 1;
    }

    public synchronized long getClock() {
        long j;
        long jElapsedRealtime;
        j = this.mPts;
        jElapsedRealtime = 0;
        if (this.mUpdateTime > 0 && this.mStatus == 1) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.mUpdateTime;
        }
        return j + jElapsedRealtime;
    }

    public synchronized void stop() {
        this.mStatus = 3;
        this.mUpdateTime = 0L;
        this.mIsUpdated = false;
        this.mPts = 0L;
    }

    public NormalClock(int i) {
        this.mTexType = -1;
        this.mTexType = i;
    }

    public synchronized void updateClock(long j) {
        int i = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateClock masetr:");
        sb.append(j);
        sb.append(" mIsUpdated:");
        sb.append(this.mIsUpdated);
        sb.append(" mStatus:");
        sb.append(this.mStatus);
        TextureRenderLog.d(i, str, StringBuilderCache.release(sb));
        if (!this.mIsUpdated) {
            this.mIsUpdated = true;
            this.mStatus = 1;
        }
        if (this.mStatus == 1) {
            this.mPts = j;
            this.mUpdateTime = SystemClock.elapsedRealtime();
        }
    }
}
