package com.ss.android.ugc.aweme.openplatform.network;

import X.C0LIN;
import X.C0LK6;
import X.C0LK7;
import X.C544790LIc;
import X.C544840LIh;
import X.C544850LIi;
import X.C545180LJp;
import com.ss.android.ugc.aweme.openplatform.entity.DYContactCheckEnterGroupResponse;
import com.ss.android.ugc.aweme.openplatform.entity.DYContactCheckGroupIdResponse;
import com.ss.android.ugc.aweme.openplatform.entity.DYContactOpenRoomResponse;
import com.ss.android.ugc.aweme.openplatform.entity.GameRoomInfoBody;
import com.ss.android.ugc.aweme.openplatform.entity.IMCardDataResponse;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public interface ContactsApi {
    public static final C0LIN LIZ = C0LIN.LIZ;

    @FormUrlEncoded
    @POST("aweme/v1/open/group_id/check")
    Single<DYContactCheckGroupIdResponse> checkGroupId(@Field("group_id") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/open/im_share_url/check/")
    Single<C544850LIi> checkUrlExist(@Field("url") String str, @Field("client_key") String str2, @Field(MiPushMessage.KEY_EXTRA) String str3);

    @GET("/aweme/v1/open/im/group/fans/enter_check")
    Single<DYContactCheckEnterGroupResponse> enterGroupCheck(@Query("open_id") String str, @Query("group_id") String str2, @Query("client_key") String str3);

    @Headers({"Content-Type: application/json; charset=utf-8"})
    @POST("/aweme/v1/open/mlbb_sup/get_role_id_and_server_id")
    Single<DYContactOpenRoomResponse> fetchOpenRoomInfoFromSecUid(@Body GameRoomInfoBody gameRoomInfoBody);

    @POST("/aweme/v1/open/im/applet_card/share/")
    Object getImAppletCard(@Body C544840LIh c544840LIh, Continuation<? super C544790LIc> continuation);

    @POST("/aweme/v1/open/im/build_card/")
    Object getImCardDynamicData(@Body RequestBody requestBody, Continuation<? super IMCardDataResponse> continuation);

    @POST("/aweme/v1/open/passport/mget_uid_by_openid")
    Object getUidByOpenid(@Body RequestBody requestBody, Continuation<? super C545180LJp> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/open/im/user/account/auth/check")
    Object imAuthCheck(@Field("client_key") String str, @Field("account_id") String str2, @Field("scope") String str3, @Field("enter_from") String str4, @Field("attribution") String str5, Continuation<? super C0LK7> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/open/im/user/account/auth/settle")
    Single<C0LK6> imAuthSettle(@Field("client_key") String str, @Field("account_id") String str2, @Field("auth_status") String str3, @Field("enter_from") String str4, @Field("attribution") String str5, @Field("data_im_extra") String str6, @Field(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str7, @Field("query") String str8);
}
