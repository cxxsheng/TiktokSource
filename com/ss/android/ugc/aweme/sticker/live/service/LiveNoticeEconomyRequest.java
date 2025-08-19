package com.ss.android.ugc.aweme.sticker.live.service;

import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes24.dex */
public final class LiveNoticeEconomyRequest {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(553));

    public interface Api {
        @GET("/live/pick/preview/anchor_forecast_auth")
        Observable<AnchorForecastAuth> getAnchorForecastAuth();

        @GET("/live/pick/preview/appointment/create/check")
        Observable<AppointmentCreateCheck> getAppointmentCreateCheck(@Query("appointment_time") long j);

        @GET("/live/pick/preview/appointment/list")
        Observable<AppointmentList> getAppointmentList();
    }
}
