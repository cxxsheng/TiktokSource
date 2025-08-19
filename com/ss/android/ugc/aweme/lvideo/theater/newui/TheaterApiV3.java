package com.ss.android.ugc.aweme.lvideo.theater.newui;

import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntRecommendFeedResp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterResp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public final class TheaterApiV3 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS300S0000000_4.get$arr$(731));

    public interface Api {
        @GET("/aweme/v1/user/appointment/make")
        Object addAppointment(@Query("appointment_id") String str, @Query("appointment_type") long j, Continuation<? super BaseResponse> continuation);

        @GET("/aweme/v1/user/appointment/cancel")
        Object clearAppointment(@Query("appointment_id") String str, @Query("appointment_type") long j, Continuation<? super BaseResponse> continuation);

        @POST("/aweme/v1/lvideo/collect/")
        Object collectLVideo(@Query("album_id") String str, @Query("action") int i, Continuation<? super BaseResponse> continuation);

        @GET("/aweme/v1/series/collect/")
        Object collectSeries(@Query("series_id") String str, @Query("action") int i, Continuation<? super BaseResponse> continuation);

        @GET("/aweme/v1/long/video/ent/theater")
        Object getEntTheaterData(@Query("id") String str, @Query("spring_task") int i, @Query("enter_from") String str2, Continuation<? super EntTheaterResp> continuation);

        @GET("/aweme/v1/long/video/ent/theater")
        Object getEntTheaterDynamicData(@Query("id") String str, @Query("spring_task") int i, @Query("enter_from") String str2, Continuation<? super JsonObject> continuation);

        @GET("/aweme/v1/long/video/ent/theater/feed")
        Object getEntTheaterDynamicRecommendFeed(@Query("offset") int i, @Query("applet_offset") int i2, @Query("count") int i3, @Query("spring_task") int i4, Continuation<? super JsonObject> continuation);

        @GET("/aweme/v1/long/video/ent/theater/feed")
        Object getEntTheaterRecommendFeed(@Query("offset") int i, @Query("applet_offset") int i2, @Query("count") int i3, @Query("spring_task") int i4, Continuation<? super EntRecommendFeedResp> continuation);
    }

    public static Api LIZ() {
        Api api = (Api) LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(api, "<get-api>(...)");
        return api;
    }
}
