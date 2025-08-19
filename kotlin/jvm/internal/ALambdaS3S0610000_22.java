package kotlin.jvm.internal;

import X.C947920afL;
import X.C948120aff;
import X.C948440agB;
import X.C948510agI;
import X.C948920agx;
import X.C949020ah7;
import X.C949120ahH;
import X.C949160ahL;
import X.C949210ahQ;
import X.InterfaceC500170Jci;
import X.InterfaceC948580agP;
import X.InterfaceC949680aiB;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.relax.relaxframework.AlignItems;
import com.relax.relaxframework.ElementAttribute;
import com.relax.relaxframework.FlexWrap;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.TapEvent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS3S0610000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public boolean z6;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S0610000_22 aLambdaS3S0610000_22) {
        C949020ah7 c949020ah7Invoke = RelaxFrameworkKt.LJJIIZ.invoke();
        c949020ah7Invoke.LJIIIZ(new ALambdaS3S0610000_22((Function2) aLambdaS3S0610000_22.l1, (Function2<? super Long, ? super Long, Object[]>) aLambdaS3S0610000_22.l4, (C948120aff) aLambdaS3S0610000_22.z6, (boolean) aLambdaS3S0610000_22.l0, (Function1<? super TapEvent, Unit>) aLambdaS3S0610000_22.l5, (Function0<? extends ArrayList<C949160ahL>>) aLambdaS3S0610000_22.l3, (Function0<Boolean>) aLambdaS3S0610000_22.l2, (Function0<Boolean>) 1));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949020ah7Invoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S0610000_22 aLambdaS3S0610000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        c949120ahHInvoke.LJIJI((ArrayList) aLambdaS3S0610000_22.l1);
        c949120ahHInvoke.LJIIIZ(new ALambdaS2S0510000_22((ArrayList) aLambdaS3S0610000_22.l0, (ArrayList<InterfaceC949680aiB>) aLambdaS3S0610000_22.l2, (ArrayList<InterfaceC949680aiB>) aLambdaS3S0610000_22.l5, (Function0<Boolean>) aLambdaS3S0610000_22.l3, (Function0<Integer>) aLambdaS3S0610000_22.z6, (boolean) aLambdaS3S0610000_22.l4, (C948440agB) 5));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0610000_22 aLambdaS3S0610000_22) {
        long jLongValue;
        String anchorId;
        String strLIZ;
        if (!((Ref.BooleanRef) aLambdaS3S0610000_22.l5).element && (((Function0) aLambdaS3S0610000_22.l1).invoke() != null || ((Function0) aLambdaS3S0610000_22.l0).invoke() != null)) {
            String str = "";
            if (!((Boolean) ((Function0) aLambdaS3S0610000_22.l3).invoke()).booleanValue() && aLambdaS3S0610000_22.z6) {
                C948510agI chatData = ((C948120aff) aLambdaS3S0610000_22.l4).LIZIZ.invoke().getChatData();
                if (chatData != null) {
                    strLIZ = chatData.LIZ();
                } else {
                    strLIZ = null;
                }
                if (!Intrinsics.areEqual(strLIZ, "")) {
                    ((Ref.BooleanRef) aLambdaS3S0610000_22.l5).element = true;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("enter_from", "live_trend");
                    String roomIdStr = ((C948120aff) aLambdaS3S0610000_22.l4).LIZIZ.invoke().getRoomIdStr();
                    if (roomIdStr == null) {
                        roomIdStr = "";
                    }
                    linkedHashMap.put("room_id", roomIdStr);
                    UtilsReportKt.LIZ("livesdk_comment_feedback_entrance_show", linkedHashMap);
                }
            }
            ((Ref.BooleanRef) aLambdaS3S0610000_22.l5).element = true;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Long foldCount = ((C948120aff) aLambdaS3S0610000_22.l4).LIZIZ.invoke().getFoldCount();
            if (foldCount != null) {
                jLongValue = foldCount.longValue();
            } else {
                jLongValue = 0;
            }
            linkedHashMap2.put("condensed_video_cnt", Long.valueOf(jLongValue));
            InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS3S0610000_22.l2;
            if (interfaceC948580agP != null && (anchorId = interfaceC948580agP.getAnchorId()) != null) {
                str = anchorId;
            }
            linkedHashMap2.put("anchor_id", str);
            linkedHashMap2.put("is_anchor", Integer.valueOf(aLambdaS3S0610000_22.z6 ? 1 : 0));
            UtilsReportKt.LIZ("livesdk_live_history_videocondensed_show", linkedHashMap2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0610000_22 aLambdaS3S0610000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJJLI(RelaxFrameworkKt.LJJIII(300));
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(4));
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI = C948920agx.LJIIJJI(c947920afL);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>");
        c949120ahHInvoke.LJIJI(arrayListLJIIJJI);
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexWrap, FlexWrap.NoWrap.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        c949120ahHInvoke.LJIIIZ(new ALambdaS547S0200000_22((Function2) aLambdaS3S0610000_22.l1, (Function2<? super Long, ? super Long, Object[]>) aLambdaS3S0610000_22.l4, (C948120aff) 41));
        Function2<C949210ahQ, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = RelaxFrameworkKt.LJII;
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(c949120ahHInvoke, RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS83S0210000_22(aLambdaS3S0610000_22.z6, (boolean) aLambdaS3S0610000_22.l4, (C948120aff) aLambdaS3S0610000_22.l0, (Function1<? super TapEvent, Unit>) 7)), RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS141S0400000_22((Function0) aLambdaS3S0610000_22.l5, (Function0<? extends ArrayList<C949160ahL>>) aLambdaS3S0610000_22.l3, (Function0<Boolean>) aLambdaS3S0610000_22.l2, (Function0<Boolean>) aLambdaS3S0610000_22.l4, (C948120aff) 18)));
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S0610000_22(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function0, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function02, Function0<Boolean> function03, boolean z, C948120aff c948120aff, InterfaceC948580agP interfaceC948580agP) {
        super(0);
        this.$t = interfaceC948580agP;
        this.l5 = booleanRef;
        this.l1 = booleanRef2;
        this.l0 = function0;
        this.l3 = function02;
        this.z6 = function03;
        this.l4 = z;
        this.l2 = c948120aff;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S0610000_22(Function2 function2, Function2<? super Long, ? super Long, Object[]> function22, C948120aff c948120aff, boolean z, Function1<? super TapEvent, Unit> function1, Function0<? extends ArrayList<C949160ahL>> function0, Function0<Boolean> function02, Function0<Boolean> function03) {
        super(0);
        this.$t = function03;
        this.l1 = function2;
        this.l4 = function22;
        this.z6 = c948120aff;
        this.l0 = z;
        this.l5 = function1;
        this.l3 = function0;
        this.l2 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S0610000_22(ArrayList arrayList, ArrayList<InterfaceC949680aiB> arrayList2, ArrayList<InterfaceC949680aiB> arrayList3, ArrayList<InterfaceC949680aiB> arrayList4, Function0<Boolean> function0, Function0<Integer> function02, boolean z, C948440agB c948440agB) {
        super(0);
        this.$t = c948440agB;
        this.l1 = arrayList;
        this.l0 = arrayList2;
        this.l2 = arrayList3;
        this.l5 = arrayList4;
        this.l3 = function0;
        this.z6 = function02;
        this.l4 = z;
    }
}
