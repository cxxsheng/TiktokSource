package com.ss.android.ugc.aweme.challenge.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes22.dex */
public class SearchChallengeList extends BaseResponse {

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("keyword_disabled")
    public boolean isDisabled;

    @SerializedName("is_match")
    public boolean isMatch;

    @SerializedName("challenge_list")
    public List<SearchChallenge> items;
    public String keyword;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    public final long getCursor() {
        return this.cursor;
    }

    public final List<SearchChallenge> getItems() {
        return this.items;
    }

    public final boolean isHasMore() {
        return this.hasMore;
    }
}
