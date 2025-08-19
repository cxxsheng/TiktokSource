package kotlin.jvm.internal;

import X.C947820afB;
import X.C947920afL;
import X.C948540agL;
import X.C948570agO;
import X.C948920agx;
import X.C949120ahH;
import X.C949190ahO;
import X.C949210ahQ;
import X.InterfaceC948580agP;
import com.relax.relaxframework.AlignItems;
import com.relax.relaxframework.ElementAttribute;
import com.relax.relaxframework.FlexDirection;
import com.relax.relaxframework.JustifyContent;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.TapEvent;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public class ALambdaS0S01200000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l10;
    public Object l11;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public Object l9;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S01200000_22 aLambdaS0S01200000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Row.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        c949120ahHInvoke.LJIIIZ(new ALambdaS0S01200000_22((Function0) aLambdaS0S01200000_22.l1, (C949190ahO) aLambdaS0S01200000_22.l9, (Function0) aLambdaS0S01200000_22.l6, (Function0) aLambdaS0S01200000_22.l5, (Function1) aLambdaS0S01200000_22.l11, (Function0) aLambdaS0S01200000_22.l8, (Function0) aLambdaS0S01200000_22.l4, (InterfaceC948580agP) aLambdaS0S01200000_22.l2, (Function0) aLambdaS0S01200000_22.l7, (Function0) aLambdaS0S01200000_22.l3, (Function1) aLambdaS0S01200000_22.l10, (Function0) aLambdaS0S01200000_22.l0, 0));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S01200000_22 aLambdaS0S01200000_22) {
        Function0<C949120ahH> function0 = RelaxFrameworkKt.LJIIJJI;
        C949120ahH c949120ahHInvoke = function0.invoke();
        ElementAttribute elementAttribute = ElementAttribute.FlexDirection;
        FlexDirection flexDirection = FlexDirection.Column;
        c949120ahHInvoke.LJIILJJIL(elementAttribute, flexDirection.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJI(RelaxFrameworkKt.LJJIII(12));
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIII(100));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(100));
        c947920afL.LJII(RelaxFrameworkKt.LJJIII(2));
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947820afB));
        c949120ahHInvoke.LJIIIZ(new ALambdaS853S0100000_22((Function0) aLambdaS0S01200000_22.l1, (Function0<Boolean>) 194));
        C949120ahH c949120ahHInvoke2 = function0.invoke();
        c949120ahHInvoke2.LJIILJJIL(elementAttribute, flexDirection.getValue());
        c949120ahHInvoke2.LJIILJJIL(ElementAttribute.JustifyContent, JustifyContent.SpaceBetween.getValue());
        c949120ahHInvoke2.LJIIIZ(new ALambdaS9S0700000_22((C949190ahO) aLambdaS0S01200000_22.l9, (C949190ahO) aLambdaS0S01200000_22.l6, (Function0<Boolean>) aLambdaS0S01200000_22.l5, (Function0<Boolean>) aLambdaS0S01200000_22.l11, (Function1<? super Long, String>) aLambdaS0S01200000_22.l8, (Function0<C948570agO>) aLambdaS0S01200000_22.l4, (Function0<Boolean>) aLambdaS0S01200000_22.l2, (InterfaceC948580agP) 1));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke, c949120ahHInvoke2, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS141S0400000_22((Function0) aLambdaS0S01200000_22.l7, (Function0<String>) aLambdaS0S01200000_22.l3, (Function0<C948540agL>) aLambdaS0S01200000_22.l10, (Function1<? super TapEvent, Unit>) aLambdaS0S01200000_22.l0, (Function0<String>) 22)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S01200000_22(Function0 function0, Function0<String> function02, C949190ahO c949190ahO, Function0<Boolean> function03, Function0<Boolean> function04, Function1<? super Long, String> function1, Function0<C948570agO> function05, Function0<Boolean> function06, InterfaceC948580agP interfaceC948580agP, Function0<Boolean> function07, Function0<Boolean> function08, Function1<? super String, Unit> function12, Function0<String> function09) {
        super(0);
        this.$t = function09;
        this.l1 = function0;
        this.l9 = function02;
        this.l6 = c949190ahO;
        this.l5 = function03;
        this.l11 = function04;
        this.l8 = function1;
        this.l4 = function05;
        this.l2 = function06;
        this.l7 = interfaceC948580agP;
        this.l3 = function07;
        this.l10 = function08;
        this.l0 = function12;
    }
}
