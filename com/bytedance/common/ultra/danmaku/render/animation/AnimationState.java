package com.bytedance.common.ultra.danmaku.render.animation;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes14.dex */
public final class AnimationState implements IAnimationState {
    public AnimationState afterState;
    public int end;
    public int start;
    public long startTime;
    public static final Companion Companion = new Companion();
    public static final int $stable = 8;

    public static final class Companion {
    }

    public final AnimationState getAfterState() {
        return this.afterState;
    }

    public final int getEnd() {
        return this.end;
    }

    public final int getStart() {
        return this.start;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public AnimationState() {
        this(0, -1, System.currentTimeMillis(), null);
    }

    public final void setEnd(int i) {
        this.end = i;
    }

    public final void setStart(int i) {
        this.start = i;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setAfterState(AnimationState animationState) {
        Intrinsics.checkNotNullParameter(animationState, "<set-?>");
        this.afterState = animationState;
    }

    public final int getStartFrame(int i) {
        int i2 = this.start;
        if (i2 == 0) {
            return 0;
        }
        if (i2 != -1) {
            return i2;
        }
        return i - 1;
    }

    public final int getFrameCount(int i) {
        boolean z;
        int iIntValue;
        int iIntValue2;
        int i2 = this.start;
        if (i2 == -2 || this.end == -2) {
            return 1;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (numValueOf.intValue() == -1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = i - 1;
        }
        Integer numValueOf2 = Integer.valueOf(this.end);
        if (numValueOf2.intValue() == -1) {
            iIntValue2 = i - 1;
        } else {
            iIntValue2 = numValueOf2.intValue();
        }
        return RangesKt___RangesKt.coerceAtLeast((iIntValue2 - iIntValue) + 1, 1);
    }

    public AnimationState(int i, int i2, long j, AnimationState animationState) {
        this.start = i;
        this.end = i2;
        this.startTime = j;
        this.afterState = animationState == null ? this : animationState;
    }
}
