package com.ss.android.ugc.aweme.service;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;

/* loaded from: classes20.dex */
public interface ISearchRouteService {
    String appendClientEngineExtra(String str, Aweme aweme);

    String appendSeriesInfo(String str, SearchEnterParam searchEnterParam);

    String getSeriesInfo(String str);
}
