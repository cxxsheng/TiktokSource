package com.bytedance.android.shopping.orderlist.common.debug;

import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.IECOrderListService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class OrderUIDebugClientHelper {
    public static final IECOrderListService LIZ;
    public static final Lazy LIZIZ;

    static {
        IECOrderListService orderListService;
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            orderListService = iEShoppingService.getOrderListService();
        } else {
            orderListService = null;
        }
        LIZ = orderListService;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(82));
    }
}
