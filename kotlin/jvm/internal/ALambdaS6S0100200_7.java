package kotlin.jvm.internal;

import X.InterfaceC361720Dzz;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.shopping.orderlist.common.controller.OrderListPreloadController;
import com.bytedance.android.shopping.orderlist.common.model.OrderListPreloadResultCode;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardDiscountOrMarketPriceView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS6S0100200_7 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0100200_7 aLambdaS6S0100200_7, Object obj) {
        InterfaceC361720Dzz interfaceC361720Dzz = (InterfaceC361720Dzz) aLambdaS6S0100200_7.l0;
        OrderListPreloadResultCode orderListPreloadResultCode = OrderListPreloadResultCode.GET_QUERY_RESPONSE_FAILURE;
        interfaceC361720Dzz.onResult(false, orderListPreloadResultCode.getCode(), orderListPreloadResultCode.getMsg());
        OrderListPreloadController.LJIIIZ = System.currentTimeMillis() - aLambdaS6S0100200_7.j2;
        OrderListPreloadController.LJIIJ = System.currentTimeMillis() - aLambdaS6S0100200_7.j1;
        OrderListPreloadController.LJII = Integer.valueOf(orderListPreloadResultCode.getCode());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0100200_7 aLambdaS6S0100200_7, Object obj) {
        String str;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS6S0100200_7.j2));
        long j = aLambdaS6S0100200_7.j1;
        if (j != 0 && j != aLambdaS6S0100200_7.j2) {
            str = ((ProductFlowCardDiscountOrMarketPriceView) aLambdaS6S0100200_7.l0).f;
        } else {
            str = null;
        }
        it.setSuffixText(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0100200_7(InterfaceC361720Dzz interfaceC361720Dzz, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC361720Dzz;
        this.j2 = j;
        this.j1 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0100200_7(long j, long j2, ProductFlowCardDiscountOrMarketPriceView productFlowCardDiscountOrMarketPriceView, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.j1 = j2;
        this.l0 = productFlowCardDiscountOrMarketPriceView;
    }
}
