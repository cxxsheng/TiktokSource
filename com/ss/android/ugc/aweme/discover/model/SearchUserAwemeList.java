package com.ss.android.ugc.aweme.discover.model;

import X.InterfaceC1183860gnt;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes15.dex */
public final class SearchUserAwemeList extends SearchApiResult implements InterfaceC1183860gnt {

    @SerializedName("aweme_list")
    public List<SearchUserAweme> awemeList;

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    public final List<SearchUserAweme> getAwemeList() {
        return this.awemeList;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @Override // X.InterfaceC1183860gnt
    public final boolean hasMore() {
        return this.hasMore;
    }

    @Override // X.InterfaceC1183860gnt
    public final int getListCount() {
        List<SearchUserAweme> list = this.awemeList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }
}
