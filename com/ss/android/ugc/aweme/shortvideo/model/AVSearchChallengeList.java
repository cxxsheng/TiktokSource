package com.ss.android.ugc.aweme.shortvideo.model;

import X.C0U4G;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.common.LogPbBean;
import java.util.List;

/* loaded from: classes22.dex */
public class AVSearchChallengeList {

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("keyword_disabled")
    public boolean isDisabled;

    @SerializedName("is_match")
    public boolean isMatch;

    @SerializedName("challenge_list")
    public List<C0U4G> items;
    public String keyword;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("words_query_record")
    public RecommendWordMob recommendWordMob;

    public long getCursor() {
        return this.cursor;
    }

    public List<C0U4G> getItems() {
        return this.items;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public boolean isDisabled() {
        return this.isDisabled;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    public boolean isMatch() {
        return this.isMatch;
    }

    public void setCursor(long j) {
        this.cursor = j;
    }

    public void setDisabled(boolean z) {
        this.isDisabled = z;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setItems(List<C0U4G> list) {
        this.items = list;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public void setMatch(boolean z) {
        this.isMatch = z;
    }
}
