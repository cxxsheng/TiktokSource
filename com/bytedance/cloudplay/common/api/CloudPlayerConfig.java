package com.bytedance.cloudplay.common.api;

/* loaded from: classes35.dex */
public final class CloudPlayerConfig {
    public boolean enableVideoFrame;
    public boolean isUseTextureView;
    public boolean isRenderToView = true;
    public int videoFrameFormat = 1;

    public final boolean getEnableVideoFrame() {
        return this.enableVideoFrame;
    }

    public final int getVideoFrameFormat() {
        return this.videoFrameFormat;
    }

    public final boolean isRenderToView() {
        return this.isRenderToView;
    }

    public final boolean isUseTextureView() {
        return this.isUseTextureView;
    }

    public final void setEnableVideoFrame(boolean z) {
        this.enableVideoFrame = z;
    }

    public final void setRenderToView(boolean z) {
        this.isRenderToView = z;
    }

    public final void setUseTextureView(boolean z) {
        this.isUseTextureView = z;
    }

    public final void setVideoFrameFormat(int i) {
        this.videoFrameFormat = i;
    }
}
