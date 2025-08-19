package com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.data.api;

import X.C407520Frf;
import bolts.Task;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface RecentlyHistoryAwemeApi {
    @GET("/aweme/v1/view/history/list/")
    Task<C407520Frf> getPadHistoryAwemeList(@Query("count") int i, @Query("max_cursor") long j);
}
