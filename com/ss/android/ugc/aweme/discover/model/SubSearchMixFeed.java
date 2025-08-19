package com.ss.android.ugc.aweme.discover.model;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;

/* loaded from: classes15.dex */
public final class SubSearchMixFeed extends SearchMixFeed {
    public SearchMixFeed hostSearchMixFeed;

    public final SearchMixFeed getHostSearchMixFeed() {
        return this.hostSearchMixFeed;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed
    public boolean isFullScreenWidth() {
        SearchCardUiInfo searchCardUiInfo;
        SearchMixFeed searchMixFeed = this.hostSearchMixFeed;
        if (searchMixFeed == null || (searchCardUiInfo = searchMixFeed.uiInfo) == null) {
            searchCardUiInfo = this.uiInfo;
        }
        if (searchCardUiInfo == null || searchCardUiInfo.getFullScreenWidth() != 1) {
            return false;
        }
        return true;
    }

    public final void setHostSearchMixFeed(SearchMixFeed searchMixFeed) {
        this.hostSearchMixFeed = searchMixFeed;
    }
}
