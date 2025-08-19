package com.bytedance.android.livesdk.user;

import X.C1485240odz;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes25.dex */
public interface FollowApi {
    @FormUrlEncoded
    @POST("/webcast/user/relation/update/")
    Observable<C941030aUE<C1485240odz>> follow(@Field("follow_type") int i, @Field("to_user_id") String str, @Field("user_open_id") String str2, @Field("current_room_id") long j, @Field("sec_user_id") String str3, @Field("sec_to_user_id") String str4, @Field("from_user_type") int i2, @Field("to_user_type") int i3, @FieldMap HashMap<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/openapi/user/relation/update/")
    Observable<C941030aUE<C1485240odz>> relationUpdate(@Field("user_open_id") String str, @Field("user_union_id") String str2, @Field("current_room_id") long j, @Field("follow_type") int i, @Field("sync_to_host") int i2);

    @FormUrlEncoded
    @POST("/webcast/user/relation/update/")
    Observable<C941030aUE<C1485240odz>> unfollow(@Field("follow_type") int i, @Field("sec_user_id") String str, @Field("to_user_id") String str2, @Field("user_open_id") String str3, @Field("sec_to_user_id") String str4, @Field("current_room_id") long j, @FieldMap HashMap<String, String> map);
}
