package com.ss.android.ugc.aweme.live.pre;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes51.dex */
public interface LivePreEnterLeaveApi {
    @FormUrlEncoded
    @POST("/webcast/im/heartbeat/")
    Observable<Response<Object>> heartbeat(@Field("room_id") long j, @Field("live_id") int i, @Field("identity") String str, @Field("cursor") int i2);

    @FormUrlEncoded
    @POST("/webcast/room/pre_enter/")
    Observable<Response<Object>> preEnterRoom(@Field("room_id") long j, @Field("hold_living_room") long j2, @Field("is_login") long j3, @Field("enter_from_uid_by_shared") long j4, @FieldMap HashMap<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/room/pre_leave/")
    Observable<Response<Object>> preLeaveRoom(@Field("room_id") long j);
}
