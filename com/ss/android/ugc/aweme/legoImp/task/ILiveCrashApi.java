package com.ss.android.ugc.aweme.legoImp.task;

import X.C930630aDS;
import com.bytedance.retrofit2.http.Field;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes16.dex */
public interface ILiveCrashApi {
    public static final C930630aDS LIZ = C930630aDS.LIZ;

    @GET("/webcast/app/pubkey/")
    Observable<Response<LiveUploadInfoRes>> getUploadInfo(@Query("event_type") int i);

    @FormUrlEncoded
    @POST("/webcast/app/event/")
    Observable<Response<Object>> uploadHprofInfo(@Field("event_type") long j, @Field("room_type") String str, @Field("live_room_mode") Long l, @Field("oom_time") Long l2, @Field("hprof_url") String str2, @Field("is_hot") Boolean bool, @Field("is_top") Boolean bool2, @Field("room_id") Long l3, @Field("anchor_id") Long l4, @Field("audience_num") Long l5, @Field("extra_info") String str3);
}
