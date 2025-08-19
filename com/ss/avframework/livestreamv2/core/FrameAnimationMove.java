package com.ss.avframework.livestreamv2.core;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.core.LayerControl;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.AVLog;

/* loaded from: classes8.dex */
public class FrameAnimationMove extends FrameAnimationBase {
    public float mDeltaXPerFrame;
    public float mDeltaYPerFrame;

    public void updateRect(RectF rectF) {
    }

    @Override // com.ss.avframework.livestreamv2.core.FrameAnimationBase
    public void restore() {
        VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
        videoMixerDescription.copy(this.mCurrentDescription);
        RectF rectF = this.mTargetRect;
        videoMixerDescription.left = rectF.left;
        videoMixerDescription.top = rectF.top;
        videoMixerDescription.right = rectF.right;
        videoMixerDescription.bottom = rectF.bottom;
        updateDescription(videoMixerDescription);
    }

    @Override // com.ss.avframework.livestreamv2.core.FrameAnimationBase
    public void calculation() {
        int i;
        float fCenterX = this.mTargetRect.centerX() - this.mCurrentRect.centerX();
        float fCenterY = this.mTargetRect.centerY() - this.mCurrentRect.centerY();
        if ((fCenterX != 0.0f || fCenterY != 0.0f) && (i = this.mTotalFrames) != 0) {
            this.mDeltaXPerFrame = fCenterX / i;
            this.mDeltaYPerFrame = fCenterY / i;
            this.mContinue = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mDeltaXPerFrame ");
        sb.append(this.mDeltaXPerFrame);
        sb.append(" mDeltaYPerFrame ");
        sb.append(this.mDeltaYPerFrame);
        sb.append(" deltaX ");
        sb.append(fCenterX);
        sb.append(" deltaY ");
        sb.append(fCenterY);
        sb.append(" fps ");
        sb.append(this.mFps);
        sb.append(" totalFrames ");
        sb.append(this.mTotalFrames);
        sb.append(" continue ");
        sb.append(this.mContinue);
        AVLog.ioi("FrameAnimationMove", StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.livestreamv2.core.FrameAnimationBase
    public void update(VideoMixer.VideoMixerTexture videoMixerTexture) {
        update((VideoFrame) null);
    }

    @Override // com.ss.avframework.livestreamv2.core.FrameAnimationBase
    public void updateDescription(VideoMixer.VideoMixerDescription videoMixerDescription) {
        videoMixerDescription.setMode(2);
        AVLog.w("FrameAnimationMove", this.mCurrentRect.toShortString());
        this.mLayer.updateDescription(videoMixerDescription);
    }

    @Override // com.ss.avframework.livestreamv2.core.FrameAnimationBase
    public void update(VideoFrame videoFrame) {
        this.mCurrentAnimationFrameIndex++;
        if (valid()) {
            this.mCurrentRect.offset(this.mDeltaXPerFrame, this.mDeltaYPerFrame);
            VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
            updateRect(this.mCurrentRect);
            videoMixerDescription.copy(this.mCurrentDescription);
            RectF rectF = this.mCurrentRect;
            videoMixerDescription.left = rectF.left;
            videoMixerDescription.top = rectF.top;
            videoMixerDescription.right = rectF.right;
            videoMixerDescription.bottom = rectF.bottom;
            updateDescription(videoMixerDescription);
        }
        if (this.mCurrentAnimationFrameIndex >= this.mTotalFrames) {
            this.mContinue = false;
        }
    }

    public FrameAnimationMove(int i, LayerControl.Layer layer, long j, RectF rectF, int i2) {
        super(i, layer, j, rectF, i2);
    }
}
