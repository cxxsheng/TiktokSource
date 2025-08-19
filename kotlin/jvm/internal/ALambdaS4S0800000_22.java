package kotlin.jvm.internal;

import X.C0B27;
import X.C947180ae9;
import X.C947190aeA;
import X.C947420aeX;
import X.C947440aeZ;
import X.C947450aea;
import X.C947520aeh;
import X.C947820afB;
import X.C947920afL;
import X.C948390ag6;
import X.C948600agR;
import X.C948760agh;
import X.C948920agx;
import X.C949120ahH;
import X.C949280ahX;
import X.C949440ahn;
import X.C949530ahw;
import X.InterfaceC500170Jci;
import X.InterfaceC774630UKc;
import X.InterfaceC947270aeI;
import X.InterfaceC948580agP;
import X.InterfaceC949680aiB;
import com.bytedance.android.dynamic.model.HTSLiveHistoryPrecipitationDetail;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.rts.foundation.Promise;
import com.bytedance.salamander.endlive.ComponentsDynamicCompKt;
import com.relax.relaxframework.ElementAttribute;
import com.relax.relaxframework.FlexDirection;
import com.relax.relaxframework.JustifyContent;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.TapEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS3S0900000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS4S0800000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0800000_22(WeakReference weakReference, WeakReference<C947190aeA> weakReference2, Function0<Boolean> function0, Ref.BooleanRef booleanRef, Function1<? super String, Boolean> function1, Function0<LiveEndInfo> function02, Ref.LongRef longRef, Function3<? super Long, ? super Long, ? super Boolean, Unit> function3, Function0<Boolean> function03) {
        super(0);
        this.$t = function03;
        this.l6 = weakReference;
        this.l4 = weakReference2;
        this.l7 = function0;
        this.l3 = booleanRef;
        this.l5 = function1;
        this.l0 = function02;
        this.l2 = longRef;
        this.l1 = function3;
    }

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S0800000_22 aLambdaS4S0800000_22) {
        final C948600agR c948600agR = (C948600agR) aLambdaS4S0800000_22.l5;
        Function0<? extends ArrayList<C948390ag6>> function0 = c948600agR.LIZ;
        final Function0 function02 = (Function0) aLambdaS4S0800000_22.l7;
        final Function0 function03 = (Function0) aLambdaS4S0800000_22.l4;
        final Function0 function04 = (Function0) aLambdaS4S0800000_22.l1;
        final Function0 function05 = (Function0) aLambdaS4S0800000_22.l0;
        final Function0 function06 = (Function0) aLambdaS4S0800000_22.l6;
        final Function0 function07 = (Function0) aLambdaS4S0800000_22.l3;
        final Function0 function08 = (Function0) aLambdaS4S0800000_22.l2;
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIILLIIL(function0, new Function2<C948390ag6, Integer, InterfaceC500170Jci>() { // from class: com.bytedance.android.dynamic.MainKt$LiveDynamicMain$1$4$1$switch__0$2$match__0$2$1$2$2$4$4$for__1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ InterfaceC500170Jci invoke(C948390ag6 c948390ag6, Integer num) {
                C948390ag6 item = c948390ag6;
                num.intValue();
                Intrinsics.checkNotNullParameter(item, "item");
                C949530ahw c949530ahwInvoke = RelaxFrameworkKt.LJJIII.invoke();
                C947920afL c947920afL = new C947920afL();
                c947920afL.LJIILL(RelaxFrameworkKt.LJJIFFI(100));
                c949530ahwInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
                c949530ahwInvoke.LJIIIZ(new ALambdaS3S0900000_22(item, (C948390ag6) c948600agR, (C948600agR) function02, function03, (Function0<Boolean>) function04, (Function0<Double>) function05, (Function0<Boolean>) function06, (Function0<? extends ArrayList<C948760agh>>) function07, (Function0<Double>) function08, (Function0<? extends ArrayList<HTSLiveHistoryPrecipitationDetail>>) 1));
                Intrinsics.checkNotNull(c949530ahwInvoke, "null cannot be cast to non-null type com.relax.relaxframework.RxElement");
                return c949530ahwInvoke;
            }
        }));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS4S0800000_22 aLambdaS4S0800000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS4S0800000_22.l4, new ALambdaS9S0700000_22((C947520aeh) aLambdaS4S0800000_22.l6, (C947520aeh) aLambdaS4S0800000_22.l1, (Function1<Object, Unit>) aLambdaS4S0800000_22.l0, (Function1<Object, Unit>) aLambdaS4S0800000_22.l5, (C947450aea) aLambdaS4S0800000_22.l2, (Ref.ObjectRef<InterfaceC774630UKc>) aLambdaS4S0800000_22.l3, (Function0<Unit>) aLambdaS4S0800000_22.l7, (Function1<? super Boolean, Unit>) 5)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS4S0800000_22 aLambdaS4S0800000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS4S0800000_22.l4, new ALambdaS9S0700000_22((InterfaceC949680aiB) aLambdaS4S0800000_22.l6, (InterfaceC949680aiB) aLambdaS4S0800000_22.l2, (Function0<LiveEndInfo>) aLambdaS4S0800000_22.l7, (Function0<C0B27>) aLambdaS4S0800000_22.l3, (C947190aeA) aLambdaS4S0800000_22.l0, (Function0<Unit>) aLambdaS4S0800000_22.l1, (Function1<? super String, Unit>) aLambdaS4S0800000_22.l5, (Ref.ObjectRef<InterfaceC774630UKc>) 6)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0800000_22 aLambdaS4S0800000_22) {
        String anchorId;
        InterfaceC948580agP interfaceC948580agP;
        if (!((Ref.BooleanRef) aLambdaS4S0800000_22.l5).element) {
            C949280ahX c949280ahX = (C949280ahX) ((WeakReference) aLambdaS4S0800000_22.l7).get();
            ((Ref.BooleanRef) aLambdaS4S0800000_22.l5).element = true;
            Function3 function3 = (Function3) aLambdaS4S0800000_22.l0;
            if (c949280ahX == null || (interfaceC948580agP = c949280ahX.LIZ) == null || (anchorId = interfaceC948580agP.getAnchorId()) == null) {
                anchorId = "";
            }
            ((Promise) function3.invoke(anchorId, Long.valueOf(((Ref.LongRef) aLambdaS4S0800000_22.l4).element), ((Ref.ObjectRef) aLambdaS4S0800000_22.l1).element)).then(new ALambdaS32S0500000_22((Ref.LongRef) aLambdaS4S0800000_22.l4, (Ref.LongRef) aLambdaS4S0800000_22.l1, (Ref.ObjectRef<String>) aLambdaS4S0800000_22.l2, (Function0<HTSLivePaidLiveContainer>) aLambdaS4S0800000_22.l6, (Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit>) aLambdaS4S0800000_22.l3, (Ref.BooleanRef) 1), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.jvm.internal.AFLambdaS320S0000000_22] */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.jvm.internal.AFLambdaS320S0000000_22] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS4S0800000_22 aLambdaS4S0800000_22) {
        C947180ae9 c947180ae9;
        if (((Ref.BooleanRef) aLambdaS4S0800000_22.l0).element && (c947180ae9 = (C947180ae9) ((WeakReference) aLambdaS4S0800000_22.l3).get()) != null) {
            c947180ae9.LJ(((Ref.DoubleRef) aLambdaS4S0800000_22.l4).element);
        }
        ((Function0) aLambdaS4S0800000_22.l6).invoke();
        ((Function0) aLambdaS4S0800000_22.l5).invoke();
        T t2 = ((Ref.ObjectRef) aLambdaS4S0800000_22.l7).element;
        if (t2 != 0) {
            C947440aeZ.LIZ(t2);
            ((Ref.ObjectRef) aLambdaS4S0800000_22.l7).element = null;
            ((Function0) ((Ref.ObjectRef) aLambdaS4S0800000_22.l1).element).invoke();
        }
        ((Ref.ObjectRef) aLambdaS4S0800000_22.l2).element = AFLambdaS320S0000000_22.get$arr$(646);
        ((Ref.ObjectRef) aLambdaS4S0800000_22.l1).element = AFLambdaS320S0000000_22.get$arr$(647);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0800000_22 aLambdaS4S0800000_22) {
        C949440ahn c949440ahnInvoke = RelaxFrameworkKt.LJIJJLI.invoke();
        c949440ahnInvoke.LJIJ(ElementAttribute.Src, (Function0) aLambdaS4S0800000_22.l0);
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIII(36));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(36));
        c947920afL.LJII(RelaxFrameworkKt.LJJIII(36));
        c947920afL.LJIJI(RelaxFrameworkKt.LJJIII(8));
        c949440ahnInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949440ahnInvoke.LJIILIIL((Function1) aLambdaS4S0800000_22.l4);
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.JustifyContent, JustifyContent.Center.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Column.getValue());
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(10);
        c947820afB.LIZJ(10);
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL2.LJIILL(RelaxFrameworkKt.LJJIFFI(100));
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947820afB, c947920afL2));
        c949120ahHInvoke.LJIIIZ(new ALambdaS11S0600000_22((Function0) aLambdaS4S0800000_22.l3, (Function0<String>) aLambdaS4S0800000_22.l6, (Function0<Boolean>) aLambdaS4S0800000_22.l5, (Function0<Boolean>) aLambdaS4S0800000_22.l1, (Function0<String>) aLambdaS4S0800000_22.l2, (Function0<String>) aLambdaS4S0800000_22.l7, (Function0<String>) 3));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949440ahnInvoke, c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS4S0800000_22 aLambdaS4S0800000_22) {
        Function2<C947420aeX, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsDynamicCompKt.LIZ;
        Function0 function0 = (Function0) aLambdaS4S0800000_22.l7;
        Function0 function02 = (Function0) aLambdaS4S0800000_22.l5;
        InterfaceC947270aeI interfaceC947270aeI = ((C947190aeA) aLambdaS4S0800000_22.l6).LIZJ;
        Function1 function1 = (Function1) aLambdaS4S0800000_22.l3;
        Function1 function12 = (Function1) aLambdaS4S0800000_22.l4;
        Function1 function13 = (Function1) aLambdaS4S0800000_22.l1;
        Function1 function14 = (Function1) aLambdaS4S0800000_22.l2;
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c947820afB, c947920afL);
        ((C947190aeA) aLambdaS4S0800000_22.l6).LIZ.getRoomInfo().getRoomId();
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(function2, new C947420aeX(function0, function02, interfaceC947270aeI, function1, function12, function13, function14, arrayListLJIIJJI, new WeakReference(((C947190aeA) aLambdaS4S0800000_22.l6).LIZLLL), new ALambdaS903S0100000_19((Ref.ObjectRef) aLambdaS4S0800000_22.l0, 72), ((C947190aeA) aLambdaS4S0800000_22.l6).LJ), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS4S0800000_22 r9) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS4S0800000_22.invoke$7(kotlin.jvm.internal.ALambdaS4S0800000_22):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0800000_22(C948600agR c948600agR, C948600agR c948600agR2, Function0<Boolean> function0, Function0<Boolean> function02, Function0<Double> function03, Function0<Boolean> function04, Function0<? extends ArrayList<C948760agh>> function05, Function0<Double> function06, Function0<? extends ArrayList<HTSLiveHistoryPrecipitationDetail>> function07) {
        super(0);
        this.$t = function07;
        this.l5 = c948600agR;
        this.l7 = c948600agR2;
        this.l4 = function0;
        this.l1 = function02;
        this.l0 = function03;
        this.l6 = function04;
        this.l3 = function05;
        this.l2 = function06;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0800000_22(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, WeakReference<C947180ae9> weakReference, Ref.DoubleRef doubleRef, Function0<Unit> function0, Function0<Unit> function02, Ref.ObjectRef<Object> objectRef, Ref.ObjectRef<Function0<Unit>> objectRef2, Ref.ObjectRef<Function0<Unit>> objectRef3) {
        super(0);
        this.$t = objectRef3;
        this.l0 = booleanRef;
        this.l3 = booleanRef2;
        this.l4 = weakReference;
        this.l6 = doubleRef;
        this.l5 = function0;
        this.l7 = function02;
        this.l1 = objectRef;
        this.l2 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0800000_22(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, WeakReference<C949280ahX> weakReference, Function3<? super String, ? super Long, ? super String, Promise<HTSLiveLiveDynamicDetailsForAnchorData>> function3, Ref.LongRef longRef, Ref.ObjectRef<String> objectRef, Function0<HTSLivePaidLiveContainer> function0, Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit> function1, Ref.BooleanRef booleanRef3) {
        super(0);
        this.$t = booleanRef3;
        this.l5 = booleanRef;
        this.l7 = booleanRef2;
        this.l0 = weakReference;
        this.l4 = function3;
        this.l1 = longRef;
        this.l2 = objectRef;
        this.l6 = function0;
        this.l3 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0800000_22(Function0 function0, Function0<String> function02, Function1<? super TapEvent, Unit> function1, Function0<String> function03, Function0<Boolean> function04, Function0<Boolean> function05, Function0<String> function06, Function0<String> function07, Function0<String> function08) {
        super(0);
        this.$t = function08;
        this.l0 = function0;
        this.l4 = function02;
        this.l3 = function1;
        this.l6 = function03;
        this.l5 = function04;
        this.l1 = function05;
        this.l2 = function06;
        this.l7 = function07;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0800000_22(Function0 function0, Function0<Boolean> function02, Function0<LiveEndInfo> function03, C947190aeA c947190aeA, Function1<? super Boolean, Unit> function1, Function1<? super String, Unit> function12, Function1<? super ArrayList<String>, Unit> function13, Function1<? super Map<String, String>, Unit> function14, Ref.ObjectRef<InterfaceC774630UKc> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l7 = function0;
        this.l5 = function02;
        this.l6 = function03;
        this.l3 = c947190aeA;
        this.l4 = function1;
        this.l1 = function12;
        this.l2 = function13;
        this.l0 = function14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0800000_22(Function0 function0, Function0<Boolean> function02, InterfaceC949680aiB interfaceC949680aiB, Function0<LiveEndInfo> function03, Function0<C0B27> function04, C947190aeA c947190aeA, Function0<Unit> function05, Function1<? super String, Unit> function1, Ref.ObjectRef<InterfaceC774630UKc> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l4 = function0;
        this.l6 = function02;
        this.l2 = interfaceC949680aiB;
        this.l7 = function03;
        this.l3 = function04;
        this.l0 = c947190aeA;
        this.l1 = function05;
        this.l5 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0800000_22(Function0 function0, Function0<Boolean> function02, C947520aeh c947520aeh, Function1<Object, Unit> function1, Function1<Object, Unit> function12, C947450aea c947450aea, Ref.ObjectRef<InterfaceC774630UKc> objectRef, Function0<Unit> function03, Function1<? super Boolean, Unit> function13) {
        super(0);
        this.$t = function13;
        this.l4 = function0;
        this.l6 = function02;
        this.l1 = c947520aeh;
        this.l0 = function1;
        this.l5 = function12;
        this.l2 = c947450aea;
        this.l3 = objectRef;
        this.l7 = function03;
    }
}
