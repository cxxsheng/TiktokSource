package com.ss.android.ugc.aweme.commerce.sdk.collection;

import X.C20800016Kt;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public interface CollectionGoodApi {
    public static final C20800016Kt LIZ = C20800016Kt.LIZ;

    @GET("/aweme/v2/shop/user/willing/list/")
    Observable<CollectionGoodResponse> queryCollectionGoodList(@Query("cursor") int i, @Query("count") int i2, @Query("score") int i3, @Query("guest_user_id") String str);
}
