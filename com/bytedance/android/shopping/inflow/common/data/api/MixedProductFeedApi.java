package com.bytedance.android.shopping.inflow.common.data.api;

import X.C0DQV;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes53.dex */
public interface MixedProductFeedApi {
    public static final C0DQV LIZ = C0DQV.LIZ;

    @GET("/aweme/v2/commerce/mix/inner/feed")
    Single<MixedProductFeedResponse> loadFeed(@Query("scene_id") String str, @Query("block_name") String str2, @Query("rec_related") String str3, @Query("rec_filters") String str4, @Query("rec_page_name") String str5, @Query("rec_page_num") Integer num, @Query("page_cursor") Integer num2, @Query("page_count") Integer num3, @Query("meta_param") String str6);

    @GET("/aweme/v2/commerce/common/pack")
    Single<MixedProductFeedFirstCardResponse> loadFirstCard(@Query("scene_id") String str, @Query("block_name") String str2, @Query("ids") String str3, @Query("meta_param") String str4, @Query("page_name") String str5);
}
