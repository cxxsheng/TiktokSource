package com.ss.android.ugc.aweme.shortvideo.payment;

import X.C1389250m9A;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentMusicCheckResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentUserItemsResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.model.QueryAuthorSettingsResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.model.SubscribePrivilegeInfoResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes45.dex */
public final class PaymentSettingAPI {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(425));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(426));

    public interface API {
        @GET("/douyin/content_pay/charge/recommend/config/")
        Object getConfig(Continuation<? super C1389250m9A> continuation);

        @FormUrlEncoded
        @POST("/douyin/content_pay/music/check/")
        Object getMusicCheck(@Field("music_id") String str, Continuation<? super PaymentMusicCheckResponse> continuation);

        @GET("/webcast/paid/get_user_items/")
        Object getPaidUserItems(@Query("count") int i, @Query("cursor") String str, @Query("user_id") long j, Continuation<? super PaymentUserItemsResponse> continuation);

        @GET("/webcast/show/author/query_settings/")
        Object getPaymentSetting(@Query("setting_keys") String str, Continuation<? super QueryAuthorSettingsResponse> continuation);

        @GET("/douyin/content_pay/charge/permission/")
        Object getPermission(@Query("video_type") int i, Continuation<? super PaymentChargePermissionResponse> continuation);

        @GET("/webcast/subscribe/get_privilege_info/")
        Object getPrivilegeInfo(@Query("author_id") String str, @Query("privilege_type") int i, Continuation<? super SubscribePrivilegeInfoResponse> continuation);

        @FormUrlEncoded
        @POST("/webcast/show/author/update_settings/")
        Object setPaymentSetting(@Field("settings_json") String str, Continuation<? super Unit> continuation);
    }

    public static Flow LIZLLL() {
        return FlowKt.m3542catch(FlowKt.flow(new PaymentSettingAPI$getPrivilegeInfo$1(null)), new PaymentSettingAPI$getPrivilegeInfo$2(null));
    }

    public static Flow LIZ(String str) {
        return FlowKt.m3542catch(FlowKt.flow(new PaymentSettingAPI$getMusicCheck$1(str, null)), new PaymentSettingAPI$getMusicCheck$2(null));
    }

    public static Flow LIZIZ(String str) {
        return FlowKt.m3542catch(FlowKt.flow(new PaymentSettingAPI$getPaymentSetting$1(str, null)), new PaymentSettingAPI$getPaymentSetting$2(null));
    }

    public static Flow LIZJ(int i) {
        return FlowKt.m3542catch(FlowKt.flow(new PaymentSettingAPI$getPermission$1(i, null)), new PaymentSettingAPI$getPermission$2(null));
    }

    public static Flow LJ(String str) {
        return FlowKt.m3542catch(FlowKt.flow(new PaymentSettingAPI$updatePaymentSetting$1(str, null)), new PaymentSettingAPI$updatePaymentSetting$2(null));
    }
}
