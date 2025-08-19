package com.ss.android.ugc.aweme.discover.presenter;

import bolts.Task;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes20.dex */
public interface SearchLiveStatusApi {
    @GET("/aweme/v1/search/historyword/delete/")
    Task<String> deleteHistoryWord(@Query("query") String str);

    @GET("/aweme/v1/search/historyliving/word/")
    Task<String> getLiveStatusWithRawString(@Query("history_query") String str, @Query("history_query_type") String str2);
}
