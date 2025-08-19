package com.ss.android.ugc.aweme.rank.api.search;

/* loaded from: classes6.dex */
public interface ISearchMixFeedRankDelegate {
    void beforeFeedFetch(int i);

    void onCompletedPlay(String str);

    void onDestroy();

    void onFetchNewData();

    void onPause();
}
