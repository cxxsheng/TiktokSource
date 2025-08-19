package com.bytedance.common.ultra.danmaku.render.animation;

import android.graphics.Canvas;
import android.graphics.Paint;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AnimationController {
    public static final int $stable = 8;
    public final IAnimationRender frameRender;
    public AnimationState frameState;

    public final IAnimationRender getFrameRender() {
        return this.frameRender;
    }

    public final AnimationState getFrameState() {
        return this.frameState;
    }

    public final boolean isAnimating() {
        if (!Intrinsics.areEqual(this.frameState.getAfterState(), this.frameState) || this.frameState.getFrameCount(this.frameRender.getFrameCount()) > 1) {
            return true;
        }
        return false;
    }

    public final void setFrameState(AnimationState animationState) {
        Intrinsics.checkNotNullParameter(animationState, "<set-?>");
        this.frameState = animationState;
    }

    public AnimationController(IAnimationRender frameRender) {
        Intrinsics.checkNotNullParameter(frameRender, "frameRender");
        this.frameRender = frameRender;
        this.frameState = new AnimationState(0, -1, System.currentTimeMillis(), null);
    }

    public void renderFrame(Canvas canvas, Paint paint, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (!this.frameRender.getAnimationReady()) {
            return;
        }
        AnimationState afterState = this.frameState;
        if ((afterState.getStart() == -2 || afterState.getEnd() == -2) && Intrinsics.areEqual(afterState.getAfterState(), afterState)) {
            return;
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - afterState.getStartTime()) * (this.frameRender.getFrameCount() / this.frameRender.getDuration()));
        while (iCurrentTimeMillis >= afterState.getFrameCount(this.frameRender.getFrameCount())) {
            iCurrentTimeMillis -= afterState.getFrameCount(this.frameRender.getFrameCount());
            long startTime = afterState.getStartTime() + ((int) (afterState.getFrameCount(this.frameRender.getFrameCount()) / r6));
            afterState = afterState.getAfterState();
            afterState.setStartTime(startTime);
        }
        this.frameState = afterState;
        if (afterState.getStart() != -2 && afterState.getEnd() != -2) {
            IAnimationRender iAnimationRender = this.frameRender;
            iAnimationRender.render(canvas, paint, iCurrentTimeMillis + afterState.getStartFrame(iAnimationRender.getFrameCount()), i, i2, i3, i4);
        }
    }
}
