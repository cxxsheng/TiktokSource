package com.ss.android.ugc.aweme.search.tag.listener;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;

/* loaded from: classes20.dex */
public interface TagViewListener {
    void onSearchTagClick(SearchVTagInfo searchVTagInfo, Aweme aweme);

    void onSearchTagShow(SearchVTagInfo searchVTagInfo, Aweme aweme);
}
