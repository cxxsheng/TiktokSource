package com.ss.android.ugc.aweme.profile.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.profile.model.CollegeModel;
import com.ss.android.ugc.aweme.services.RetrofitService;

/* loaded from: classes26.dex */
public final class CollegeApiManager {
    public static final CollegeApi LIZ = (CollegeApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(CollegeApi.class);

    public interface CollegeApi {
        @GET("/aweme/v2/school/colleges/")
        ListenableFuture<CollegeModel> searchCollege(@Query("school_name") String str);
    }
}
