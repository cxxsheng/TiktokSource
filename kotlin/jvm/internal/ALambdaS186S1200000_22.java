package kotlin.jvm.internal;

import X.C948920agx;
import X.InterfaceC950150aiw;
import com.bytedance.android.live.v2.Bridge;
import com.bytedance.android.live.v2.StrategyEngine;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes16.dex */
public class ALambdaS186S1200000_22 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS186S1200000_22 aLambdaS186S1200000_22, Object obj, Object obj2) {
        Function1 resolve = (Function1) obj;
        Function1 reject = (Function1) obj2;
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        InterfaceC950150aiw interfaceC950150aiw = ((Bridge) aLambdaS186S1200000_22.l2).LIZ;
        Intrinsics.checkNotNull(interfaceC950150aiw);
        interfaceC950150aiw.LIZLLL(aLambdaS186S1200000_22.l1, aLambdaS186S1200000_22.s0, new ALambdaS906S0100000_22(resolve, (Function1<? super String, Unit>) 131));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS186S1200000_22 aLambdaS186S1200000_22, Object obj, Object obj2) {
        String ch_name = (String) obj;
        Intrinsics.checkNotNullParameter(ch_name, "ch_name");
        ArrayList arrayListLIZ = ((StrategyEngine) aLambdaS186S1200000_22.l2).LIZ(obj2, ch_name, aLambdaS186S1200000_22.s0);
        ArrayList arrayList = (ArrayList) aLambdaS186S1200000_22.l1;
        int i = 0;
        while (true) {
            Intrinsics.checkNotNullParameter(arrayListLIZ, "<this>");
            if (i < arrayListLIZ.size()) {
                Object obj3 = arrayListLIZ.get(i);
                Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                if (!C948920agx.LJFF(arrayList, obj3)) {
                    Intrinsics.checkNotNullParameter(arrayList, "<this>");
                    arrayList.add(obj3);
                }
                i++;
            } else {
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS186S1200000_22(StrategyEngine strategyEngine, StrategyEngine strategyEngine2, String str, ArrayList<String> arrayList) {
        super(2);
        this.$t = arrayList;
        this.l2 = strategyEngine;
        this.s0 = strategyEngine2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS186S1200000_22(Bridge bridge, Bridge bridge2, String str, Object obj) {
        super(2);
        this.$t = obj;
        this.l2 = bridge;
        this.s0 = bridge2;
        this.l1 = str;
    }
}
