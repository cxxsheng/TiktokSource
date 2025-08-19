package com.ss.android.ugc.aweme.poi.model.feed;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiSpuRequest extends BaseResponse {

    @SerializedName("poi")
    public final PoiStruct a;

    public final PoiStruct getPoiStruct() {
        return this.a;
    }

    public PoiSpuRequest(PoiStruct poiStruct) {
        Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
        this.a = poiStruct;
    }
}
