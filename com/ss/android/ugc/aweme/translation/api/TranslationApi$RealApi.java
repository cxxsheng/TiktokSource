package com.ss.android.ugc.aweme.translation.api;

import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.translation.model.MultiTranslationResult;
import com.ss.android.ugc.aweme.translation.model.TranslationResult;
import com.xiaomi.mipush.sdk.MiPushMessage;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface TranslationApi$RealApi {
    @FormUrlEncoded
    @POST("/aweme/v1/contents/translation/")
    ListenableFuture<MultiTranslationResult> getMultiTranslation(@Field("trg_lang") String str, @Field("translation_info") String str2, @Query(Scene.SCENE_SERVICE) int i);

    @GET("/aweme/v1/content/translation/")
    ListenableFuture<TranslationResult> getTranslation(@Query(MiPushMessage.KEY_CONTENT) String str, @Query("src_lang") String str2, @Query("trg_lang") String str3, @Query("group_id") String str4, @Query(Scene.SCENE_SERVICE) int i);
}
