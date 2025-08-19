package com.ss.android.ugc.aweme.notification.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.message.model.ForwardUrgeListResponse;
import com.ss.android.ugc.aweme.message.model.ReverseUrgeListResponse;
import com.ss.android.ugc.aweme.message.model.ReverseUrgeListWithinWeekResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface UrgeApiV2 {
    @GET("/aweme/v1/urge/list/")
    Observable<BaseResponse> clearUrgeUnreadCount(@Query("cursor") long j, @Query("user_type") int i, @Query("count") int i2);

    @GET("/aweme/v1/urging/list/")
    ListenableFuture<ForwardUrgeListResponse> fetchMyUrgeList(@Query("cursor") long j, @Query("count") int i);

    @GET("/aweme/v1/reverse/urge/list/after/week/")
    ListenableFuture<ReverseUrgeListResponse> fetchUrgeListAfterWeek();

    @GET("/aweme/v1/reverse/urge/list/within/week/")
    ListenableFuture<ReverseUrgeListWithinWeekResponse> fetchUrgeListWithinWeek(@Query("cursor") long j, @Query("count") int i);
}
