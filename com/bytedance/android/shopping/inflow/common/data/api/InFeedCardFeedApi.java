package com.bytedance.android.shopping.inflow.common.data.api;

import X.C0DQS;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes53.dex */
public interface InFeedCardFeedApi {
    public static final C0DQS LIZ = C0DQS.LIZ;

    @GET("/aweme/v2/commerce/inner/feed")
    Single<InFeedCardFeedResponse> loadInflowFeed(@Query("rec_entrances") String str, @Query("scene_id") String str2, @Query("block_name") String str3, @Query("rec_related") String str4, @Query("rec_filters") String str5, @Query("meta_param") String str6, @Query("topic_rec_id") String str7, @Query("topic_schema_type") String str8, @Query("topic_rec_text") String str9, @Query("rec_page_num") Integer num, @Query("page_count") Integer num2, @Query("page_cursor") Integer num3, @Query("rec_page_name") String str10);
}
