package com.ss.android.ugc.aweme.compliance.protection.viewmodel.api;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.MinorSettingRespV2;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TeenNewUserOutApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(249));

    public interface Api {
        @GET("/aweme/v1/minor/check/sms_code/")
        Observable<BaseResponse> checkSmsCode(@Query("sms_code") String str);

        @FormUrlEncoded
        @POST("/aweme/v1/minor/mode/enter/")
        Observable<MinorSettingRespV2> enterMode(@Field("password") String str, @Field("phone_number") String str2, @Field("age") Integer num, @Field("enter_from") Integer num2);

        @FormUrlEncoded
        @POST("/aweme/v1/minor/mode/exit/")
        Observable<MinorSettingRespV2> exitMode(@Field("password") String str, @Field("enter_from") Integer num);

        @GET("/aweme/v1/minor/get/phone_number/")
        Observable<GetPhoneResponse> getPhoneNumber();

        @GET("/aweme/v1/minor/notify/sms_code/")
        Observable<BaseResponse> notifySmsCode(@Query("code_type") String str);

        @FormUrlEncoded
        @POST("/aweme/v1/minor/update/settings/")
        Observable<BaseResponse> updateSettings(@Field("password") String str, @Field("phone_number") String str2);
    }

    public static final class GetPhoneResponse extends BaseResponse {

        @SerializedName("phone_number")
        public final String a;

        public final String LJJLIIIJLJLI() {
            return this.a;
        }
    }

    public static Api LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Api) value;
    }

    public static Observable LIZIZ(int i, String str, Integer num, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            num = -1;
        }
        if (i == 0) {
            return LIZ().exitMode(str, num);
        }
        return LIZ().enterMode(str, null, null, num);
    }
}
