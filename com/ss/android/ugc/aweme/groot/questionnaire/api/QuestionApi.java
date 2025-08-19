package com.ss.android.ugc.aweme.groot.questionnaire.api;

import com.bytedance.retrofit2.http.Header;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes54.dex */
public interface QuestionApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<QuestionApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(159));
    }

    @GET("/aweme/v1/get/questionnaire/")
    Object getCacheQuestionnaire(@Query(Scene.SCENE_SERVICE) Integer num, @Query("sub_scene") Integer num2, @Header("x-tt-request-tag") String str, Continuation<? super QuestionCache> continuation);
}
