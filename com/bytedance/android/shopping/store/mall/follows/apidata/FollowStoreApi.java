package com.bytedance.android.shopping.store.mall.follows.apidata;

import X.C0NKG;
import com.bytedance.android.shopping.store.mall.follows.FollowStoreResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes7.dex */
public interface FollowStoreApi {
    public static final C0NKG LIZ = C0NKG.LIZ;

    @GET("/ecom/repurchase/v1/follow/tab/feed/")
    Observable<FollowStoreResponse> getFollowTabFeed(@Query("cursor") Long l, @QueryMap HashMap<String, Object> map);
}
