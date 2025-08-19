package com.ss.android.ugc.aweme.nationaltask.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.discover.model.CommerceShoppingCartDetail;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import retrofit2.http.GET;

/* loaded from: classes22.dex */
public final class CommerceShoppingCartDetailApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(445));

    public interface ICommerceShoppingCartDetailApi {
        @GET("/aweme/v1/commerce/shopping_cart/detail/")
        ListenableFuture<CommerceShoppingCartDetail> getCommerceShoppingCartDetail();
    }
}
