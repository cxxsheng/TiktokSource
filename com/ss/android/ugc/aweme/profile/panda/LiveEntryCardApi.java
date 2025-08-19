package com.ss.android.ugc.aweme.profile.panda;

import X.C11AE;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface LiveEntryCardApi {
    public static final C11AE LIZ = C11AE.LIZ;

    @POST("/webcast/user/announcement/subscribe/")
    Observable<Response<AnnouncementSubscribeResponse>> reserveType1(@Query("sec_anchor_user_id") String str, @Query("subscribed") boolean z, @Query("from") int i);

    @POST("/webcast/appointment/make/")
    Observable<Response<MakeAppointmentData>> reserveType2(@Query("appointment_id") long j, @Query("source") long j2);

    @POST("/webcast/appointment/cancel/")
    Observable<Response<MakeAppointmentData>> reserveType2Cancel(@Query("appointment_id") long j, @Query("source") long j2);

    @GET("/live/appointment/")
    Observable<Response<LiveAppointmentResponse>> reserveType3(@Query("author_id") long j, @Query("appointment_id") long j2, @Query("appointment_type") long j3);
}
