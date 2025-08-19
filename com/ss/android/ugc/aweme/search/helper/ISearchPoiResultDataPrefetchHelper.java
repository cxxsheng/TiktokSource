package com.ss.android.ugc.aweme.search.helper;

import com.ss.android.ugc.aweme.search.model.SearchResultParam;

/* loaded from: classes20.dex */
public interface ISearchPoiResultDataPrefetchHelper {
    void notifyPredictMiss(String str, String str2);

    void predictPrefetchNative(SearchResultParam searchResultParam);
}
