package com.ss.android.ugc.aweme.pad_impl.channel.common.data.api;

import X.C10BJ;
import bolts.Task;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes6.dex */
public interface PadCardChannelApi {
    @GET("/aweme/v1/pad/common/tab/")
    Object getPadCardChannelList(@Query("page_key") String str, @Query("request_type") int i, @Query("offset") int i2, @Query("count") int i3, @Query("section_id") String str2, @Query("extra_info") String str3, @Query("filter_map") String str4, Continuation<? super C10BJ> continuation);

    @GET("/aweme/v1/pad/common/tab/")
    Task<C10BJ> loadMoreFeedCards(@Query("page_key") String str, @Query("request_type") int i, @Query("offset") int i2, @Query("count") int i3, @Query("filter_map") String str2);

    @GET("/aweme/v1/pad/common/tab/")
    Task<C10BJ> refreshData(@Query("page_key") String str, @Query("request_type") int i, @Query("offset") int i2, @Query("count") int i3, @Query("section_id") String str2);
}
