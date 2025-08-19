package com.bytedance.android.livesdk.user;

import X.C0ABJ;
import X.C1430760nE7;
import X.C941030aUE;
import X.C945150aas;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes25.dex */
public interface UserApi {
    @PbRequest("room")
    @GET("/webcast/show/schema_info/preload/")
    Single<C941030aUE<C0ABJ>> preQueryVSRoomData(@Query("user_id") String str, @Query("enter_source") String str2);

    @GET("/webcast/user/me/")
    Single<C1430760nE7<User, UserExtra>> queryMe();

    @GET("/webcast/user/")
    Single<C1430760nE7<User, UserExtra>> queryUser(@QueryMap HashMap<String, String> map);

    @GET("/webcast/user/")
    Single<C1430760nE7<IBaseUser, UserExtra>> queryUserFlex(@Query("target_uid") String str, @Query("user_open_id") String str2, @Query("packed_level") long j, @Query("sec_target_uid") String str3);

    @GET("/webcast/user/")
    Single<C1430760nE7<IBaseUser, UserExtra>> queryUserFlex(@Query("target_uid") String str, @Query("user_open_id") String str2, @Query("packed_level") long j, @Query("sec_target_uid") String str3, @Query("with_host_info") int i);

    @GET("/webcast/user/")
    Single<C1430760nE7<User, UserExtra>> queryUserFlex(@Query("target_uid") String str, @Query("user_open_id") String str2, @Query("packed_level") long j, @Query("sec_target_uid") String str3, @Header("x-tt-request-tag") String str4);

    @GET("/webcast/user/")
    Single<C1430760nE7<IBaseUser, UserExtra>> queryUserFlex(@QueryMap HashMap<String, String> map);

    @GET("/webcast/user/")
    Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithHeaders(@QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);

    @PbRequest("room")
    @GET("/webcast/show/schema_info/")
    Single<C941030aUE<C0ABJ>> queryVSRoomData(@Query("user_id") String str, @Query("enter_source") String str2);

    @POST("/webcast/room/upload/image/")
    Single<C941030aUE<C945150aas>> uploadAvatar(@Body TypedOutput typedOutput);
}
