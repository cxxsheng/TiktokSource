package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiAwemeRankResponse extends BaseResponse {

    @SerializedName("poi_aweme_rank_list")
    public final List<Object> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiAwemeRankResponse) && Intrinsics.areEqual(this.a, ((PoiAwemeRankResponse) obj).a);
    }

    public final int hashCode() {
        List<Object> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAwemeRankResponse(poiAwemeRankList=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PoiAwemeRankResponse(List<Object> list) {
        this.a = list;
    }
}
