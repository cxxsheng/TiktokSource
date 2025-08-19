package com.ss.android.ugc.aweme.ad.video.utils;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;

/* loaded from: classes54.dex */
public interface AdVideBrandApi {
    @FormUrlEncoded
    @POST("/api/ad/v1/long/video/")
    Object getAdVideoBrand(@Field("ad_type") int i, @Field("ad_type_under_video") int i2, @Field(Scene.SCENE_SERVICE) String str, @Field("album_id") String str2, @Field("episode_id") String str3, Continuation<? super AdVideoBrandResponse> continuation);
}
