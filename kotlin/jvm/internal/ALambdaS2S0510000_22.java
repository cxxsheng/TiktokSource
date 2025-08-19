package kotlin.jvm.internal;

import X.C947740af3;
import X.C947920afL;
import X.C948320afz;
import X.C948440agB;
import X.C948740agf;
import X.C948900agv;
import X.C948920agx;
import X.C949120ahH;
import X.C949210ahQ;
import X.C949300ahZ;
import X.InterfaceC500170Jci;
import X.InterfaceC948580agP;
import X.InterfaceC949680aiB;
import com.bytedance.android.dynamic.ComponentsImageViewLiveImageViewKt;
import com.bytedance.android.dynamic.ComponentsVideoCardIndexKt;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.dynamic.VIDEO_TYPE;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.user.ProfileTagContent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.relax.relaxframework.AlignItems;
import com.relax.relaxframework.ElementAttribute;
import com.relax.relaxframework.FlexAlignType;
import com.relax.relaxframework.FlexDirection;
import com.relax.relaxframework.JustifyContent;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RxTextImpl;
import com.relax.relaxframework.TapEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS2S0510000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public boolean z5;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S0510000_22 aLambdaS2S0510000_22) {
        String str;
        if (!((Ref.BooleanRef) aLambdaS2S0510000_22.l4).element && ((Function0) aLambdaS2S0510000_22.l1).invoke() != null && ((Function0) aLambdaS2S0510000_22.l0).invoke() != null) {
            ((Ref.BooleanRef) aLambdaS2S0510000_22.l4).element = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (aLambdaS2S0510000_22.z5) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_anchor", str);
            linkedHashMap.put("discussion_volume", ((Function0) aLambdaS2S0510000_22.l2).invoke());
            UtilsReportKt.LIZIZ("livesdk_live_trend_page_share_show", linkedHashMap, (InterfaceC948580agP) aLambdaS2S0510000_22.l3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS2S0510000_22 aLambdaS2S0510000_22) {
        InterfaceC500170Jci interfaceC500170JciLJIIL = RelaxFrameworkKt.LJIIL(ComponentsImageViewLiveImageViewKt.LIZ, new C948320afz("", new ALambdaS83S0210000_22((Function0) aLambdaS2S0510000_22.l4, (Function0<Integer>) aLambdaS2S0510000_22.l2, (Function0<Integer>) aLambdaS2S0510000_22.z5, true), (ArrayList) aLambdaS2S0510000_22.l0, null, null, null, null, 1016), null);
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        rxTextImplInvoke.LJIJI((ArrayList) aLambdaS2S0510000_22.l1);
        rxTextImplInvoke.LJJIFFI(RelaxFrameworkKt.LJIIJJI(new ALambdaS42S0310000_22(aLambdaS2S0510000_22.z5, (boolean) aLambdaS2S0510000_22.l3, (C948440agB) aLambdaS2S0510000_22.l4, (Function0<Boolean>) aLambdaS2S0510000_22.l2, (Function0<Integer>) 5)));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(interfaceC500170JciLJIIL, rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0510000_22 aLambdaS2S0510000_22) {
        String str;
        String strRelease;
        List<ITextPiece> pieces;
        if (!((Ref.BooleanRef) aLambdaS2S0510000_22.l4).element && ((Function0) aLambdaS2S0510000_22.l0).invoke() != null && C948920agx.LJ((ArrayList) ((Function0) aLambdaS2S0510000_22.l1).invoke()) > 0) {
            ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(new String[0]);
            Iterator it = ((Iterable) ((Function0) aLambdaS2S0510000_22.l1).invoke()).iterator();
            while (it.hasNext()) {
                IText iText = ((ProfileTagContent) it.next()).tagContent;
                if (iText == null || (pieces = iText.getPieces()) == null) {
                    strRelease = "";
                } else {
                    strRelease = "";
                    for (ITextPiece iTextPiece : pieces) {
                        if (iTextPiece.getType() == 1) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strRelease);
                            sb.append(iTextPiece.getStringValue());
                            strRelease = StringBuilderCache.release(sb);
                        }
                    }
                }
                if (!Intrinsics.areEqual(strRelease, "")) {
                    C948920agx.LJIIJ(strRelease, arrayListLJIIJJI);
                }
            }
            if (C948920agx.LJ(arrayListLJIIJJI) > 0) {
                ((Ref.BooleanRef) aLambdaS2S0510000_22.l4).element = true;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (aLambdaS2S0510000_22.z5) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("is_anchor", str);
                linkedHashMap.put("discussion_volume", ((Function0) aLambdaS2S0510000_22.l2).invoke());
                linkedHashMap.put("tab_name", C948920agx.LJI("|", arrayListLJIIJJI));
                UtilsReportKt.LIZIZ("livesdk_live_trend_Vicon_show", linkedHashMap, (InterfaceC948580agP) aLambdaS2S0510000_22.l3);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0510000_22 aLambdaS2S0510000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Row.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, FlexAlignType.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949120ahHInvoke.LJIIIZ(new ALambdaS141S0400000_22((C948740agf) aLambdaS2S0510000_22.l1, (C948740agf) aLambdaS2S0510000_22.l0, (Function0<Boolean>) aLambdaS2S0510000_22.l3, (C947740af3) aLambdaS2S0510000_22.l4, (WeakReference<C947740af3>) 2));
        Function2<C949210ahQ, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = RelaxFrameworkKt.LJII;
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke, RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS853S0100000_22((C948740agf) aLambdaS2S0510000_22.l1, 38)), RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS853S0100000_22((C948740agf) aLambdaS2S0510000_22.l1, 45)), RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS547S0200000_22((C948740agf) aLambdaS2S0510000_22.l1, (C948740agf) aLambdaS2S0510000_22.l2, (Function1<? super TapEvent, Unit>) 13)), RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS135S0110000_22(aLambdaS2S0510000_22.z5, (C948740agf) aLambdaS2S0510000_22.l1, 0)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S0510000_22 aLambdaS2S0510000_22) {
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        c948900agvInvoke.LJIIIZ(new ALambdaS42S0310000_22(aLambdaS2S0510000_22.z5, (boolean) aLambdaS2S0510000_22.l1, (Function0<? extends ArrayList<C948740agf>>) aLambdaS2S0510000_22.l4, (Function1<? super C948740agf, Unit>) aLambdaS2S0510000_22.l0, (Function0<? extends ArrayList<C948740agf>>) 2));
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Row.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.JustifyContent, JustifyContent.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJIILLIIL(RelaxFrameworkKt.LJJIII(12));
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949120ahHInvoke.LJIILIIL(new ALambdaS906S0100000_22((Function0) aLambdaS2S0510000_22.l2, (Function0<Unit>) 6));
        c949120ahHInvoke.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(13));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c948900agvInvoke, c949120ahHInvoke, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS853S0100000_22((Function0) aLambdaS2S0510000_22.l3, (Function0<Boolean>) 51)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S0510000_22 aLambdaS2S0510000_22) {
        int i;
        String strLJIIIIZZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("video_type", ComponentsVideoCardIndexKt.LIZ((Long) ((Function0) aLambdaS2S0510000_22.l4).invoke()));
        linkedHashMap.put("is_published", Integer.valueOf(((Boolean) ((Function0) aLambdaS2S0510000_22.l2).invoke()).booleanValue() ? 1 : 0));
        linkedHashMap.put("condensed_video_cnt", ((Function0) aLambdaS2S0510000_22.l0).invoke());
        String str = "";
        linkedHashMap.put("anchor_id", "");
        linkedHashMap.put("root_id", ((Function0) aLambdaS2S0510000_22.l3).invoke());
        linkedHashMap.put("is_anchor", Integer.valueOf(aLambdaS2S0510000_22.z5 ? 1 : 0));
        Long l = (Long) ((Function0) aLambdaS2S0510000_22.l4).invoke();
        VIDEO_TYPE video_type = VIDEO_TYPE.VS_VIDEO;
        long value = video_type.getValue();
        if (l != null && l.longValue() == value) {
            i = 1;
        } else {
            i = 0;
        }
        linkedHashMap.put("is_vs", Integer.valueOf(i));
        Long l2 = (Long) ((Function0) aLambdaS2S0510000_22.l4).invoke();
        long value2 = video_type.getValue();
        if (l2 != null && l2.longValue() == value2 && (strLJIIIIZZ = ((C948440agB) aLambdaS2S0510000_22.l1).LIZJ.invoke().LJIIIIZZ()) != null) {
            str = strLJIIIIZZ;
        }
        linkedHashMap.put("vs_episode_id", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("eventName", "livesdk_live_history_videocard_show"), TuplesKt.to("params", linkedHashMap));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C949300ahZ.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf), AFLambdaS362S0000000_9.get$arr$(1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0510000_22(boolean z, boolean z2, Function0<? extends ArrayList<C948740agf>> function0, Function1<? super C948740agf, Unit> function1, Function0<? extends ArrayList<C948740agf>> function02, Function0<Unit> function03, Function0<Boolean> function04) {
        super(0);
        this.$t = function04;
        this.z5 = z;
        this.l1 = z2;
        this.l4 = function0;
        this.l0 = function1;
        this.l2 = function02;
        this.l3 = function03;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS2S0510000_22(kotlin.jvm.internal.Ref.BooleanRef r3, kotlin.jvm.internal.Ref.BooleanRef r4, kotlin.jvm.functions.Function0<X.C948540agL> r5, kotlin.jvm.functions.Function0<? extends java.util.ArrayList<com.bytedance.android.live.base.model.user.ProfileTagContent>> r6, boolean r7, kotlin.jvm.functions.Function0<java.lang.String> r8, X.InterfaceC948580agP r9) {
        /*
            r2 = this;
            r2.$t = r9
            if (r9 == 0) goto L16
            r1 = r2
            r1.l4 = r3
            r1.l1 = r4
            r1.l0 = r5
            r1.z5 = r6
            r1.l2 = r7
            r1.l3 = r8
            r0 = 0
        L12:
            r1.<init>(r0)
            return
        L16:
            r1 = r2
            r1.l4 = r3
            r1.l0 = r4
            r1.l1 = r5
            r1.z5 = r6
            r1.l2 = r7
            r1.l3 = r8
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S0510000_22.<init>(kotlin.jvm.internal.Ref$BooleanRef, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function0, X.0agP, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0510000_22(ArrayList arrayList, ArrayList<InterfaceC949680aiB> arrayList2, ArrayList<InterfaceC949680aiB> arrayList3, Function0<Boolean> function0, Function0<Integer> function02, boolean z, C948440agB c948440agB) {
        super(0);
        this.$t = c948440agB;
        this.l0 = arrayList;
        this.l1 = arrayList2;
        this.l4 = arrayList3;
        this.l2 = function0;
        this.z5 = function02;
        this.l3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0510000_22(Function0 function0, Function0<Long> function02, Function0<Boolean> function03, Function0<Integer> function04, Function0<String> function05, boolean z, C948440agB c948440agB) {
        super(0);
        this.$t = c948440agB;
        this.l4 = function0;
        this.l2 = function02;
        this.l0 = function03;
        this.l3 = function04;
        this.z5 = function05;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0510000_22(C948740agf c948740agf, C948740agf c948740agf2, Function0<Boolean> function0, C947740af3 c947740af3, WeakReference<C947740af3> weakReference, Function1<? super TapEvent, Unit> function1, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l1 = c948740agf;
        this.l0 = c948740agf2;
        this.l3 = function0;
        this.l4 = c947740af3;
        this.l2 = weakReference;
        this.z5 = function1;
    }
}
