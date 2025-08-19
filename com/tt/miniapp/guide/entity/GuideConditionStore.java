package com.tt.miniapp.guide.entity;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GuideConditionStore {
    public volatile GuideConditionResult conditionResult;
    public volatile RealTimeGuideConditionResult realTimeConditionResult;
    public AtomicLong coldLaunchTimestamp = new AtomicLong();
    public AtomicLong launchTimestamp = new AtomicLong();
    public final AtomicLong useDuration = new AtomicLong();
    public final AtomicLong showedAdTimes = new AtomicLong();
    public final AtomicLong remainCount = new AtomicLong();
    public final AtomicLong paySuccessTimes = new AtomicLong();

    public final AtomicLong getColdLaunchTimestamp() {
        return this.coldLaunchTimestamp;
    }

    public final GuideConditionResult getConditionResult() {
        return this.conditionResult;
    }

    public final AtomicLong getLaunchTimestamp() {
        return this.launchTimestamp;
    }

    public final AtomicLong getPaySuccessTimes() {
        return this.paySuccessTimes;
    }

    public final RealTimeGuideConditionResult getRealTimeConditionResult() {
        return this.realTimeConditionResult;
    }

    public final AtomicLong getRemainCount() {
        return this.remainCount;
    }

    public final AtomicLong getShowedAdTimes() {
        return this.showedAdTimes;
    }

    public final AtomicLong getUseDuration() {
        return this.useDuration;
    }

    public final void setColdLaunchTimestamp(AtomicLong atomicLong) {
        Intrinsics.checkNotNullParameter(atomicLong, "<set-?>");
        this.coldLaunchTimestamp = atomicLong;
    }

    public final void setLaunchTimestamp(AtomicLong atomicLong) {
        Intrinsics.checkNotNullParameter(atomicLong, "<set-?>");
        this.launchTimestamp = atomicLong;
    }

    public final void updateRealTimeConditionResult(RealTimeGuideConditionResult realTimeGuideConditionResult) {
        synchronized (this) {
            this.realTimeConditionResult = realTimeGuideConditionResult;
        }
    }

    public final void updateConditionResult(GuideConditionResult guideConditionResult) {
        synchronized (this) {
            this.conditionResult = guideConditionResult;
            if (guideConditionResult != null) {
                this.remainCount.getAndSet(guideConditionResult.getRemainPopupCount());
            }
        }
    }

    public final void reset(boolean z) {
        if (z) {
            this.coldLaunchTimestamp.set(0L);
        }
        this.launchTimestamp.set(0L);
        this.useDuration.set(0L);
        this.showedAdTimes.set(0L);
        this.paySuccessTimes.set(0L);
        this.remainCount.set(1L);
        this.conditionResult = null;
        this.realTimeConditionResult = null;
    }
}
