package kotlin.jvm.internal;

import X.C948120aff;
import X.C948440agB;
import X.C948920agx;
import X.C949160ahL;
import X.InterfaceC949680aiB;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.TapEvent;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes16.dex */
public class ALambdaS0S0810000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public boolean z8;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0810000_22 aLambdaS0S0810000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(new ALambdaS529S0200000_4((Function0) aLambdaS0S0810000_22.l5, (Function0<Boolean>) aLambdaS0S0810000_22.l4, (Function0<Boolean>) 3), new ALambdaS3S0610000_22((Function2) aLambdaS0S0810000_22.l1, (Function2<? super Long, ? super Long, Object[]>) aLambdaS0S0810000_22.l6, (C948120aff) aLambdaS0S0810000_22.z8, (boolean) aLambdaS0S0810000_22.l0, (Function1<? super TapEvent, Unit>) aLambdaS0S0810000_22.l7, (Function0<? extends ArrayList<C949160ahL>>) aLambdaS0S0810000_22.l3, (Function0<Boolean>) aLambdaS0S0810000_22.l2, (Function0<Boolean>) 2)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0810000_22 aLambdaS0S0810000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(new ALambdaS547S0200000_22((C948440agB) aLambdaS0S0810000_22.l5, (C948440agB) aLambdaS0S0810000_22.l7, (Function0<String>) 68), new ALambdaS3S0610000_22((ArrayList) aLambdaS0S0810000_22.l2, (ArrayList<InterfaceC949680aiB>) aLambdaS0S0810000_22.l1, (ArrayList<InterfaceC949680aiB>) aLambdaS0S0810000_22.l3, (ArrayList<InterfaceC949680aiB>) aLambdaS0S0810000_22.l6, (Function0<Boolean>) aLambdaS0S0810000_22.l4, (Function0<Integer>) aLambdaS0S0810000_22.z8, (boolean) aLambdaS0S0810000_22.l5, (C948440agB) 3)), RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS547S0200000_22((C948440agB) aLambdaS0S0810000_22.l5, (C948440agB) aLambdaS0S0810000_22.l7, (Function0<String>) 69)), new ALambdaS56S0500000_22((Function0) aLambdaS0S0810000_22.l6, (Function0<Boolean>) aLambdaS0S0810000_22.l0, (InterfaceC949680aiB) aLambdaS0S0810000_22.l1, (ArrayList<InterfaceC949680aiB>) aLambdaS0S0810000_22.l3, (ArrayList<InterfaceC949680aiB>) aLambdaS0S0810000_22.l5, (C948440agB) 13)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0810000_22(Function0 function0, Function0<Boolean> function02, Function0<Boolean> function03, Function2<? super Long, ? super Long, Object[]> function2, C948120aff c948120aff, boolean z, Function1<? super TapEvent, Unit> function1, Function0<? extends ArrayList<C949160ahL>> function04, Function0<Boolean> function05, Function0<Boolean> function06) {
        super(0);
        this.$t = function06;
        this.l5 = function0;
        this.l4 = function02;
        this.l1 = function03;
        this.l6 = function2;
        this.z8 = c948120aff;
        this.l0 = z;
        this.l7 = function1;
        this.l3 = function04;
        this.l2 = function05;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0810000_22(C948440agB c948440agB, C948440agB c948440agB2, Function0<Long> function0, ArrayList<InterfaceC949680aiB> arrayList, ArrayList<InterfaceC949680aiB> arrayList2, ArrayList<InterfaceC949680aiB> arrayList3, Function0<Boolean> function02, Function0<Integer> function03, boolean z, InterfaceC949680aiB interfaceC949680aiB) {
        super(0);
        this.$t = interfaceC949680aiB;
        this.l5 = c948440agB;
        this.l7 = c948440agB2;
        this.l2 = function0;
        this.l1 = arrayList;
        this.l3 = arrayList2;
        this.l6 = arrayList3;
        this.l4 = function02;
        this.z8 = function03;
        this.l0 = z;
    }
}
