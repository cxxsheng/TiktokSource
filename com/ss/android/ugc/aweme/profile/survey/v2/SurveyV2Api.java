package com.ss.android.ugc.aweme.profile.survey.v2;

import X.C412650Fzw;
import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface SurveyV2Api {
    public static final C412650Fzw LIZ = C412650Fzw.LIZ;

    @GET("/aweme/v1/get/questionnaire/")
    Object getSurveyV2Internal(@Query(Scene.SCENE_SERVICE) int i, @Header("x-tt-request-tag") String str, Continuation<? super SurveyV2Struct> continuation);
}
