package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiCouponScopeResponse extends BaseResponse {

    @SerializedName("poi_info_list")
    public List<SimplePoiInfoStruct> a;

    @SerializedName("cursor")
    public final long b;

    @SerializedName("has_more")
    public boolean c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiCouponScopeResponse)) {
            return false;
        }
        PoiCouponScopeResponse poiCouponScopeResponse = (PoiCouponScopeResponse) obj;
        return Intrinsics.areEqual(this.a, poiCouponScopeResponse.a) && this.b == poiCouponScopeResponse.b && this.c == poiCouponScopeResponse.c;
    }

    public final int hashCode() {
        List<SimplePoiInfoStruct> list = this.a;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.b;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.c ? 1231 : 1237);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCouponScopeResponse(poiList=");
        sb.append(this.a);
        sb.append(", cursor=");
        sb.append(this.b);
        sb.append(", hasMore=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCursor() {
        return this.b;
    }

    public final boolean getHasMore() {
        return this.c;
    }

    public final List<SimplePoiInfoStruct> getPoiList() {
        return this.a;
    }

    public final void setHasMore(boolean z) {
        this.c = z;
    }

    public PoiCouponScopeResponse(List<SimplePoiInfoStruct> list, long j, boolean z) {
        this.a = list;
        this.b = j;
        this.c = z;
    }
}
