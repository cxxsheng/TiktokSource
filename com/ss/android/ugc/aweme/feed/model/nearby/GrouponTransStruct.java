package com.ss.android.ugc.aweme.feed.model.nearby;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class GrouponTransStruct {

    @SerializedName("page_type")
    public final int pageType;

    @SerializedName("room_type_v2")
    public final String roomTypeV2 = "";

    @SerializedName("brand_id")
    public final String brandId = "";

    @SerializedName("recommend_info")
    public final String recommendInfo = "";

    public final String LIZ() {
        return this.brandId;
    }

    public final int LIZIZ() {
        return this.pageType;
    }

    public final String LIZJ() {
        return this.recommendInfo;
    }

    public final String LIZLLL() {
        return this.roomTypeV2;
    }
}
