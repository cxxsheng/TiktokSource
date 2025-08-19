package com.ss.android.ugc.aweme.commerce.sdk.feed.followstore;

import X.C1030720cot;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public interface FollowStoreVideosApi {
    public static final C1030720cot LIZ = C1030720cot.LIZ;

    @GET("/ecom/repurchase/v1/follow/tab/video/feed/")
    Observable<FollowStoreVideosResponse> queryVideos(@Query("cursor") int i, @Query("entrance_itemid") String str, @Query("entrance_page") String str2, @Query("entrance_page_num") int i2);
}
