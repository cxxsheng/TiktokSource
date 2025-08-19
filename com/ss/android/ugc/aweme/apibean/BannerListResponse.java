package com.ss.android.ugc.aweme.apibean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BannerListResponse extends BaseResponse {

    @SerializedName("banner_list")
    public final List<BannerStruct> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BannerListResponse) && Intrinsics.areEqual(this.a, ((BannerListResponse) obj).a);
    }

    public final int hashCode() {
        List<BannerStruct> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BannerListResponse(bannerList=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<BannerStruct> getBannerList() {
        return this.a;
    }

    public BannerListResponse() {
        this(null);
    }

    public BannerListResponse(List<BannerStruct> list) {
        this.a = list;
    }
}
