package com.ss.android.ugc.aweme.miniluna.viprefactor.api;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes42.dex */
public interface CommerceInfoApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<CommerceInfoApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(400));
    }

    @POST("/luna/commerce/v2/commerce_info")
    Observable<String> getMyCommerceInfo(@Body CommerceInfoRequest commerceInfoRequest);
}
