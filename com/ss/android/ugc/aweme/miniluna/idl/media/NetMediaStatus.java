package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.DigitalAssetInfo;

/* loaded from: classes42.dex */
public final class NetMediaStatus {

    @SerializedName("digital_track_info")
    public final DigitalAssetInfo digitalTrackInfo;

    @SerializedName("id")
    public final String id;

    @SerializedName("label_info")
    public final NetLabelInfo labelInfo;

    @SerializedName("limited_free_info")
    public final NetLimitedFreeInfo limitedFreeInfo;

    @SerializedName("risk_result")
    public final Integer riskResult;

    @SerializedName("status")
    public final Integer status;

    public final DigitalAssetInfo getDigitalTrackInfo() {
        return this.digitalTrackInfo;
    }

    public final String getId() {
        return this.id;
    }

    public final NetLabelInfo getLabelInfo() {
        return this.labelInfo;
    }

    public final NetLimitedFreeInfo getLimitedFreeInfo() {
        return this.limitedFreeInfo;
    }

    public final Integer getRiskResult() {
        return this.riskResult;
    }

    public final Integer getStatus() {
        return this.status;
    }
}
