package kotlin.jvm.internal;

import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ALambdaS2S1120000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S1120000_7 aLambdaS2S1120000_7) {
        OrderCommonBusinessMonitor orderCommonBusinessMonitor = (OrderCommonBusinessMonitor) aLambdaS2S1120000_7.l1;
        orderCommonBusinessMonitor.LIZJ("page_finish", new ALambdaS2S1120000_7(aLambdaS2S1120000_7.s0, aLambdaS2S1120000_7.z3, aLambdaS2S1120000_7.z2, orderCommonBusinessMonitor, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1120000_7 aLambdaS2S1120000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS2S1120000_7.s0);
        sb.append(", forward: ");
        sb.append((Boolean) aLambdaS2S1120000_7.l1);
        sb.append(", reuse: ");
        sb.append(aLambdaS2S1120000_7.z3);
        sb.append(", fromViewPagerUtils:");
        sb.append(aLambdaS2S1120000_7.z2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1120000_7 aLambdaS2S1120000_7) {
        String str;
        long jCurrentTimeMillis;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("request_type", aLambdaS2S1120000_7.s0);
        if (aLambdaS2S1120000_7.z3) {
            str = "loading";
        } else if (aLambdaS2S1120000_7.z2) {
            str = "error";
        } else {
            str = "success";
        }
        pairArr[1] = TuplesKt.to("page_state", str);
        if (aLambdaS2S1120000_7.z3) {
            jCurrentTimeMillis = System.currentTimeMillis() - ((OrderCommonBusinessMonitor) aLambdaS2S1120000_7.l1).LJFF;
        } else {
            jCurrentTimeMillis = 0;
        }
        pairArr[2] = TuplesKt.to("loading_duration", Long.valueOf(jCurrentTimeMillis));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        boolean z = aLambdaS2S1120000_7.z3;
        OrderCommonBusinessMonitor orderCommonBusinessMonitor = (OrderCommonBusinessMonitor) aLambdaS2S1120000_7.l1;
        if (z) {
            orderCommonBusinessMonitor.LIZIZ(mapMutableMapOf);
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1120000_7(String str, Boolean bool, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = bool;
        this.z3 = z;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1120000_7(OrderCommonBusinessMonitor orderCommonBusinessMonitor, String str, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderCommonBusinessMonitor;
        this.s0 = str;
        this.z3 = z;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1120000_7(String str, boolean z, boolean z2, OrderCommonBusinessMonitor orderCommonBusinessMonitor, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.z3 = z;
        this.z2 = z2;
        this.l1 = orderCommonBusinessMonitor;
    }
}
