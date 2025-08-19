package com.ss.android.ugc.aweme.social.shootwaychecker;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Headers;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes5.dex */
public interface ShootWayCheckerApi {
    @Headers({"authorization: eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9"})
    @GET("/api/open/shootWay/list")
    Observable<ShootWayList> getShootWayList();

    @Headers({"authorization: eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9"})
    @FormUrlEncoded
    @POST("/api/open/shootWay/register")
    Observable<BaseShootWayResponse> searchCoCreateUser(@Field("owner") String str, @Field("shoot_way") String str2, @Field("schema") String str3, @Field(MiPushMessage.KEY_TITLE) String str4);
}
