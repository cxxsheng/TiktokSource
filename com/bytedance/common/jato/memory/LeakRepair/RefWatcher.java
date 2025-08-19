package com.bytedance.common.jato.memory.LeakRepair;

import android.os.SystemClock;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class RefWatcher<T> {
    public static long[] sGcTimes = new long[3];
    public int gcHappenedCount;
    public WeakReference<Object> guard = new WeakReference<>(new Object());
    public boolean isLeaked;
    public boolean isRepaired;
    public long mLeakLiveDurationMills;
    public WeakReference<T> target;
    public String targetName;

    public void setRepaired() {
        this.isRepaired = true;
    }

    public WeakReference<T> getTarget() {
        return this.target;
    }

    public String getTargetName() {
        return this.targetName;
    }

    public boolean isLeaked() {
        return this.isLeaked;
    }

    public boolean isRepaired() {
        return this.isRepaired;
    }

    private boolean isGCHappened() {
        if (this.guard.get() == null) {
            return true;
        }
        return false;
    }

    public boolean isTargetReclaimed() {
        if (this.target.get() == null) {
            return true;
        }
        return false;
    }

    public void refreshGcTime() {
        if (!this.isLeaked && !this.isRepaired && !isTargetReclaimed()) {
            if (this.gcHappenedCount < 3) {
                if (isGCHappened()) {
                    sGcTimes[this.gcHappenedCount] = SystemClock.uptimeMillis();
                    this.gcHappenedCount++;
                    this.guard = new WeakReference<>(new Object());
                    return;
                }
                return;
            }
            if (SystemClock.uptimeMillis() - sGcTimes[0] < this.mLeakLiveDurationMills) {
                return;
            }
            this.isLeaked = true;
        }
    }

    public void setLeakCondition(long j) {
        this.mLeakLiveDurationMills = j;
    }

    public RefWatcher(T t2) {
        this.targetName = t2.getClass().getName();
        this.target = new WeakReference<>(t2);
    }
}
