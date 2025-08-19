package com.bytedance.android.livesdk.performance.hprof.api;

import X.C941030aUE;
import com.bytedance.android.livesdk.performance.hprof.data.LiveUploadInfoRes;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface ILiveCrashApi {
    @GET("/webcast/app/pubkey/")
    Observable<C941030aUE<LiveUploadInfoRes>> getUploadInfo(@Query("event_type") int i);

    @FormUrlEncoded
    @POST("/webcast/app/event/")
    Observable<C941030aUE<Object>> uploadHprofInfo(@Field("event_type") long j, @Field("room_type") String str, @Field("live_room_mode") Long l, @Field("oom_time") Long l2, @Field("hprof_url") String str2, @Field("is_hot") Boolean bool, @Field("is_top") Boolean bool2, @Field("room_id") Long l3, @Field("anchor_id") Long l4, @Field("audience_num") Long l5, @Field("extra_info") String str3);
}
