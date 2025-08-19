package kotlin.jvm.internal;

import X.C0E62;
import X.C349910Dgw;
import X.C349920Dgx;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.shopping.orderlist.list.container.OrderListStickyController;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ALambdaS63S2100000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS63S2100000_7 aLambdaS63S2100000_7) {
        AbsYataEventCenter absYataEventCenterLJIIJJI;
        YaTaInstance yaTaInstance = ((OrderListStickyController) aLambdaS63S2100000_7.l2).LIZIZ;
        if (yaTaInstance != null && (absYataEventCenterLJIIJJI = yaTaInstance.LJIIJJI()) != null) {
            absYataEventCenterLJIIJJI.LJII(C0E62.LIZIZ.LIZ(((OrderListStickyController) aLambdaS63S2100000_7.l2).LIZIZ, null, aLambdaS63S2100000_7.s0, aLambdaS63S2100000_7.s1, null, "OrderListStickyController_delayPostEvent"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS63S2100000_7 aLambdaS63S2100000_7) {
        C349910Dgw c349910Dgw;
        C349920Dgx c349920Dgx = (C349920Dgx) aLambdaS63S2100000_7.l2;
        if (c349920Dgx != null && (c349910Dgw = c349920Dgx.LIZLLL) != null) {
            SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.SERIOUS_BUSINESS_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS63S2100000_7.s1);
            sb.append(" handleSchemaWithBtm uri is invalid; schema:");
            sb.append(aLambdaS63S2100000_7.s0);
            c349910Dgw.LIZ(skuErrorMonitorType, StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S2100000_7(OrderListStickyController orderListStickyController, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = orderListStickyController;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S2100000_7(C349920Dgx c349920Dgx, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = c349920Dgx;
        this.s1 = str;
        this.s0 = str2;
    }
}
