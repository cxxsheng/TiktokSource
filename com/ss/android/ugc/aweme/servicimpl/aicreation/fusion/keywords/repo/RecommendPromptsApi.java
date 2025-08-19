package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.repo;

import X.C01OG;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public interface RecommendPromptsApi {
    @GET("/aweme/v1/ai/recommend/words/")
    Object requestRecommendPrompts(@Query(Scene.SCENE_SERVICE) String str, @Query("model_id") String str2, @Query("original_image") String str3, @Query("reference_image") String str4, @Query("exist_short_word_list") String str5, Continuation<? super C01OG> continuation);
}
