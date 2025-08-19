package com.ss.android.ugc.aweme.payment.api;

import X.C412230FzG;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;

/* loaded from: classes36.dex */
public interface EntertainmentPredictApi {
    public static final C412230FzG LIZ = C412230FzG.LIZ;

    @FormUrlEncoded
    @POST("/douyin/content_pay/mid_break_strategy/")
    Object tryPredict(@Field("series_id") String str, @Field("product_id") long j, @Field("series_idx") long j2, @Field("finish_video_duration") int i, @Field("video_duration") int i2, @Field("client_side_params") String str2, @Field("server_side_params") String str3, @Field("total_episode") int i3, @Field(Scene.SCENE_SERVICE) int i4, @Field("series_extra_params") String str4, @Field("playlet_scene") String str5, @Field("client_extra_params") String str6, @Query(Scene.SCENE_SERVICE) int i5, Continuation<? super EntertainmentPredictResponse> continuation);
}
