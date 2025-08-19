package kotlin.jvm.internal;

import X.C947730af2;
import X.C947820afB;
import X.C947920afL;
import X.C948390ag6;
import X.C948530agK;
import X.C948540agL;
import X.C948600agR;
import X.C948740agf;
import X.C948900agv;
import X.C948920agx;
import X.C949120ahH;
import X.C949210ahQ;
import X.C949280ahX;
import X.InterfaceC948340ag1;
import X.InterfaceC948580agP;
import com.bytedance.android.dynamic.LiveDynamicPageFetchType;
import com.bytedance.android.dynamic.RequestKt;
import com.bytedance.android.dynamic.TabItemKey;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.relax.relaxframework.AlignItems;
import com.relax.relaxframework.ElementAttribute;
import com.relax.relaxframework.FlexAlignType;
import com.relax.relaxframework.FlexDirection;
import com.relax.relaxframework.LinearCrossGravity;
import com.relax.relaxframework.LinearGravity;
import com.relax.relaxframework.LinearOrientation;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.TapEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS24S0410000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS24S0410000_22 aLambdaS24S0410000_22) {
        final Function0 function0 = (Function0) aLambdaS24S0410000_22.l1;
        final Function0 function02 = (Function0) aLambdaS24S0410000_22.l2;
        final Function0 function03 = (Function0) aLambdaS24S0410000_22.l3;
        final boolean z = aLambdaS24S0410000_22.z4;
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new Function0<Boolean>() { // from class: com.bytedance.android.dynamic.ComponentsHistoryCardIndexKt$HistoryCard$1$2$1$2$1$switch__1$1$match__1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z2;
                if (!function0.invoke().booleanValue() && !function02.invoke().booleanValue() && function03.invoke().booleanValue() && z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            }
        }), new ALambdaS853S0100000_22((Function1) aLambdaS24S0410000_22.l0, (Function1<? super Long, Unit>) 128)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS24S0410000_22 aLambdaS24S0410000_22) {
        InterfaceC948340ag1 interfaceC948340ag1 = ((C949280ahX) aLambdaS24S0410000_22.l1).LIZIZ;
        if (interfaceC948340ag1 != null) {
            Intrinsics.checkNotNull(interfaceC948340ag1);
            interfaceC948340ag1.LIZ(new ALambdaS25S0310000_22(aLambdaS24S0410000_22.z4, (boolean) aLambdaS24S0410000_22.l2, (Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit>) aLambdaS24S0410000_22.l0, (Function0<HTSLivePaidLiveContainer>) aLambdaS24S0410000_22.l3, (Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit>) 3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S0410000_22 aLambdaS24S0410000_22) {
        C948540agL c948540agL;
        C948530agK c948530agKLIZ;
        Boolean boolLJ;
        String str;
        if (!((Ref.BooleanRef) aLambdaS24S0410000_22.l3).element && ((Function0) aLambdaS24S0410000_22.l0).invoke() != null && (c948540agL = (C948540agL) ((Function0) aLambdaS24S0410000_22.l0).invoke()) != null && (c948530agKLIZ = c948540agL.LIZ()) != null && (boolLJ = c948530agKLIZ.LJ()) != null && boolLJ.booleanValue()) {
            ((Ref.BooleanRef) aLambdaS24S0410000_22.l3).element = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (aLambdaS24S0410000_22.z4) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_anchor", str);
            linkedHashMap.put("discussion_volume", ((Function0) aLambdaS24S0410000_22.l1).invoke());
            UtilsReportKt.LIZIZ("livesdk_live_trend_discussion_volume_show", linkedHashMap, (InterfaceC948580agP) aLambdaS24S0410000_22.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S0410000_22 aLambdaS24S0410000_22) {
        String strLIZIZ;
        String strLIZIZ2;
        String enterFromMerge;
        String enterMethod;
        if (!aLambdaS24S0410000_22.z4) {
            InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS24S0410000_22.l2;
            String source = null;
            if (interfaceC948580agP != null && interfaceC948580agP.LIZIZ() != null) {
                InterfaceC948580agP interfaceC948580agP2 = (InterfaceC948580agP) aLambdaS24S0410000_22.l2;
                if (interfaceC948580agP2 != null) {
                    strLIZIZ = interfaceC948580agP2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                String str = "";
                if (!Intrinsics.areEqual(strLIZIZ, "")) {
                    InterfaceC948580agP interfaceC948580agP3 = (InterfaceC948580agP) aLambdaS24S0410000_22.l2;
                    if (interfaceC948580agP3 == null || (strLIZIZ2 = interfaceC948580agP3.LIZIZ()) == null) {
                        strLIZIZ2 = "";
                    }
                    InterfaceC948580agP interfaceC948580agP4 = (InterfaceC948580agP) aLambdaS24S0410000_22.l2;
                    if (interfaceC948580agP4 == null || (enterFromMerge = interfaceC948580agP4.getEnterFromMerge()) == null) {
                        enterFromMerge = "";
                    }
                    InterfaceC948580agP interfaceC948580agP5 = (InterfaceC948580agP) aLambdaS24S0410000_22.l2;
                    if (interfaceC948580agP5 != null && (enterMethod = interfaceC948580agP5.getEnterMethod()) != null) {
                        str = enterMethod;
                    }
                    InterfaceC948580agP interfaceC948580agP6 = (InterfaceC948580agP) aLambdaS24S0410000_22.l2;
                    if (interfaceC948580agP6 != null) {
                        source = interfaceC948580agP6.getSource();
                    }
                    RequestKt.LIZJ(strLIZIZ2, enterFromMerge, str, source, new ALambdaS141S0400000_22((Function0) aLambdaS24S0410000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAudienceData>) aLambdaS24S0410000_22.l2, (InterfaceC948580agP) aLambdaS24S0410000_22.l3, (Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit>) aLambdaS24S0410000_22.l0, (Function0<? extends ArrayList<C948740agf>>) 3));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S0410000_22 aLambdaS24S0410000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Row.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, FlexAlignType.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949120ahHInvoke.LJIIIZ(new ALambdaS141S0400000_22((Function1) aLambdaS24S0410000_22.l1, (Function1<? super TapEvent, Unit>) aLambdaS24S0410000_22.l2, (C947730af2) aLambdaS24S0410000_22.l0, (Function0<Boolean>) aLambdaS24S0410000_22.l3, (WeakReference<C947730af2>) 4));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS135S0110000_22(aLambdaS24S0410000_22.z4, (C947730af2) aLambdaS24S0410000_22.l2, 1)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS24S0410000_22 aLambdaS24S0410000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Row.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJJIIJ(RelaxFrameworkKt.LJJIII(16));
        c947920afL.LJJIIZ(RelaxFrameworkKt.LJJIII(16));
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949120ahHInvoke.LJIIIZ(new ALambdaS24S0410000_22((C948600agR) aLambdaS24S0410000_22.l1, (C948600agR) aLambdaS24S0410000_22.l2, (Function0<? extends TabItemKey>) aLambdaS24S0410000_22.l0, (Function1<? super C948390ag6, Unit>) aLambdaS24S0410000_22.z4, (boolean) aLambdaS24S0410000_22.l3, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 5));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS24S0410000_22 aLambdaS24S0410000_22) {
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearOrientation, LinearOrientation.Horizontal.getValue());
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearCrossGravity, LinearCrossGravity.Center.getValue());
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearGravity, LinearGravity.Left.getValue());
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZJ(1);
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIFFI(100));
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947820afB, c947920afL));
        c948900agvInvoke.LJIIIZ(new ALambdaS296S0300000_22((C948600agR) aLambdaS24S0410000_22.l1, (C948600agR) aLambdaS24S0410000_22.l2, (Function0<? extends TabItemKey>) aLambdaS24S0410000_22.l0, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 31));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c948900agvInvoke, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS83S0210000_22(aLambdaS24S0410000_22.z4, (boolean) aLambdaS24S0410000_22.l2, (Function0<? extends TabItemKey>) aLambdaS24S0410000_22.l3, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 22)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S0410000_22(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function0<C948540agL> function0, boolean z, Function0<String> function02, InterfaceC948580agP interfaceC948580agP) {
        super(0);
        this.$t = interfaceC948580agP;
        this.l3 = booleanRef;
        this.l0 = booleanRef2;
        this.z4 = function0;
        this.l1 = z;
        this.l2 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S0410000_22(Function0 function0, Function0<Boolean> function02, Function0<Boolean> function03, Function0<Boolean> function04, boolean z, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = function0;
        this.l2 = function02;
        this.l3 = function03;
        this.z4 = function04;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S0410000_22(C948600agR c948600agR, C948600agR c948600agR2, Function0<? extends TabItemKey> function0, Function1<? super C948390ag6, Unit> function1, boolean z, Function1<? super Function1<? super Boolean, Boolean>, Unit> function12) {
        super(0);
        this.$t = function12;
        this.l1 = c948600agR;
        this.l2 = c948600agR2;
        this.l0 = function0;
        this.z4 = function1;
        this.l3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S0410000_22(Function1 function1, Function1<? super TapEvent, Unit> function12, C947730af2 c947730af2, Function0<Boolean> function0, WeakReference<C947730af2> weakReference, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = c947730af2;
        this.l3 = function0;
        this.z4 = weakReference;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S0410000_22(C949280ahX c949280ahX, C949280ahX c949280ahX2, boolean z, Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit> function2, Function0<HTSLivePaidLiveContainer> function0, Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = c949280ahX;
        this.z4 = c949280ahX2;
        this.l2 = z;
        this.l0 = function2;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S0410000_22(boolean z, boolean z2, InterfaceC948580agP interfaceC948580agP, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function0, Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit> function2, Function0<? extends ArrayList<C948740agf>> function02) {
        super(0);
        this.$t = function02;
        this.z4 = z;
        this.l2 = z2;
        this.l1 = interfaceC948580agP;
        this.l3 = function0;
        this.l0 = function2;
    }
}
