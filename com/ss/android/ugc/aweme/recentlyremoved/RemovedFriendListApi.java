package com.ss.android.ugc.aweme.recentlyremoved;

import X.C0G5K;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface RemovedFriendListApi {
    public static final C0G5K LIZ = C0G5K.LIZ;

    @GET("/aweme/v2/user/recommend/dislike/clear/")
    Observable<BaseResponse> clearRemovedFriendList();

    @GET("/aweme/v2/user/recommend/dislike/list/")
    ListenableFuture<RemovedFriendList> getRemovedFriendList(@Query("count") int i, @Query("cursor") Long l, @Query("address_book_access") Integer num, @Query("gps_access") Integer num2);
}
