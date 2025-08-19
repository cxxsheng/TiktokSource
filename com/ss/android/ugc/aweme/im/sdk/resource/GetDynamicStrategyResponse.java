package com.ss.android.ugc.aweme.im.sdk.resource;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes29.dex */
public final class GetDynamicStrategyResponse extends BaseResponse {

    @SerializedName("actionbar_response")
    public DynamicAcbResponse a;

    @SerializedName("feature_panel_response")
    public DynamicFeaturePanelResponse b;

    @SerializedName("last_update_time")
    public Long c;

    public final DynamicAcbResponse LJJLIIIJLJLI() {
        return this.a;
    }

    public final DynamicFeaturePanelResponse LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final Long getLastUpdateTime() {
        return this.c;
    }

    public final void setLastUpdateTime(Long l) {
        this.c = l;
    }
}
