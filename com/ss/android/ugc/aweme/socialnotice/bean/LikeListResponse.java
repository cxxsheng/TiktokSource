package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes45.dex */
public final class LikeListResponse extends BaseResponse {

    @SerializedName("has_more")
    public int a;

    @SerializedName("total")
    public int b;

    @SerializedName("max_cursor")
    public long c;

    @SerializedName("min_cursor")
    public long d;

    @SerializedName("digg_infos")
    public List<Object> e;
}
