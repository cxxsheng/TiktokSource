package com.ss.android.ugc.aweme.appointment.api;

import X.C288390BBy;
import X.C940490aTM;
import X.C941030aUE;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface LiveAppointmentApi {
    public static final C940490aTM LIZ = C940490aTM.LIZ;

    @FormUrlEncoded
    @POST("/webcast/appointment/cancel/")
    Observable<C941030aUE<Object>> cancelOneAppointment(@Field("appointment_id") long j, @Field("appointment_type") int i, @Field("source") Long l, @Field("group_id") Long l2, @Field("enter_from_merge") String str, @Field("enter_method") String str2);

    @GET("/webcast/appointment/feed/")
    Observable<C288390BBy<FeedItem, FeedExtra>> getAppointment(@Query("time_zone_offset") long j, @Query("offset") long j2, @Query("offset_type") int i, @Query("req_from") String str);

    @FormUrlEncoded
    @POST("/webcast/appointment/make/")
    Observable<C941030aUE<Object>> makeOneAppointment(@Field("appointment_id") long j, @Field("appointment_type") int i, @Field("source") Long l, @Field("group_id") Long l2, @Field("enter_from_merge") String str, @Field("enter_method") String str2);
}
