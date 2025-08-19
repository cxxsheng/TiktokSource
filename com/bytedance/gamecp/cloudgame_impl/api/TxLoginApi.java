package com.bytedance.gamecp.cloudgame_impl.api;

import X.C197501128y;
import X.C19759412Cn;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes35.dex */
public interface TxLoginApi {
    @FormUrlEncoded
    @POST("aweme/cloudgaming/tx_cg_login/")
    Observable<C19759412Cn<Object>> autoLogin(@Field("cg_id") String str, @Field("launch_log_id") String str2, @Field("login_type") int i, @Field("promote_game_id") String str3);

    @FormUrlEncoded
    @POST("aweme/cloudgaming/get_tx_cg_login_info/")
    Observable<C19759412Cn<LoginInfoResponse>> fetchTxLoginInfo(@Field("cg_id") String str, @Field("ignore_login_status") boolean z, @Field("promote_game_id") String str2);

    @POST
    Observable<C19759412Cn<Object>> flushDeviceInfo(@Url String str, @Body C197501128y c197501128y);

    @FormUrlEncoded
    @POST("/webcast/game/doulink/bind_role_auth/")
    Observable<C19759412Cn<Object>> saveAuth(@Field("cg_id") String str, @Field("user_id") String str2, @Field("auth_type") int i);
}
