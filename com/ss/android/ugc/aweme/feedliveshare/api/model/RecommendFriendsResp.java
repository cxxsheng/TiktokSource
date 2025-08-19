package com.ss.android.ugc.aweme.feedliveshare.api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes.dex */
public final class RecommendFriendsResp extends BaseResponse {

    @SerializedName("user_list")
    public List<Object> a;

    @SerializedName("cursor")
    public Integer b;

    @SerializedName("has_more")
    public Boolean c;
}
