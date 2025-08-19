package com.ss.android.ugc.aweme.modules.appointment;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes45.dex */
public interface AppointmentApi {
    @GET("/aweme/v1/user/appointment/make")
    Call<BaseResponse> addAppointment(@Query("appointment_id") String str, @Query("appointment_type") long j);

    @GET("/aweme/v1/user/appointment/cancel")
    Call<BaseResponse> clearAppointment(@Query("appointment_id") String str, @Query("appointment_type") long j);
}
