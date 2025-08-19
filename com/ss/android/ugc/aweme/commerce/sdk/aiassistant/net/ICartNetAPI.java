package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.net;

import X.C21284318Ba;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public interface ICartNetAPI {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ICartNetAPI> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(297));
    }

    @GET("/cart/cartNum_new")
    Observable<C21284318Ba> getCartNum();
}
