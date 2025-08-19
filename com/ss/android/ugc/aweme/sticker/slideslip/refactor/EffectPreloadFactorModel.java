package com.ss.android.ugc.aweme.sticker.slideslip.refactor;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes9.dex */
public final class EffectPreloadFactorModel {

    @SerializedName("max_download_task_size")
    public int maxDownloadTaskSize = 6;

    @SerializedName("max_preload_task_size")
    public int maxPreloadTaskSize = 2;

    @SerializedName("left_preload_size")
    public int leftPreloadSize = 2;

    @SerializedName("right_preload_size")
    public int rightPreloadSize = 4;

    @SerializedName("preload_cancel_range_scale")
    public float preloadCancelRangeScale = 1.5f;

    public final int getLeftPreloadSize() {
        return this.leftPreloadSize;
    }

    public final int getMaxDownloadTaskSize() {
        return this.maxDownloadTaskSize;
    }

    public final int getMaxPreloadTaskSize() {
        return this.maxPreloadTaskSize;
    }

    public final float getPreloadCancelRangeScale() {
        return this.preloadCancelRangeScale;
    }

    public final int getRightPreloadSize() {
        return this.rightPreloadSize;
    }

    public final void setLeftPreloadSize(int i) {
        this.leftPreloadSize = i;
    }

    public final void setMaxDownloadTaskSize(int i) {
        this.maxDownloadTaskSize = i;
    }

    public final void setMaxPreloadTaskSize(int i) {
        this.maxPreloadTaskSize = i;
    }

    public final void setPreloadCancelRangeScale(float f) {
        this.preloadCancelRangeScale = f;
    }

    public final void setRightPreloadSize(int i) {
        this.rightPreloadSize = i;
    }
}
