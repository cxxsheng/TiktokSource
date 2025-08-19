package com.ss.android.ugc.aweme.poi.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.poi.model.feed.PoiClassRankBannerStruct;
import java.util.List;

/* loaded from: classes52.dex */
public class PoiCommonBannerResponse extends BaseResponse {

    @SerializedName("banner_list")
    public List<PoiClassRankBannerStruct> a;

    @SerializedName("banner_title")
    public PoiBannerTitle b;
}
