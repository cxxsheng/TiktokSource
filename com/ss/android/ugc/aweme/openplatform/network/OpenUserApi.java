package com.ss.android.ugc.aweme.openplatform.network;

import X.C1EJK;
import X.C1EJL;
import X.C1EJP;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import io.reactivex.Single;
import okhttp3.RequestBody;

/* loaded from: classes46.dex */
public interface OpenUserApi {
    public static final C1EJP LIZ = C1EJP.LIZ;

    @GET("/open/ability/user/user_profile_card/video_list/v2/")
    ListenableFuture<C1EJL> getOpenUserVideoList(@Query("client_key") String str, @Query("card_type") String str2, @Query("max_cursor") long j, @Query("min_cursor") Long l, @Query("count") int i, @Query("custom_max_video_count") Integer num, @Query(Scene.SCENE_SERVICE) String str3);

    @POST("/open/ability/user/user_profile_card/custom_video_selection/v2/")
    Single<C1EJK> setCardCustomVideo(@Body RequestBody requestBody);
}
