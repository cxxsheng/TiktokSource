package com.ss.android.ugc.aweme.account.network;

import X.C0AY1;
import X.C0HV3;
import X.C0V0Q;
import X.C0V17;
import X.C0V1S;
import X.C0V9S;
import X.C0VGD;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes13.dex */
public final class AccountApiInModule {
    public static final String LIZ;
    public static final Api LIZIZ;

    public interface Api {
        @GET("/passport/mobile/can_check_unusable/")
        ListenableFuture<Object> canCheckPhoneNumberUnusable(@Query("mix_mode") String str, @Query("mobile") String str2);

        @GET("/passport/password/has_set/")
        ListenableFuture<Object> checkPasswordSet();

        @GET("/passport/mobile/is_unusable_by_receipt/")
        Task<C0V9S> checkPhoneNumState(@Query("mobile") String str, @Query("mix_mode") int i);

        @GET("/passport/mobile/check_unusable/")
        ListenableFuture<Object> checkPhoneNumberUnusable(@Query("mix_mode") String str, @Query("mobile") String str2);

        @GET("https://rc.snssdk.com/verify/get_info")
        ListenableFuture<C0VGD> getVerifyInfo(@Query("uid") String str, @Query("verify_type") String str2, @Query("shark_ticket") String str3);

        @FormUrlEncoded
        @POST("/passport/user/login_by_verify_ticket/")
        ListenableFuture<String> loginByTicket(@Field("verify_ticket") String str, @Field("multi_login") int i);

        @FormUrlEncoded
        @POST("/passport/cancel/login/")
        Task<String> loginDuringAccountRemoval(@Field("token") String str, @Field("multi_login") int i);

        @FormUrlEncoded
        @POST("/passport/cancel/login/")
        Call<String> loginDuringRemoval(@Field("token") String str, @Field("multi_login") int i);

        @FormUrlEncoded
        @POST("/user/update/user_info_for_sync/")
        ListenableFuture<C0V17<C0AY1>> syncUserInfo2Tt(@Field("aid") int i, @Field("sync_ticket") String str, @Field("screen_name") String str2);

        @GET("/passport/mobile/bind/v1/")
        ListenableFuture<C0V17<C0V0Q>> thirdLoginForceBind(@Query("type") int i, @Query("mobile") String str, @Query("code") String str2, @Query("not_login_ticket") String str3, @Query("verify_ticket") String str4);

        @GET("/passport/upsms/query_verify/")
        ListenableFuture<C0V1S> upSmsVerify(@Query("verify_ticket") String str, @Query("upstream_verify_type") int i);

        @FormUrlEncoded
        @POST("https://rc.snssdk.com/verify/verify_info")
        ListenableFuture<String> verifyVerifyInfo(@Field("uid") String str, @Field("verify_type") String str2, @Field("verify_data") String str3, @Field("shark_ticket") String str4);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        String strRelease = StringBuilderCache.release(sb);
        LIZ = strRelease;
        LIZIZ = (Api) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(strRelease).build().create(Api.class);
    }

    public static Task<C0V9S> LIZ(String str) {
        if (PassportErrorInterceptRefactorExp.LIZ()) {
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            HashMap map = new HashMap();
            map.put("mobile", C0HV3.LIZ(str));
            map.put("mix_mode", ProfileManager.VERSION);
            BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/mobile/is_unusable_by_receipt/", map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V9U
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    try {
                        taskCompletionSource.trySetResult((C0V9S) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(baseApiResponse.result), C0V9S.class));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.n.AccountApiInModule$3", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                        AccountLog.LIZLLL("AccountApiInModule", e);
                        taskCompletionSource.LIZLLL(e);
                    }
                }
            });
            return taskCompletionSource.getTask();
        }
        try {
            return LIZIZ.checkPhoneNumState(C0HV3.LIZ(str), 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.n.acc4", "chphonumsta1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            return Task.forError(e);
        }
    }
}
