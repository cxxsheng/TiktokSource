package com.bytedance.android.shopping.inflow.promo.data.api;

import X.C343200DQt;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes53.dex */
public interface PromoFeedActivityConfApi {
    public static final C343200DQt LIZ = C343200DQt.LIZ;

    @GET("/aweme/v2/commerce/inner/feed_activity")
    Single<PromoFeedActivityConfResponse> getActivityPageConf(@Query("scene_id") String str, @Query("block_name") String str2, @Query("topic_tag") String str3, @Query("schema_type") String str4);
}
