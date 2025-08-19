package com.bytedance.android.shopping.inflow.common.data.api;

import X.C0DQT;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes53.dex */
public interface InFeedCardListStyleApi {
    public static final C0DQT LIZ = C0DQT.LIZ;

    @GET("/aweme/v2/commerce/inner/activity_feed")
    Single<InFeedCardListFeedResponse> loadInflowFeed(@Query("scene_id") String str, @Query("block_name") String str2, @Query("rec_related") String str3, @Query("rec_filters") String str4, @Query("meta_param") String str5, @Query("topic_rec_id") String str6, @Query("topic_schema_type") String str7, @Query("topic_rec_text") String str8, @Query("rec_page_num") Integer num, @Query("page_count") Integer num2, @Query("page_cursor") Integer num3, @Query("rec_page_name") String str9, @Query("ecom_scene_id") String str10);
}
