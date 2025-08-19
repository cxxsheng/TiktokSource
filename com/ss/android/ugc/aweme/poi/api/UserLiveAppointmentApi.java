package com.ss.android.ugc.aweme.poi.api;

import bolts.Task;
import com.google.gson.JsonObject;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class UserLiveAppointmentApi {
    public static final API LIZ = (API) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(API.class);

    public interface API {
        @GET("/aweme/v1/profile/appoint/live/query/")
        Task<JsonObject> getUserLiveAppointmentInfo(@Query("activity_id") long j, @Query("to_user_id") long j2, @Query("material_id") String str, @Query("extra_info") String str2);
    }
}
