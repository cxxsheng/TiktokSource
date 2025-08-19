package com.ss.android.ugc.aweme.challenge.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiChallengeRelatedListResponse extends BaseResponse {

    @SerializedName("poi_list")
    public final List<ChallengeRelatedPoi> poiList;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiChallengeRelatedListResponse) && Intrinsics.areEqual(this.poiList, ((PoiChallengeRelatedListResponse) obj).poiList);
    }

    public final int hashCode() {
        List<ChallengeRelatedPoi> list = this.poiList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiChallengeRelatedListResponse(poiList=");
        sb.append(this.poiList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ChallengeRelatedPoi> getPoiList() {
        return this.poiList;
    }

    public PoiChallengeRelatedListResponse(List<ChallengeRelatedPoi> list) {
        this.poiList = list;
    }
}
