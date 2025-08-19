package com.ss.android.ugc.aweme.ml.video.channel.card.playable.live;

import X.C941030aUE;
import X.C941040aUF;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface LiveAppointmentApi {
    public static final C941040aUF LIZ = C941040aUF.LIZ;

    @FormUrlEncoded
    @POST("/webcast/appointment/cancel/")
    Observable<C941030aUE<Object>> cancelOneAppointment(@Field("appointment_id") long j, @Field("appointment_type") int i, @Field("source") Long l, @Field("group_id") Long l2, @Field("enter_from_merge") String str, @Field("enter_method") String str2);

    @FormUrlEncoded
    @POST("/webcast/appointment/make/")
    Observable<C941030aUE<Object>> makeOneAppointment(@Field("appointment_id") long j, @Field("appointment_type") int i, @Field("source") Long l, @Field("group_id") Long l2, @Field("enter_from_merge") String str, @Field("enter_method") String str2);
}
