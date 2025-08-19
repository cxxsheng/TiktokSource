package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import X.C097E;
import X.C097F;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface OutShareApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<OutShareApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(614));
    }

    @POST("im/service/mango_back_flow_info/get")
    Object getBackFlowInfo(@Body C097F c097f, Continuation<? super BaseResponse> continuation);

    @POST("im/service/user_setting_info/get")
    Object getSettingInfo(@Body C097E c097e, Continuation<? super UserSettingResponse> continuation);
}
