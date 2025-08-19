package com.ss.android.ugc.aweme.poi.familiar;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import com.ss.android.ugc.aweme.poi.rate.model.PoiTagRateStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiRateDetailResponse extends BaseResponse {

    @SerializedName("tag_rate_info")
    public final PoiTagRateStruct a;

    @SerializedName("poi_ext")
    public final PoiExtension b;

    @SerializedName("spu_info")
    public final PoiSpuStruct c;

    @SerializedName("content_tags")
    public final List<Object> d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiRateDetailResponse)) {
            return false;
        }
        PoiRateDetailResponse poiRateDetailResponse = (PoiRateDetailResponse) obj;
        return Intrinsics.areEqual(this.a, poiRateDetailResponse.a) && Intrinsics.areEqual(this.b, poiRateDetailResponse.b) && Intrinsics.areEqual(this.c, poiRateDetailResponse.c) && Intrinsics.areEqual(this.d, poiRateDetailResponse.d);
    }

    public final int hashCode() {
        PoiTagRateStruct poiTagRateStruct = this.a;
        int iHashCode = (poiTagRateStruct == null ? 0 : poiTagRateStruct.hashCode()) * 31;
        PoiExtension poiExtension = this.b;
        int iHashCode2 = (iHashCode + (poiExtension == null ? 0 : poiExtension.hashCode())) * 31;
        PoiSpuStruct poiSpuStruct = this.c;
        int iHashCode3 = (iHashCode2 + (poiSpuStruct == null ? 0 : poiSpuStruct.hashCode())) * 31;
        List<Object> list = this.d;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRateDetailResponse(tagRateInfo=");
        sb.append(this.a);
        sb.append(", poiExt=");
        sb.append(this.b);
        sb.append(", spuInfo=");
        sb.append(this.c);
        sb.append(", contentTags=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PoiRateDetailResponse() {
        this(null, null, null, null);
    }

    public PoiRateDetailResponse(PoiTagRateStruct poiTagRateStruct, PoiExtension poiExtension, PoiSpuStruct poiSpuStruct, List<Object> list) {
        this.a = poiTagRateStruct;
        this.b = poiExtension;
        this.c = poiSpuStruct;
        this.d = list;
    }
}
