package com.ss.android.ugc.aweme.following.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes33.dex */
public final class FollowingListFiltersResp extends BaseResponse {

    @SerializedName("groups")
    public List<FollowingListFilter> a;

    public final List<FollowingListFilter> LJJLIIIJLJLI() {
        return this.a;
    }
}
