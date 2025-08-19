package com.ss.android.ugc.aweme.commercialize.utils;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class CreateOrderApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);

    public interface RealApi {
        @FormUrlEncoded
        @POST("/aweme/v1/dypay/open/order/create/")
        ListenableFuture<OrderResponse> createOrder(@Field("prepay_order_id") String str);
    }

    public static ListenableFuture LIZ(String prepayOrderId) {
        Intrinsics.checkNotNullParameter(prepayOrderId, "prepayOrderId");
        return LIZ.createOrder(prepayOrderId);
    }
}
