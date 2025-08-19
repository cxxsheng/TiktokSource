package kotlin.jvm.internal;

import X.AbstractC327660Cm9;
import X.C0E5M;
import X.C327830CmQ;
import X.C353770DnA;
import X.InterfaceC338530D8u;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.shopping.buynow.monitor.param.BuyNowOrderNode;
import com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenDurationMonitor;
import com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenPoint;
import com.bytedance.android.shopping.sku.common.monitor.duration.SkuYataFirstScreenDurationMonitor;
import com.bytedance.android.shopping.sku.common.monitor.duration.SkuYataFirstScreenPoint;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ALambdaS53S0200100_7 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS53S0200100_7 aLambdaS53S0200100_7) {
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(((C353770DnA) aLambdaS53S0200100_7.l1).LIZIZ());
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZJ(aLambdaS53S0200100_7.j2, ((BuyNowOrderNode) aLambdaS53S0200100_7.l0).getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS53S0200100_7 aLambdaS53S0200100_7) {
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(((CollectYataFirstScreenDurationMonitor) aLambdaS53S0200100_7.l1).LIZJ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZJ(aLambdaS53S0200100_7.j2, ((CollectYataFirstScreenPoint) aLambdaS53S0200100_7.l0).getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS53S0200100_7 aLambdaS53S0200100_7) {
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(((SkuYataFirstScreenDurationMonitor) aLambdaS53S0200100_7.l1).LIZJ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZJ(aLambdaS53S0200100_7.j2, ((SkuYataFirstScreenPoint) aLambdaS53S0200100_7.l0).getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS53S0200100_7 aLambdaS53S0200100_7) {
        ExecuteContext executeContext = (ExecuteContext) aLambdaS53S0200100_7.l0;
        if (executeContext != null) {
            C327830CmQ c327830CmQ = (C327830CmQ) aLambdaS53S0200100_7.l1;
            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pdp_check_login_time", Long.valueOf(aLambdaS53S0200100_7.j2)));
            c327830CmQ.getClass();
            AbstractC327660Cm9.LIZIZ(executeContext, mapMapOf);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0200100_7(ExecuteContext executeContext, C327830CmQ c327830CmQ, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = executeContext;
        this.l1 = c327830CmQ;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0200100_7(CollectYataFirstScreenDurationMonitor collectYataFirstScreenDurationMonitor, CollectYataFirstScreenPoint collectYataFirstScreenPoint, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = collectYataFirstScreenDurationMonitor;
        this.l0 = collectYataFirstScreenPoint;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0200100_7(SkuYataFirstScreenDurationMonitor skuYataFirstScreenDurationMonitor, SkuYataFirstScreenPoint skuYataFirstScreenPoint, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = skuYataFirstScreenDurationMonitor;
        this.l0 = skuYataFirstScreenPoint;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0200100_7(C353770DnA c353770DnA, BuyNowOrderNode buyNowOrderNode, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = c353770DnA;
        this.l0 = buyNowOrderNode;
        this.j2 = j;
    }
}
