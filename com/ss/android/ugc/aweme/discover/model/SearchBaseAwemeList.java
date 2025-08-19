package com.ss.android.ugc.aweme.discover.model;

import X.InterfaceC1183860gnt;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes15.dex */
public final class SearchBaseAwemeList extends SearchApiResult implements InterfaceC1183860gnt {

    @SerializedName("aweme_list")
    public List<Aweme> awemeList;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName(alternate = {"cursor"}, value = "offset")
    public int offset;

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final int getOffset() {
        return this.offset;
    }

    @Override // X.InterfaceC1183860gnt
    public final boolean hasMore() {
        return this.hasMore;
    }

    @Override // X.InterfaceC1183860gnt
    public final int getListCount() {
        List<Aweme> list = this.awemeList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = false;
    }
}
