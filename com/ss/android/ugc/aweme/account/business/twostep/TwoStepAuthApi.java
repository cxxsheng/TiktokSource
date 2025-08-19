package com.ss.android.ugc.aweme.account.business.twostep;

import X.C0VN6;
import X.C0VNE;
import X.C0VNX;
import android.text.TextUtils;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.network.AccountApiInModule;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import retrofit2.http.Field;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes13.dex */
public final class TwoStepAuthApi {
    public static final Api LIZ;

    public interface Api {
        @POST("/passport/mobile/check_code/")
        Task<C0VNE> checkSmsCode(@Query("code") String str, @Query("type") int i, @Query("aid") int i2, @Query("lark_employee_login_ticket") String str2);

        @GET("/passport/upsms/gen_verify_ticket/")
        Task<C0VNX> fetchUpSmsContent(@Query("aid") String str);

        @FormUrlEncoded
        @POST("/passport/mobile/send_code/")
        Task<C0VN6> sendSmsCode(@Field("type") Integer num, @Field("verify_ticket") String str, @Field("lark_employee_login_ticket") String str2);

        @FormUrlEncoded
        @POST("/passport/account/verify/")
        Task<C0VNE> verifyPassword(@Field("verify_ticket") String str, @Field("aid") String str2, @Field("password") String str3, @Field("mix_mode") String str4);

        @GET("/passport/upsms/verify/")
        Task<C0VNE> verifySms(@Query("verify_ticket") String str, @Query("aid") String str2);

        @GET("/passport/mobile/validate_code/")
        Task<C0VNE> verifySmsCode(@Query("code") String str, @Query("type") int i, @Query("need_ticket") Integer num, @Query("verify_ticket") String str2);

        @FormUrlEncoded
        @POST("/passport/auth/verify/")
        Task<C0VNE> verifyThirdParty(@Field("verify_ticket") String str, @Field("platform") String str2, @Field("code") String str3, @Field("state") String str4, @Field("openId") String str5, @Field("access_token") String str6, @Field("expires_in") String str7, @Field("platform_app_id") String str8);
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(AccountApiInModule.LIZ).build().create(Api.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (Api) objCreate;
    }

    public static Task LIZ(int i, String str, String str2) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i);
        map.put("type", StringBuilderCache.release(sb));
        if (str == null) {
            str = "";
        }
        map.put("verify_ticket", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("lark_employee_login_ticket", str2);
        BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/mobile/send_code/", map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0VNN
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                JSONObject jSONObject;
                try {
                    TaskCompletionSource<C0VN6> taskCompletionSource2 = taskCompletionSource;
                    if (baseApiResponse != null && (jSONObject = baseApiResponse.result) != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    taskCompletionSource2.trySetResult(GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C0VN6.class));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.TwoStepAuthApi$sendSmsCodeByAccountSdk$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                    AccountLog.LIZLLL("TwoStepAuthApi", e);
                    taskCompletionSource.LIZLLL(e);
                }
            }
        });
        return taskCompletionSource.getTask();
    }

    public static Task LIZIZ(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        String str9 = str7;
        String str10 = str5;
        String str11 = str4;
        String str12 = str2;
        String str13 = str6;
        String str14 = str;
        if (PassportErrorInterceptRefactorExp.LIZ()) {
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            HashMap map = new HashMap();
            String str15 = "";
            if (str14 == null) {
                str14 = "";
            }
            map.put("verify_ticket", str14);
            if (str12 == null) {
                str12 = "";
            }
            map.put("platform", str12);
            if (str11 == null) {
                str11 = "";
            }
            map.put("code", str11);
            if (str10 == null) {
                str10 = "";
            }
            map.put("state", str10);
            if (str13 == null) {
                str13 = "";
            }
            map.put("openId", str13);
            if (str9 == null) {
                str9 = "";
            }
            map.put("access_token", str9);
            if (str8 != null) {
                str15 = str8;
            }
            map.put("expires_in", str15);
            map.put("platform_app_id", str3);
            BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/auth/verify/", map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0VNO
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    JSONObject jSONObject;
                    try {
                        TaskCompletionSource<C0VNE> taskCompletionSource2 = taskCompletionSource;
                        if (baseApiResponse != null && (jSONObject = baseApiResponse.result) != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        }
                        taskCompletionSource2.trySetResult(GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C0VNE.class));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.TwoStepAuthApi$verifyThirdParty$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                        AccountLog.LIZLLL("TwoStepAuthApi", e);
                        taskCompletionSource.LIZLLL(e);
                    }
                }
            });
            return taskCompletionSource.getTask();
        }
        try {
            if (TextUtils.isEmpty(str11)) {
                str11 = null;
            }
            if (TextUtils.isEmpty(str9)) {
                str9 = null;
            }
            return LIZ.verifyThirdParty(str14, str12, str11, str10, str13, str9, str8, str3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.two", "verthipar11", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            return null;
        }
    }
}
