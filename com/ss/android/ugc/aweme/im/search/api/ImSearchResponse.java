package com.ss.android.ugc.aweme.im.search.api;

import X.C559660LqT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.reduce.ReduceRecommendInfo;
import java.util.List;

/* loaded from: classes6.dex */
public final class ImSearchResponse extends BaseResponse {

    @SerializedName("sorted_conv")
    public List<C559660LqT> a;

    @SerializedName("timespan")
    public Integer b;

    @SerializedName("not_show_user")
    public final ReduceRecommendInfo c;

    @SerializedName("not_show_user_v2")
    public final ReduceRecommendInfo d;

    @SerializedName("active_refresh")
    public final int e;

    public final int LJJLIIIJLJLI() {
        return this.e;
    }

    public final List<C559660LqT> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final Integer LJJLIIJ() {
        return this.b;
    }

    public final ReduceRecommendInfo getNotShowUser() {
        return this.c;
    }

    public final ReduceRecommendInfo getNotShowUserV2() {
        return this.d;
    }
}
