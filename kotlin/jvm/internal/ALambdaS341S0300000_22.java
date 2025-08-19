package kotlin.jvm.internal;

import X.C947810afA;
import X.C947920afL;
import X.C948120aff;
import X.C948440agB;
import X.C948470agE;
import X.C948920agx;
import X.C949120ahH;
import X.C949160ahL;
import X.C950180aiz;
import X.C950200aj1;
import X.C950220aj3;
import X.C950240aj5;
import X.InterfaceC500170Jci;
import X.InterfaceC948580agP;
import com.bytedance.android.dynamic.ComponentsVideoCardIndexKt;
import com.bytedance.android.live.v2.StrategyEngine;
import com.relax.relaxframework.AlignItems;
import com.relax.relaxframework.ElementAttribute;
import com.relax.relaxframework.JustifyContent;
import com.relax.relaxframework.RelaxFrameworkKt;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes16.dex */
public class ALambdaS341S0300000_22 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS341S0300000_22 aLambdaS341S0300000_22, Object obj, Object obj2) {
        ArrayList value = (ArrayList) obj;
        String key = (String) obj2;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(key, "key");
        StrategyEngine strategyEngine = (StrategyEngine) aLambdaS341S0300000_22.l2;
        Map map = (Map) aLambdaS341S0300000_22.l1;
        Map map2 = (Map) aLambdaS341S0300000_22.l0;
        for (int i = 0; i < value.size(); i++) {
            Object obj3 = value.get(i);
            Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
            C950200aj1 c950200aj1 = new C950200aj1((C950180aiz) obj3, key, false);
            strategyEngine.getClass();
            StrategyEngine.LIZJ(c950200aj1, map, map2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS341S0300000_22 aLambdaS341S0300000_22, Object obj, Object obj2) {
        C949160ahL item = (C949160ahL) obj;
        final int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(item, "item");
        Function2<C948440agB, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsVideoCardIndexKt.LIZ;
        Function0 function0LJIIJJI = RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((C948120aff) aLambdaS341S0300000_22.l2, 138));
        InterfaceC500170Jci interfaceC500170JciLJIIL = RelaxFrameworkKt.LJIIL(function2, new C948440agB(new Function0<Boolean>() { // from class: com.bytedance.android.dynamic.ComponentsHistoryCardIndexKt$HistoryCard$1$2$1$2$switch__3$1$match__3$2$1$switch__8$1$match__8$2$1$for__0$1$1$VideoCard__0$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z;
                if (iIntValue == 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }, new ALambdaS853S0100000_22(item, 140), new ALambdaS853S0100000_22(item, 141), new ALambdaS853S0100000_22(item, 142), new ALambdaS853S0100000_22(item, 143), (Function0) aLambdaS341S0300000_22.l1, (Function0) aLambdaS341S0300000_22.l0, RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((C948120aff) aLambdaS341S0300000_22.l2, 139)), new ALambdaS853S0100000_22((C948120aff) aLambdaS341S0300000_22.l2, 144), null, null, function0LJIIJJI, 1536), null);
        Intrinsics.checkNotNull(interfaceC500170JciLJIIL, "null cannot be cast to non-null type com.relax.relaxframework.RxElement");
        return interfaceC500170JciLJIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS341S0300000_22 aLambdaS341S0300000_22, Object obj, Object obj2) {
        C947810afA item = (C947810afA) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(item, "item");
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LIZIZ(new C948470agE(219551779L));
        c947920afL.LJII(RelaxFrameworkKt.LJJIII(4));
        c947920afL.LJIJI(RelaxFrameworkKt.LJJIII(8));
        c947920afL.LJJIIJ(RelaxFrameworkKt.LJJIII(8));
        c947920afL.LJJIIZ(RelaxFrameworkKt.LJJIII(8));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(24));
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.JustifyContent, JustifyContent.Center.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        c949120ahHInvoke.LJIILIIL(new ALambdaS72S0201000_22((Function3) aLambdaS341S0300000_22.l2, (Function3<? super String, ? super String, ? super Integer, Unit>) item, (C947810afA) iIntValue, 0));
        c949120ahHInvoke.LJIIJJI(new ALambdaS495S0200000_22(item, (InterfaceC948580agP) aLambdaS341S0300000_22.l1, 5));
        c949120ahHInvoke.LJIIIZ(new ALambdaS547S0200000_22(item, (C947810afA) aLambdaS341S0300000_22.l0, (Function0<String>) 34));
        Intrinsics.checkNotNull(c949120ahHInvoke, "null cannot be cast to non-null type com.relax.relaxframework.RxElement");
        return c949120ahHInvoke;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS341S0300000_22(StrategyEngine strategyEngine, StrategyEngine strategyEngine2, Map<String, C950240aj5> map, Map<String, C950220aj3> map2) {
        super(2);
        this.$t = map2;
        this.l2 = strategyEngine;
        this.l1 = strategyEngine2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS341S0300000_22(Function3 function3, Function3<? super String, ? super String, ? super Integer, Unit> function32, InterfaceC948580agP interfaceC948580agP, Function0<String> function0) {
        super(2);
        this.$t = function0;
        this.l2 = function3;
        this.l1 = function32;
        this.l0 = interfaceC948580agP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS341S0300000_22(Function0 function0, Function0<Boolean> function02, Function0<Boolean> function03, C948120aff c948120aff) {
        super(2);
        this.$t = c948120aff;
        this.l1 = function0;
        this.l0 = function02;
        this.l2 = function03;
    }
}
