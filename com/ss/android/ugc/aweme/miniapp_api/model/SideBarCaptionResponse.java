package com.ss.android.ugc.aweme.miniapp_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes36.dex */
public final class SideBarCaptionResponse extends BaseResponse {

    @SerializedName("component_toast")
    public SideBarCaptionComponentInfo component;

    @SerializedName("distribute_extra")
    public String distributeExtra;

    public final SideBarCaptionComponentInfo getComponent() {
        return this.component;
    }

    public final String getDistributeExtra() {
        return this.distributeExtra;
    }

    public final void setComponent(SideBarCaptionComponentInfo sideBarCaptionComponentInfo) {
        this.component = sideBarCaptionComponentInfo;
    }

    public final void setDistributeExtra(String str) {
        this.distributeExtra = str;
    }
}
