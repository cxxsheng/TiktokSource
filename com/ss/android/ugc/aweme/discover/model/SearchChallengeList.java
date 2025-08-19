package com.ss.android.ugc.aweme.discover.model;

import X.InterfaceC1183860gnt;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes15.dex */
public class SearchChallengeList extends SearchApiResult implements InterfaceC1183860gnt {

    @SerializedName("challenge_list")
    public List<SearchChallenge> challengeList;

    @SerializedName(alternate = {"min_cursor"}, value = "cursor")
    public int cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("is_match")
    public boolean isMatch;

    public final List<SearchChallenge> getChallengeList() {
        return this.challengeList;
    }

    public final int getCursor() {
        return this.cursor;
    }

    @Override // X.InterfaceC1183860gnt
    public final boolean hasMore() {
        return this.hasMore;
    }

    @Override // X.InterfaceC1183860gnt
    public final int getListCount() {
        List<SearchChallenge> list = this.challengeList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void setChallengeList(List<SearchChallenge> list) {
        this.challengeList = list;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }
}
