package com.ss.android.ugc.aweme.miniapp_api.model.profile;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes36.dex */
public final class MiniAppDiamondListResponse extends BaseResponse {

    @SerializedName("entrance_infos")
    public final List<MiniAppDiamondInfo> miniAppDiamondList;

    public final List<MiniAppDiamondInfo> getMiniAppDiamondList() {
        return this.miniAppDiamondList;
    }
}
