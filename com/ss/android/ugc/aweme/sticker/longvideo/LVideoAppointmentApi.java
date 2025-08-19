package com.ss.android.ugc.aweme.sticker.longvideo;

import X.C411100FxR;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface LVideoAppointmentApi {
    public static final C411100FxR LIZ = C411100FxR.LIZ;

    @GET("/aweme/v1/user/appointment/make")
    Observable<LVideoAppointmentResponse> addAppointment(@Query("appointment_id") String str, @Query("appointment_type") long j);

    @GET("/aweme/v1/user/appointment/cancel")
    Observable<LVideoAppointmentResponse> clearAppointment(@Query("appointment_id") String str, @Query("appointment_type") long j);
}
