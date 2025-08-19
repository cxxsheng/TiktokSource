package com.ss.bytedance.ies.videoclip.api.track;

import android.graphics.Matrix;
import com.ss.bytedance.ies.videoclip.base.CGRect;

/* loaded from: classes8.dex */
public final class VideoConfiguration {
    public VideoConfigurationContentMode centerMode;
    public CGRect frame;
    public Matrix transform;

    public final VideoConfigurationContentMode getCenterMode() {
        return this.centerMode;
    }

    public final CGRect getFrame() {
        return this.frame;
    }

    public final Matrix getTransform() {
        return this.transform;
    }

    public final void setCenterMode(VideoConfigurationContentMode videoConfigurationContentMode) {
        this.centerMode = videoConfigurationContentMode;
    }

    public final void setFrame(CGRect cGRect) {
        this.frame = cGRect;
    }

    public final void setTransform(Matrix matrix) {
        this.transform = matrix;
    }
}
