package com.ss.android.ugc.aweme.poi.ugc.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.poi.model.feed.PoiSimpleUserStruct;

/* loaded from: classes38.dex */
public final class AnonymousStatusResponse extends BaseResponse {

    @SerializedName("user_info")
    public final PoiSimpleUserStruct a;

    @SerializedName("rate_id")
    public final String b;

    public final PoiSimpleUserStruct LJJLIIIJLJLI() {
        return this.a;
    }

    public AnonymousStatusResponse() {
        this(null, null);
    }

    public AnonymousStatusResponse(PoiSimpleUserStruct poiSimpleUserStruct, String str) {
        this.a = poiSimpleUserStruct;
        this.b = str;
    }
}
