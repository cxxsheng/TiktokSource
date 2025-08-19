package com.ss.android.ugc.aweme.payment.request;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes45.dex */
public final class VerifyPaidVideoRequest {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(798));

    public interface VerifyPaidVideoAPI {
        @FormUrlEncoded
        @POST("/douyin/content_pay/watch_record/")
        Object getConfig(@Field("item_id") String str, @Field("sku_id") String str2, @Field("spu_id") String str3, Continuation<? super BaseResponse> continuation);
    }

    public static Flow LIZ(Aweme aweme) {
        return FlowKt.m3542catch(FlowKt.flow(new VerifyPaidVideoRequest$sendVerifyPaidVideoRequest$2(aweme, null)), new VerifyPaidVideoRequest$sendVerifyPaidVideoRequest$3(null));
    }
}
