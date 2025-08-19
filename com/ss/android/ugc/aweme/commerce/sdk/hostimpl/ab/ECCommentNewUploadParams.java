package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class ECCommentNewUploadParams implements Serializable {

    @SerializedName("camera_block_opt")
    public int cameraBlockOpt;

    @SerializedName("pre_heat_num")
    public int preHeatNum;

    @SerializedName("max_fail_retry_time")
    public int maxFailRetryTime = 120;

    @SerializedName("slice_threshold")
    public int sliceThreshold = 1073741824;

    @SerializedName("slice_size")
    public int sliceSize = 536870912;

    @SerializedName("slice_socket_num")
    public int sliceSocketNum = 2;

    public final int getCameraBlockOpt() {
        return this.cameraBlockOpt;
    }

    public final int getMaxFailRetryTime() {
        return this.maxFailRetryTime;
    }

    public final int getPreHeatNum() {
        return this.preHeatNum;
    }

    public final int getSliceSize() {
        return this.sliceSize;
    }

    public final int getSliceSocketNum() {
        return this.sliceSocketNum;
    }

    public final int getSliceThreshold() {
        return this.sliceThreshold;
    }

    public final void setCameraBlockOpt(int i) {
        this.cameraBlockOpt = i;
    }

    public final void setMaxFailRetryTime(int i) {
        this.maxFailRetryTime = i;
    }

    public final void setPreHeatNum(int i) {
        this.preHeatNum = i;
    }

    public final void setSliceSize(int i) {
        this.sliceSize = i;
    }

    public final void setSliceSocketNum(int i) {
        this.sliceSocketNum = i;
    }

    public final void setSliceThreshold(int i) {
        this.sliceThreshold = i;
    }
}
