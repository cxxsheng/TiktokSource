package com.ss.android.ugc.aweme.miniapp_api.model.profile;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes36.dex */
public final class MiniAppGuidancePopupResponse extends BaseResponse {

    @SerializedName("sidebar_guidance_info")
    public final MiniAppGuidancePopupInfo guidancePopupInfo;

    public final MiniAppGuidancePopupInfo getGuidancePopupInfo() {
        return this.guidancePopupInfo;
    }
}
