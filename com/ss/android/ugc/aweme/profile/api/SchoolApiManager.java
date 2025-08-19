package com.ss.android.ugc.aweme.profile.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.profile.model.SchoolStruct;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public final class SchoolApiManager {
    public static final SchoolApi LIZ = (SchoolApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(SchoolApi.class);

    public interface SchoolApi {
        @GET("/aweme/v2/school/list/")
        ListenableFuture<SchoolStruct> schoolList(@Query("cursor") int i, @Query("count") int i2);

        @GET("/aweme/v2/school/nearest/")
        ListenableFuture<SchoolStruct> schoolNearby(@Query("location_permission") boolean z);

        @GET("/aweme/v2/school/search/")
        ListenableFuture<SchoolStruct> searchSchool(@Query("keyword") String str, @Query("cursor") int i, @Query("count") int i2);
    }
}
