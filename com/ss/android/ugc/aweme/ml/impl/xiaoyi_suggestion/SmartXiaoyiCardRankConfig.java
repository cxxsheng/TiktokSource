package com.ss.android.ugc.aweme.ml.impl.xiaoyi_suggestion;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartXiaoyiCardRankConfig extends SmartSceneConfig {

    @SerializedName("data_track_enable")
    public boolean dataTrackEnable;

    @SerializedName("report_enable")
    public boolean reportEnable;

    @SerializedName("report_ratio")
    public float reportRatio;

    public final boolean getDataTrackEnable() {
        return this.dataTrackEnable;
    }

    public final boolean getReportEnable() {
        return this.reportEnable;
    }

    public final float getReportRatio() {
        return this.reportRatio;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartXiaoyiCardRankConfig() {
        setScene("smart_xiaoyi_card_rank_service");
        this.outType = "classify";
        this.reportRatio = 0.5f;
    }

    public final void setDataTrackEnable(boolean z) {
        this.dataTrackEnable = z;
    }

    public final void setReportEnable(boolean z) {
        this.reportEnable = z;
    }

    public final void setReportRatio(float f) {
        this.reportRatio = f;
    }
}
