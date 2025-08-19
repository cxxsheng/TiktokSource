package com.ss.android.ugc.aweme.miniapp_api.model.profile;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes36.dex */
public final class MiniAppBannerListResponse extends BaseResponse {

    @SerializedName("micro_app_infos")
    public final List<MiniAppBannerInfo> microAppInfoList;

    public final List<MiniAppBannerInfo> getMicroAppInfoList() {
        return this.microAppInfoList;
    }
}
