package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes15.dex */
public final class FollowerSearchResponse extends BaseResponse {

    @SerializedName("user_list")
    public List<SearchUser> a;

    @SerializedName("cursor")
    public int b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("log_pb")
    public LogPbBean d;

    @SerializedName("search_nil_info")
    public SearchNilInfo e;

    @SerializedName("search_nil_text")
    public SearchNilText f;

    public final int getCursor() {
        return this.b;
    }

    public final List<SearchUser> getData() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.c;
    }
}
