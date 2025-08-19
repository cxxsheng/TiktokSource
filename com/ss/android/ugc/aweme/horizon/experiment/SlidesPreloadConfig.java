package com.ss.android.ugc.aweme.horizon.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class SlidesPreloadConfig implements Serializable {

    @SerializedName("preload_horizontal_first_step")
    public int horizontalFirstStep;

    @SerializedName("preload_horizontal_next_step")
    public int horizontalNextStep;

    @SerializedName("preload_dynamic_cover")
    public boolean preloadCover;

    @SerializedName("preload_vertical_first_step")
    public int verticalFirstStep;

    @SerializedName("preload_vertical_next_step")
    public int verticalNextStep;

    @SerializedName("preload_vertical_pre_step")
    public int verticalPreStep;

    @SerializedName("preload_video_size")
    public int videoPreloadSize;

    public final int getHorizontalFirstStep() {
        return this.horizontalFirstStep;
    }

    public final int getHorizontalNextStep() {
        return this.horizontalNextStep;
    }

    public final boolean getPreloadCover() {
        return this.preloadCover;
    }

    public final int getVerticalFirstStep() {
        return this.verticalFirstStep;
    }

    public final int getVerticalNextStep() {
        return this.verticalNextStep;
    }

    public final int getVerticalPreStep() {
        return this.verticalPreStep;
    }

    public final int getVideoPreloadSize() {
        return this.videoPreloadSize;
    }

    public final void setHorizontalFirstStep(int i) {
        this.horizontalFirstStep = i;
    }

    public final void setHorizontalNextStep(int i) {
        this.horizontalNextStep = i;
    }

    public final void setPreloadCover(boolean z) {
        this.preloadCover = z;
    }

    public final void setVerticalFirstStep(int i) {
        this.verticalFirstStep = i;
    }

    public final void setVerticalNextStep(int i) {
        this.verticalNextStep = i;
    }

    public final void setVerticalPreStep(int i) {
        this.verticalPreStep = i;
    }

    public final void setVideoPreloadSize(int i) {
        this.videoPreloadSize = i;
    }
}
