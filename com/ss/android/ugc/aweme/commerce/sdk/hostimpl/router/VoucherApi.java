package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.router;

import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import retrofit2.http.GET;

/* loaded from: classes5.dex */
public final class VoucherApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(417));

    public interface RealApi {
        @GET("/aweme/v1/ecology/coupon/apply/")
        ListenableFuture<VoucherLiveResponse> applyEcologyCoupon();
    }
}
