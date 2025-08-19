package com.ss.android.ugc.aweme.poi.ugc.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.poi.ugc.model.BrandSimplifyInfo;
import java.util.List;

/* loaded from: classes38.dex */
public final class UgcBrandListResponse extends BaseResponse {

    @SerializedName("brand_list")
    public final List<BrandSimplifyInfo> a;

    @SerializedName("next_cursor")
    public final int b;

    @SerializedName("has_more")
    public final boolean c;

    @SerializedName("total_count")
    public final int d;

    public final List<BrandSimplifyInfo> LJJLIIIJLJLI() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.c;
    }

    public final int getNextCursor() {
        return this.b;
    }

    public UgcBrandListResponse() {
        this(null, 0, false, 0);
    }

    public UgcBrandListResponse(List<BrandSimplifyInfo> list, int i, boolean z, int i2) {
        this.a = list;
        this.b = i;
        this.c = z;
        this.d = i2;
    }
}
