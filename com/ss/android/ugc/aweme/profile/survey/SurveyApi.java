package com.ss.android.ugc.aweme.profile.survey;

import X.C11F5;
import bolts.Task;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class SurveyApi {
    public static final SurveyRetrofit LIZ = (SurveyRetrofit) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(SurveyRetrofit.class);

    public interface SurveyRetrofit {
        @GET("/aweme/v1/survey/get/")
        Task<C11F5> getSurveyData(@Header("x-tt-request-tag") String str);

        @GET("/aweme/v1/survey/record/")
        Task<Object> recordAnswer(@Query("action_type") int i, @Query("dialog_id") int i2, @Query("original_id") int i3);
    }
}
