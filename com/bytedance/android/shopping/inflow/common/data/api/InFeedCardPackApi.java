package com.bytedance.android.shopping.inflow.common.data.api;

import X.C0DQU;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes53.dex */
public interface InFeedCardPackApi {
    public static final C0DQU LIZ = C0DQU.LIZ;

    @GET("/aweme/v2/commerce/common/pack")
    Single<InFeedCardPackResponse> loadAnchorPack(@Query("scene_id") String str, @Query("block_name") String str2, @Query("ids") String str3, @Query("meta_param") String str4, @Query("page_name") String str5);
}
