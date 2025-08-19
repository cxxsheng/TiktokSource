package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.api;

import X.C01OJ;
import X.C01OK;
import X.C415240G9v;
import kotlin.coroutines.Continuation;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface PadVideoAppointmentApi {
    @FormUrlEncoded
    @POST("/webcast/appointment/cancel/")
    Object cancelAppointment(@Field("appointment_id") Long l, @Field("group_id") Long l2, Continuation<? super C415240G9v> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/user/appointment/cancel")
    Object cancelAppointmentLongVideo(@Field("appointment_id") String str, @Field("appointment_type") Integer num, Continuation<? super C415240G9v> continuation);

    @FormUrlEncoded
    @POST("/webcast/appointment/make/")
    Object makeAppointment(@Field("appointment_id") Long l, @Field("group_id") Long l2, Continuation<? super C415240G9v> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/pad/appointment/batch/make/")
    Object makeAppointmentAll(@Field("appointment_list") String str, Continuation<? super C01OJ> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/user/appointment/make/")
    Object makeAppointmentLongVideo(@Field("appointment_id") String str, @Field("appointment_type") Integer num, Continuation<? super C415240G9v> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/user/appointment/multi/make/")
    Object makeLongVideoAppointmentAll(@Field("appointment_id_list") String str, Continuation<? super C01OK> continuation);
}
