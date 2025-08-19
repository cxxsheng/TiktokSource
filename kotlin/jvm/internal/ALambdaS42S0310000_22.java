package kotlin.jvm.internal;

import X.C947180ae9;
import X.C947190aeA;
import X.C947290aeK;
import X.C947630aes;
import X.C948440agB;
import X.C948700agb;
import X.C948740agf;
import X.C948920agx;
import X.C949190ahO;
import X.C949210ahQ;
import X.C949300ahZ;
import X.InterfaceC948580agP;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.relax.relaxframework.RelaxFrameworkKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS42S0310000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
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
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS42S0310000_22 aLambdaS42S0310000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS42S0310000_22(aLambdaS42S0310000_22.z3, (boolean) aLambdaS42S0310000_22.l1, (Function0<? extends ArrayList<C948740agf>>) aLambdaS42S0310000_22.l2, (Function1<? super C948740agf, Unit>) aLambdaS42S0310000_22.l0, (Function0<? extends ArrayList<C948740agf>>) 1)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS42S0310000_22 aLambdaS42S0310000_22) {
        if (((C947290aeK) aLambdaS42S0310000_22.l2).LIZJ.invoke() != null) {
            ((Function0) aLambdaS42S0310000_22.l0).invoke();
            if (!aLambdaS42S0310000_22.z3) {
                ((Function0) aLambdaS42S0310000_22.l1).invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS42S0310000_22 aLambdaS42S0310000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS42S0310000_22.l0, new ALambdaS83S0210000_22((Function0) aLambdaS42S0310000_22.l1, (Function0<String>) aLambdaS42S0310000_22.z3, (boolean) aLambdaS42S0310000_22.l2, (C947630aes) 28)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS42S0310000_22 aLambdaS42S0310000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIJ(new ALambdaS296S0300000_22((C947180ae9) aLambdaS42S0310000_22.l1, (C947180ae9) aLambdaS42S0310000_22.l2, (C947190aeA) aLambdaS42S0310000_22.l0, (Function0<Unit>) 60), !aLambdaS42S0310000_22.z3));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS42S0310000_22 aLambdaS42S0310000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIJ(new ALambdaS296S0300000_22((C947180ae9) aLambdaS42S0310000_22.l1, (C947180ae9) aLambdaS42S0310000_22.l2, (C947190aeA) aLambdaS42S0310000_22.l0, (Function0<Unit>) 62), aLambdaS42S0310000_22.z3));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S0310000_22 aLambdaS42S0310000_22) {
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData;
        String anchorId;
        if (!((Ref.BooleanRef) aLambdaS42S0310000_22.l2).element && ((Function0) aLambdaS42S0310000_22.l0).invoke() != null && aLambdaS42S0310000_22.z3 && (hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS42S0310000_22.l0).invoke()) != null && hTSLiveLiveDynamicDetailsForAnchorData.getAnchorColumn() != null) {
            ((Ref.BooleanRef) aLambdaS42S0310000_22.l2).element = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS42S0310000_22.l1;
            if (interfaceC948580agP == null || (anchorId = interfaceC948580agP.getAnchorId()) == null) {
                anchorId = "";
            }
            linkedHashMap.put("anchor_id", anchorId);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("eventName", "livesdk_personal_column_anchor_entrance_show"), TuplesKt.to("params", linkedHashMap));
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            C949300ahZ.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf), AFLambdaS356S0000000_4.get$arr$(13));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S0310000_22 aLambdaS42S0310000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS63S0010000_22(aLambdaS42S0310000_22.z3, 0)), new ALambdaS547S0200000_22((Function0) aLambdaS42S0310000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS42S0310000_22.l2, (Function1<? super Long, Unit>) 14)), RelaxFrameworkKt.LJIJ(new ALambdaS547S0200000_22((Function0) aLambdaS42S0310000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS42S0310000_22.l2, (Function1<? super Long, Unit>) 15), aLambdaS42S0310000_22.z3));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS42S0310000_22 aLambdaS42S0310000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS42S0310000_22.l2, AFLambdaS320S0000000_22.get$arr$(75)), RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS835S0100000_4((Function0) aLambdaS42S0310000_22.l0, (Function0<? extends JSONObject>) 8)), new ALambdaS135S0110000_22((Function0) aLambdaS42S0310000_22.l1, (Function0<Boolean>) aLambdaS42S0310000_22.z3, true)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS42S0310000_22 aLambdaS42S0310000_22) {
        String enterFromMerge;
        String enterMethod;
        String anchorId;
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS42S0310000_22.l0;
        String str = "";
        if (interfaceC948580agP == null || (enterFromMerge = interfaceC948580agP.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        linkedHashMap.put("enter_from_merge", enterFromMerge);
        InterfaceC948580agP interfaceC948580agP2 = (InterfaceC948580agP) aLambdaS42S0310000_22.l0;
        if (interfaceC948580agP2 == null || (enterMethod = interfaceC948580agP2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        linkedHashMap.put("enter_method", enterMethod);
        InterfaceC948580agP interfaceC948580agP3 = (InterfaceC948580agP) aLambdaS42S0310000_22.l0;
        if (interfaceC948580agP3 == null || (anchorId = interfaceC948580agP3.getAnchorId()) == null) {
            anchorId = "";
        }
        linkedHashMap.put("anchor_id", anchorId);
        boolean z = aLambdaS42S0310000_22.z3;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_anchor", obj);
        String strLJIILIIL = ((C949190ahO) aLambdaS42S0310000_22.l2).LIZ.LJIILIIL();
        if (strLJIILIIL == null) {
            strLJIILIIL = "";
        }
        linkedHashMap.put("ticket_id", strLJIILIIL);
        String strLJIIZILJ = ((C949190ahO) aLambdaS42S0310000_22.l2).LIZ.LJIIZILJ();
        if (strLJIIZILJ != null) {
            str = strLJIIZILJ;
        }
        linkedHashMap.put("ticket_name", str);
        Long lLJIIIIZZ = ((C949190ahO) aLambdaS42S0310000_22.l2).LIZ.LJIIIIZZ();
        if (lLJIIIIZZ == null || lLJIIIIZZ.longValue() != 0 || ((Boolean) ((Function0) aLambdaS42S0310000_22.l1).invoke()).booleanValue()) {
            str2 = "0";
        }
        linkedHashMap.put("is_able_click", str2);
        UtilsReportKt.LIZ("livesdk_paidlive_reserve_show", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS42S0310000_22 aLambdaS42S0310000_22) {
        Long lLJI;
        String str;
        long jLongValue;
        if (!aLambdaS42S0310000_22.z3) {
            lLJI = ((C948440agB) aLambdaS42S0310000_22.l1).LIZJ.invoke().LIZIZ();
        } else {
            lLJI = ((C948440agB) aLambdaS42S0310000_22.l1).LIZJ.invoke().LJI();
        }
        if (((Boolean) ((Function0) aLambdaS42S0310000_22.l2).invoke()).booleanValue() && ((Number) ((Function0) aLambdaS42S0310000_22.l0).invoke()).intValue() == 1) {
            if (lLJI != null) {
                jLongValue = lLJI.longValue();
            } else {
                jLongValue = 0;
            }
            return C948700agb.LIZ(jLongValue, 2L);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C948700agb.LIZ(((Number) ((Function0) aLambdaS42S0310000_22.l0).invoke()).intValue(), 1L));
        if (((Boolean) ((Function0) aLambdaS42S0310000_22.l2).invoke()).booleanValue()) {
            str = "个视频";
        } else {
            str = "个片段";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S0310000_22(boolean z, boolean z2, Function0<? extends ArrayList<C948740agf>> function0, Function1<? super C948740agf, Unit> function1, Function0<? extends ArrayList<C948740agf>> function02) {
        super(0);
        this.$t = function02;
        this.z3 = z;
        this.l1 = z2;
        this.l2 = function0;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S0310000_22(boolean z, boolean z2, C947180ae9 c947180ae9, C947190aeA c947190aeA, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.z3 = z;
        this.l1 = z2;
        this.l2 = c947180ae9;
        this.l0 = c947190aeA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S0310000_22(boolean z, boolean z2, C948440agB c948440agB, Function0<Boolean> function0, Function0<Integer> function02) {
        super(0);
        this.$t = function02;
        this.z3 = z;
        this.l1 = z2;
        this.l2 = c948440agB;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S0310000_22(InterfaceC948580agP interfaceC948580agP, InterfaceC948580agP interfaceC948580agP2, boolean z, C949190ahO c949190ahO, Function0<Boolean> function0) {
        super(0);
        this.$t = function0;
        this.l0 = interfaceC948580agP;
        this.z3 = interfaceC948580agP2;
        this.l2 = z;
        this.l1 = c949190ahO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S0310000_22(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function0, boolean z, InterfaceC948580agP interfaceC948580agP) {
        super(0);
        this.$t = interfaceC948580agP;
        this.l2 = booleanRef;
        this.l0 = booleanRef2;
        this.z3 = function0;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S0310000_22(Function0 function0, Function0<Boolean> function02, Function0<String> function03, boolean z, C947630aes c947630aes) {
        super(0);
        this.$t = c947630aes;
        this.l0 = function0;
        this.l1 = function02;
        this.z3 = function03;
        this.l2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S0310000_22(Function0 function0, Function0<Boolean> function02, Function0<Boolean> function03, Function0<Boolean> function04, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l2 = function0;
        this.l0 = function02;
        this.l1 = function03;
        this.z3 = function04;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S0310000_22(C947290aeK c947290aeK, C947290aeK c947290aeK2, Function0<Unit> function0, boolean z, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l2 = c947290aeK;
        this.l0 = c947290aeK2;
        this.z3 = function0;
        this.l1 = z;
    }
}
