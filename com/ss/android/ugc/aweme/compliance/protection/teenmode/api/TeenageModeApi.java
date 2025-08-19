package com.ss.android.ugc.aweme.compliance.protection.teenmode.api;

import X.C1314950kDK;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeSettingResp;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.datamodel.TeenNewUserIntroAgeResp;
import io.reactivex.Observable;
import kotlin.Deprecated;
import kotlin.coroutines.Continuation;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface TeenageModeApi {
    public static final C1314950kDK LIZ = C1314950kDK.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/minor/user/check/password/")
    Observable<BaseResponse> checkTeenagePassword(@Field("password") String str, @Field("enter_from") Integer num);

    @GET("/aweme/v1/minor/external/guide/page/")
    Observable<TeenNewUserIntroAgeResp> getTeenGuidePageInfo();

    @GET("/aweme/v1/minor/settings/")
    Observable<TeenModeSettingResp> getTeenModeSettings(@Header("x-tt-request-tag") String str);

    @GET("/privacy/setting/query")
    Observable<PrivacyResp> getTeenPrivacyStatus(@Query("setting_type") int i);

    @Deprecated(message = "Use setTeenModeStatus and setTimeLockStatus instead")
    @FormUrlEncoded
    @POST("/aweme/v1/minor/user/set/settings/")
    Observable<MinorSettingResp> setMinorSettings(@Field("settings") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/minor/user/mode/")
    Observable<MinorSettingRespV2> setTeenModeStatus(@Field("minor_mode") int i, @Field("password") String str, @Field("enter_from") Integer num);

    @FormUrlEncoded
    @POST("/aweme/v1/minor/user/screen/management/")
    Observable<MinorSettingRespV2> setTimeLockStatus(@Field("screen_time") int i, @Field("password") String str);

    @GET("/aweme/v1/minor/terminal/settings/")
    Object syncTerminalTeenMode(@Query("terminal_teen_mode") boolean z, Continuation<? super TerminalTeenModeResp> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/minor/screentime/settings/update/")
    Observable<TeenTimeLockUpdateResp> updateTeenTimeLockSettings(@Field("time_for_weekday") int i, @Field("time_for_weekend") int i2, @Field("password") String str);

    @FormUrlEncoded
    @POST("/aweme/v2/minor/user/did/update/")
    Observable<BaseResponse> updateTeenageDidV2(@Field("event_type") int i, @Field("passport") String str, @Field("check_passport") String str2, @Field("face_token") String str3);
}
