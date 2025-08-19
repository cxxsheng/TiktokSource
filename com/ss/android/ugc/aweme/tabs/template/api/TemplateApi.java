package com.ss.android.ugc.aweme.tabs.template.api;

import bolts.Task;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class TemplateApi {
    public static final API LIZ = (API) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(API.class);

    public interface API {
        @POST("/aweme/v1/ulike/profile/template/change/type/")
        Task<BaseResponse> changeTemplateType(@Query("template_id") String str, @Query("aim_template_type") int i);
    }
}
