package com.ss.android.ugc.aweme.follow.unwatch;

import bolts.Task;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;

/* loaded from: classes54.dex */
public interface UnwatchItemsApi {
    @GET("/aweme/v1/skylight/unread/items/")
    Task<UnwatchItemsResponse> getUnwatchedItems(@Query("to_uid") String str, @Query("sec_to_uid") String str2);
}
