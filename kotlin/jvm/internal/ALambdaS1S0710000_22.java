package kotlin.jvm.internal;

import X.C947180ae9;
import X.C947190aeA;
import X.C947290aeK;
import X.C947820afB;
import X.C947890afI;
import X.C947920afL;
import X.C948120aff;
import X.C948250afs;
import X.C948470agE;
import X.C948490agG;
import X.C948730age;
import X.C948920agx;
import X.C948980ah3;
import X.C949210ahQ;
import X.C950340ajF;
import X.C950390ajK;
import X.InterfaceC500170Jci;
import X.InterfaceC948580agP;
import X.InterfaceC949680aiB;
import com.bytedance.android.dynamic.ComponentsHistoryCardIndexKt;
import com.bytedance.android.dynamic.model.HTSLiveHistoryPrecipitationDetail;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.endlive.TitleStatus;
import com.relax.relaxframework.CSSModifierProperty;
import com.relax.relaxframework.ModifierEngine;
import com.relax.relaxframework.ModifierValuePattern;
import com.relax.relaxframework.ModifierValue_FontWeight;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RxTextImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS1S0710000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public boolean z7;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0710000_22 aLambdaS1S0710000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI((C947890afI) aLambdaS1S0710000_22.l1, C948980ah3.LIZ(new ALambdaS853S0100000_22((Function0) aLambdaS1S0710000_22.l4, (Function0<Boolean>) 124))));
        rxTextImplInvoke.LJJIFFI(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((C948120aff) aLambdaS1S0710000_22.l6, 125)));
        Function2<C949210ahQ, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = RelaxFrameworkKt.LJII;
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke, RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS141S0400000_22((Function0) aLambdaS1S0710000_22.l3, (Function0<Boolean>) aLambdaS1S0710000_22.l1, (C947890afI) aLambdaS1S0710000_22.l4, (Function0<Boolean>) aLambdaS1S0710000_22.l6, (C948120aff) 14)), RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS24S0410000_22((Function0) aLambdaS1S0710000_22.l2, (Function0<Boolean>) aLambdaS1S0710000_22.l4, (Function0<Boolean>) aLambdaS1S0710000_22.l5, (Function0<Boolean>) aLambdaS1S0710000_22.z7, (boolean) aLambdaS1S0710000_22.l0, (Function1<? super Boolean, Unit>) 3)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0710000_22 aLambdaS1S0710000_22) {
        long jLongValue;
        String anchorId;
        if (!((Boolean) ((Function0) aLambdaS1S0710000_22.l5).invoke()).booleanValue()) {
            try {
                Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS1S0710000_22.l3;
                if (!booleanRef.element) {
                    booleanRef.element = true;
                    Long foldMaxTime = ((C948120aff) aLambdaS1S0710000_22.l6).LIZIZ.invoke().getFoldMaxTime();
                    long jLongValue2 = 0;
                    if (foldMaxTime != null) {
                        jLongValue = foldMaxTime.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Long startTime = ((C948120aff) aLambdaS1S0710000_22.l6).LIZIZ.invoke().getStartTime();
                    if (startTime != null) {
                        jLongValue2 = startTime.longValue();
                    }
                    InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS1S0710000_22.l4;
                    if (interfaceC948580agP == null || (anchorId = interfaceC948580agP.getAnchorId()) == null) {
                        anchorId = "";
                    }
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("max_time", Long.valueOf(jLongValue)), TuplesKt.to("min_time", Long.valueOf(jLongValue2)), TuplesKt.to("anchor_id", anchorId));
                    Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                    C950340ajF.LIZ(new C950390ajK(null, "https://webcast.amemv.com/webcast/moment/fold_history/", "GET", null, TypeIntrinsics.asMutableMap(mapMutableMapOf), null, 8169), new ALambdaS2S0610000_22(aLambdaS1S0710000_22.z7, (boolean) aLambdaS1S0710000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS1S0710000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAudienceData>) aLambdaS1S0710000_22.l4, (InterfaceC948580agP) aLambdaS1S0710000_22.l6, (C948120aff) aLambdaS1S0710000_22.l2, (C948730age) aLambdaS1S0710000_22.l3, (Ref.BooleanRef) 3));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.dy.ComponentsHistoryCardIndexKt$HistoryCard$1$unfoldMore$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                ((Ref.BooleanRef) aLambdaS1S0710000_22.l3).element = false;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0710000_22 aLambdaS1S0710000_22) {
        Function2<C949210ahQ, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = RelaxFrameworkKt.LJII;
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS547S0200000_22((Function0) aLambdaS1S0710000_22.l3, (Function0<Integer>) aLambdaS1S0710000_22.l6, (C948490agG) 49)), RelaxFrameworkKt.LJIIL(ComponentsHistoryCardIndexKt.LIZ, new C948120aff(new ALambdaS296S0300000_22((Function0) aLambdaS1S0710000_22.l3, (Function0<Integer>) aLambdaS1S0710000_22.l6, (C948490agG) aLambdaS1S0710000_22.l5, (Function0<Integer>) 14), (Function0) aLambdaS1S0710000_22.l4), null), RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS83S0210000_22((Function0) aLambdaS1S0710000_22.l3, (Function0<Integer>) aLambdaS1S0710000_22.l5, (Function0<Integer>) aLambdaS1S0710000_22.z7, true)), RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS56S0500000_22((Function0) aLambdaS1S0710000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS1S0710000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAudienceData>) aLambdaS1S0710000_22.l2, (Function0<Boolean>) aLambdaS1S0710000_22.l3, (Function0<Integer>) aLambdaS1S0710000_22.l6, (C948490agG) 7)), RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS547S0200000_22((Function0) aLambdaS1S0710000_22.l3, (Function0<Integer>) aLambdaS1S0710000_22.l6, (C948490agG) 51)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1S0710000_22 aLambdaS1S0710000_22) {
        Function2<C949210ahQ, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = RelaxFrameworkKt.LJII;
        InterfaceC500170Jci interfaceC500170JciLJIIL = RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS42S0310000_22(aLambdaS1S0710000_22.z7, (boolean) aLambdaS1S0710000_22.l3, (C947180ae9) aLambdaS1S0710000_22.l4, (C947190aeA) aLambdaS1S0710000_22.l1, (Function0<Unit>) 8));
        InterfaceC500170Jci interfaceC500170JciLJIIL2 = RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS296S0300000_22((Function0) aLambdaS1S0710000_22.l2, (Function0<Boolean>) aLambdaS1S0710000_22.l5, (Function0<Boolean>) aLambdaS1S0710000_22.l6, (Function0<Boolean>) 61));
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(28));
        c947920afL.LJIL(new C948470agE(0L));
        C948470agE c948470agE = new C948470agE(0L);
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = c947920afL.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.MarginTop.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.PX;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948470agE, modifierValuePattern);
        C947890afI c947890afI = new C947890afI();
        c947890afI.LIZIZ(new C948470agE(4294967295L));
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(20));
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.k500);
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI = C948920agx.LJIIJJI(c947820afB, c947920afL, c947890afI, C948980ah3.LIZ(new ALambdaS853S0100000_22((Function0) aLambdaS1S0710000_22.l6, (Function0<Boolean>) 582)), C948980ah3.LIZ(new ALambdaS853S0100000_22((Function0) aLambdaS1S0710000_22.l6, (Function0<Boolean>) 583)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>");
        rxTextImplInvoke.LJIJI(arrayListLJIIJJI);
        rxTextImplInvoke.LJJIFFI((Function0) aLambdaS1S0710000_22.l0);
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(interfaceC500170JciLJIIL, interfaceC500170JciLJIIL2, rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013f  */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS1S0710000_22 r9) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S0710000_22.invoke$3(kotlin.jvm.internal.ALambdaS1S0710000_22):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0710000_22(Function0 function0, Function0<HTSLiveHistoryPrecipitationDetail> function02, Function0<Integer> function03, C948490agG c948490agG, Function0<Integer> function04, boolean z, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function05, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function06, Function0<Boolean> function07) {
        super(0);
        this.$t = function07;
        this.l4 = function0;
        this.l3 = function02;
        this.l6 = function03;
        this.l5 = c948490agG;
        this.z7 = function04;
        this.l0 = z;
        this.l1 = function05;
        this.l2 = function06;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0710000_22(Function0 function0, Function0<Boolean> function02, Ref.BooleanRef booleanRef, C948120aff c948120aff, InterfaceC948580agP interfaceC948580agP, boolean z, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function03, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function04, C948730age c948730age) {
        super(0);
        this.$t = c948730age;
        this.l5 = function0;
        this.l3 = function02;
        this.l6 = booleanRef;
        this.l4 = c948120aff;
        this.z7 = interfaceC948580agP;
        this.l0 = z;
        this.l1 = function03;
        this.l2 = function04;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0710000_22(Function0 function0, Function0<String> function02, boolean z, C947180ae9 c947180ae9, C947190aeA c947190aeA, Function0<Unit> function03, Function0<? extends ArrayList<String>> function04, Function0<String> function05, Function0<? extends TitleStatus> function06) {
        super(0);
        this.$t = function06;
        this.l0 = function0;
        this.z7 = function02;
        this.l3 = z;
        this.l4 = c947180ae9;
        this.l1 = c947190aeA;
        this.l2 = function03;
        this.l5 = function04;
        this.l6 = function05;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0710000_22(WeakReference weakReference, WeakReference<C947290aeK> weakReference2, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1, Function1<? super Function1<? super String, String>, Unit> function12, Function1<? super Function1<? super Boolean, Boolean>, Unit> function13, boolean z, Function0<Unit> function0, Function1<? super Function1<? super String, String>, Unit> function14, Function1<? super Function1<? super String, String>, Unit> function15) {
        super(0);
        this.$t = function15;
        this.l1 = weakReference;
        this.l6 = weakReference2;
        this.l2 = function1;
        this.l5 = function12;
        this.z7 = function13;
        this.l0 = z;
        this.l3 = function0;
        this.l4 = function14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0710000_22(C947890afI c947890afI, C947890afI c947890afI2, Function0<Boolean> function0, C948120aff c948120aff, Function0<Boolean> function02, Function0<Boolean> function03, Function0<Boolean> function04, boolean z, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = c947890afI;
        this.l4 = c947890afI2;
        this.l6 = function0;
        this.l3 = c948120aff;
        this.l2 = function02;
        this.l5 = function03;
        this.z7 = function04;
        this.l0 = z;
    }
}
