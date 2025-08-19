package com.ss.android.ugc.aweme.following.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;

/* loaded from: classes2.dex */
public interface FollowerApi {
    @GET("/aweme/v1/user/follower/list/")
    ListenableFuture<FollowerItemList> fetchFollowingList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("max_time") long j, @Query("count") int i, @Query("offset") int i2, @Query("source_type") int i3, @Query("address_book_access") int i4, @Query("gps_access") int i5);
}
