package com.ss.android.ugc.aweme.commercialize.model;

import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchAdStackInfo implements Serializable {
    public int loadMoreTypeForRerank;
    public SearchAdLoadMoreInfo searchAdLoadMoreInfo = new SearchAdLoadMoreInfo();

    public final int getLoadMoreTypeForRerank() {
        return this.loadMoreTypeForRerank;
    }

    public final SearchAdLoadMoreInfo getSearchAdLoadMoreInfo() {
        return this.searchAdLoadMoreInfo;
    }

    public final void setLoadMoreTypeForRerank(int i) {
        this.loadMoreTypeForRerank = i;
    }

    public final void setSearchAdLoadMoreInfo(SearchAdLoadMoreInfo searchAdLoadMoreInfo) {
        this.searchAdLoadMoreInfo = searchAdLoadMoreInfo;
    }
}
