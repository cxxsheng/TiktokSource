package kotlin.jvm.internal;

import X.C0APH;
import X.C0M4N;
import X.C933160aHX;
import X.C933520aI7;
import X.C947180ae9;
import X.C947290aeK;
import X.C947730af2;
import X.C948590agQ;
import X.C948920agx;
import X.C950340ajF;
import X.C950360ajH;
import X.C950390ajK;
import X.C950530ajY;
import X.C950540ajZ;
import X.InterfaceC947270aeI;
import X.InterfaceC948580agP;
import com.bytedance.android.dynamic.LiveDynamicActivity;
import com.bytedance.android.dynamic.LiveDynamicPageFetchType;
import com.bytedance.android.dynamic.RequestKt;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.announce.RedPacket;
import com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.salamander.endlive.ShowRecommendHeight;
import com.bytedance.salamander.endlive.UrgeState;
import com.relax.relaxframework.LayoutEvent;
import com.relax.relaxframework.TapEvent;
import com.ss.android.ugc.aweme.xtab.newtab.middleware.LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RequestSourceType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS25S0600000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS25S0600000_22 aLambdaS25S0600000_22, Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        T t2 = ((Ref.ObjectRef) aLambdaS25S0600000_22.l0).element;
        Intrinsics.checkNotNull(t2);
        double height = ((LayoutEvent) t2).getDetail().getHeight();
        T t3 = ((Ref.ObjectRef) aLambdaS25S0600000_22.l5).element;
        Intrinsics.checkNotNull(t3);
        final double height2 = height - ((LayoutEvent) t3).getDetail().getHeight();
        double d = 40.0d + dDoubleValue;
        double d2 = (2 * dDoubleValue) + 42.0d;
        ((Function1) aLambdaS25S0600000_22.l1).invoke(new Function1<Double, Double>() { // from class: com.bytedance.salamander.endlive.IndexKt$App$1$handleRecommendHeight$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Double invoke(Double d3) {
                d3.doubleValue();
                return Double.valueOf(height2);
            }
        });
        ((Function1) aLambdaS25S0600000_22.l2).invoke(AFLambdaS377S0000000_19.get$arr$(131));
        if (height2 >= d2 && ((Function0) aLambdaS25S0600000_22.l4).invoke() != ShowRecommendHeight.TwoLine) {
            ((Function1) aLambdaS25S0600000_22.l3).invoke(AFLambdaS380S0000000_22.get$arr$(138));
        } else if (height2 >= d && height2 < d2 && ((Function0) aLambdaS25S0600000_22.l4).invoke() != ShowRecommendHeight.OneLine) {
            ((Function1) aLambdaS25S0600000_22.l3).invoke(AFLambdaS380S0000000_22.get$arr$(139));
        } else if (height2 < d && ((Function0) aLambdaS25S0600000_22.l4).invoke() != ShowRecommendHeight.None) {
            ((Function1) aLambdaS25S0600000_22.l3).invoke(AFLambdaS380S0000000_22.get$arr$(140));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S0600000_22 aLambdaS25S0600000_22, Object obj) {
        String str;
        EndingPageAnchorInfo anchorInfo;
        Room room;
        User owner;
        String idStr;
        Object obj2;
        EndingPageAnchorInfo anchorInfo2;
        TapEvent e = (TapEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r1 = ((WeakReference) aLambdaS25S0600000_22.l3).get();
        objectRef.element = r1;
        if (r1 != 0) {
            if (((Ref.BooleanRef) aLambdaS25S0600000_22.l1).element) {
                str = "已礼物激励，可继续追加送礼";
            } else {
                str = "追加礼物，激励作者直播";
            }
            String str2 = "";
            if (((Ref.BooleanRef) aLambdaS25S0600000_22.l0).element) {
                Intrinsics.checkNotNull(r1);
                C947180ae9 c947180ae9 = ((C947290aeK) r1).LJFF;
                if (c947180ae9 != null) {
                    c947180ae9.LJII("livesdk_update_reward_button_click");
                }
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                InterfaceC947270aeI interfaceC947270aeI = ((C947290aeK) t2).LJI;
                T t3 = objectRef.element;
                Intrinsics.checkNotNull(t3);
                Map mapAsMutableMap = TypeIntrinsics.asMutableMap(((C947290aeK) t3).LJ.getSettings().get("live_finish_urge_live_config"));
                Room room2 = null;
                if (mapAsMutableMap != null) {
                    obj2 = mapAsMutableMap.get("live_finish_urge_live_gift_schema");
                } else {
                    obj2 = null;
                }
                String str3 = (String) obj2;
                if (str3 == null) {
                    str3 = "";
                }
                T t4 = objectRef.element;
                Intrinsics.checkNotNull(t4);
                LiveEndInfo liveEndInfoInvoke = ((C947290aeK) t4).LIZJ.invoke();
                if (liveEndInfoInvoke != null && (anchorInfo2 = liveEndInfoInvoke.getAnchorInfo()) != null) {
                    room2 = anchorInfo2.getRoom();
                }
                ALambdaS547S0200000_22 aLambdaS547S0200000_22 = new ALambdaS547S0200000_22((Ref.BooleanRef) aLambdaS25S0600000_22.l1, (Ref.BooleanRef) objectRef, (Ref.ObjectRef<C947290aeK>) 129);
                T t5 = objectRef.element;
                Intrinsics.checkNotNull(t5);
                interfaceC947270aeI.LJIIL(str3, str, room2, aLambdaS547S0200000_22, ((C947290aeK) t5).LJIIIIZZ);
            } else {
                Intrinsics.checkNotNull(r1);
                ((C947290aeK) r1).LJI.LIZIZ("主播已收到你的想看反馈，追加打赏主播更愿意开播哦");
                Function4 function4 = (Function4) aLambdaS25S0600000_22.l4;
                LiveEndInfo liveEndInfoInvoke2 = ((C947290aeK) aLambdaS25S0600000_22.l2).LIZJ.invoke();
                if (liveEndInfoInvoke2 != null && (anchorInfo = liveEndInfoInvoke2.getAnchorInfo()) != null && (room = anchorInfo.getRoom()) != null && (owner = room.getOwner()) != null && (idStr = owner.getIdStr()) != null) {
                    str2 = idStr;
                }
                function4.invoke(str2, C948920agx.LJIIJJI("live"), "live_end", new ALambdaS296S0300000_22((Ref.BooleanRef) aLambdaS25S0600000_22.l0, (Ref.BooleanRef) aLambdaS25S0600000_22.l5, (Function1<? super Function1<? super UrgeState, ? extends UrgeState>, Unit>) objectRef, (Ref.ObjectRef<C947290aeK>) 53));
                T t6 = objectRef.element;
                Intrinsics.checkNotNull(t6);
                C947180ae9 c947180ae92 = ((C947290aeK) t6).LJFF;
                if (c947180ae92 != null) {
                    c947180ae92.LJII("livesdk_urge_open_live_button_click");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S0600000_22 aLambdaS25S0600000_22, Object obj) {
        boolean zBooleanValue;
        String anchorId;
        String anchorNickName;
        LiveDynamicActivity context;
        boolean zBooleanValue2;
        String enterFromMerge;
        String enterMethod;
        String str;
        String enterFromMerge2;
        ArrayList<RedPacket> arrayListLJII;
        RedPacket redPacket;
        String str2;
        String enterFromMerge3;
        String enterMethod2;
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        Boolean boolLJIILLIIL = ((C947730af2) aLambdaS25S0600000_22.l4).LIZ.LJIILLIIL();
        int i = 0;
        if (boolLJIILLIIL != null) {
            zBooleanValue = boolLJIILLIIL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Boolean boolValueOf = Boolean.valueOf(!zBooleanValue);
        ArrayList<Integer> arrayListLJIIL = ((C947730af2) aLambdaS25S0600000_22.l4).LIZ.LJIIL();
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS25S0600000_22.l2;
        if (interfaceC948580agP != null) {
            anchorId = interfaceC948580agP.getAnchorId();
        } else {
            anchorId = null;
        }
        HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS25S0600000_22.l0).invoke();
        if (hTSLiveLiveDynamicDetailsForAudienceData != null) {
            anchorNickName = hTSLiveLiveDynamicDetailsForAudienceData.getAnchorNickName();
        } else {
            anchorNickName = null;
        }
        C948590agQ c948590agQ = new C948590agQ(boolValueOf, new C950540ajZ(((C947730af2) aLambdaS25S0600000_22.l4).LIZ.LJIIIZ(), anchorId, anchorNickName, ((C947730af2) aLambdaS25S0600000_22.l4).LIZ.LJFF(), ((C947730af2) aLambdaS25S0600000_22.l4).LIZ.LJIIJ(), 5, arrayListLJIIL));
        InterfaceC948580agP interfaceC948580agP2 = (InterfaceC948580agP) aLambdaS25S0600000_22.l2;
        if (interfaceC948580agP2 != null) {
            context = interfaceC948580agP2.getContext();
        } else {
            context = null;
        }
        C950530ajY.LIZIZ(c948590agQ, context);
        Boolean boolLJIILLIIL2 = ((C947730af2) aLambdaS25S0600000_22.l4).LIZ.LJIILLIIL();
        if (boolLJIILLIIL2 != null) {
            zBooleanValue2 = boolLJIILLIIL2.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        String str3 = "";
        if (zBooleanValue2) {
            String strLJFF = ((C947730af2) aLambdaS25S0600000_22.l4).LIZ.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            InterfaceC948580agP interfaceC948580agP3 = (InterfaceC948580agP) aLambdaS25S0600000_22.l2;
            if (interfaceC948580agP3 == null || (enterFromMerge3 = interfaceC948580agP3.getEnterFromMerge()) == null) {
                enterFromMerge3 = "";
            }
            InterfaceC948580agP interfaceC948580agP4 = (InterfaceC948580agP) aLambdaS25S0600000_22.l2;
            if (interfaceC948580agP4 != null && (enterMethod2 = interfaceC948580agP4.getEnterMethod()) != null) {
                str3 = enterMethod2;
            }
            ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19((Function2) aLambdaS25S0600000_22.l5, (Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit>) 12);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appointment_id", strLJFF), TuplesKt.to("enter_from_merge", enterFromMerge3), TuplesKt.to("enter_method", str3), TuplesKt.to("version", 1));
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            C950340ajF.LIZ(new C950390ajK(Boolean.TRUE, "https://webcast.amemv.com/webcast/appointment/cancel/", "POST", null, TypeIntrinsics.asMutableMap(mapMutableMapOf), null, 8168), new ALambdaS906S0100000_22(aLambdaS850S0100000_19, (Function0<Unit>) 44));
        } else {
            String strLJFF2 = ((C947730af2) aLambdaS25S0600000_22.l4).LIZ.LJFF();
            if (strLJFF2 == null) {
                strLJFF2 = "";
            }
            InterfaceC948580agP interfaceC948580agP5 = (InterfaceC948580agP) aLambdaS25S0600000_22.l2;
            if (interfaceC948580agP5 == null || (enterFromMerge = interfaceC948580agP5.getEnterFromMerge()) == null) {
                enterFromMerge = "";
            }
            InterfaceC948580agP interfaceC948580agP6 = (InterfaceC948580agP) aLambdaS25S0600000_22.l2;
            if (interfaceC948580agP6 != null && (enterMethod = interfaceC948580agP6.getEnterMethod()) != null) {
                str3 = enterMethod;
            }
            RequestKt.LIZJ(strLJFF2, enterFromMerge, str3, null, new ALambdaS56S0500000_22((Function0) aLambdaS25S0600000_22.l3, (Function0<? extends Map<String, Object>>) aLambdaS25S0600000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAudienceData>) aLambdaS25S0600000_22.l2, (InterfaceC948580agP) aLambdaS25S0600000_22.l4, (C947730af2) aLambdaS25S0600000_22.l5, (Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit>) 1));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map map = (Map) ((Function0) aLambdaS25S0600000_22.l3).invoke();
        if (map != null) {
            C950360ajH.LIZIZ(map, new ALambdaS939S0100000_2(linkedHashMap, (Map<String, Object>) 0));
        }
        Boolean boolLJIILLIIL3 = ((C947730af2) aLambdaS25S0600000_22.l4).LIZ.LJIILLIIL();
        if (boolLJIILLIIL3 != null && boolLJIILLIIL3.booleanValue()) {
            str = "cancel";
        } else {
            str = "booking";
        }
        linkedHashMap.put("booking_status", str);
        InterfaceC948580agP interfaceC948580agP7 = (InterfaceC948580agP) aLambdaS25S0600000_22.l2;
        if (interfaceC948580agP7 == null || (enterFromMerge2 = interfaceC948580agP7.getEnterFromMerge()) == null) {
            enterFromMerge2 = "trend_page";
        }
        linkedHashMap.put("enter_from_merge", enterFromMerge2);
        linkedHashMap.put("discussion_volume", ((Function0) aLambdaS25S0600000_22.l1).invoke());
        ArrayList<RedPacket> arrayListLJII2 = ((C947730af2) aLambdaS25S0600000_22.l4).LIZ.LJII();
        if (arrayListLJII2 != null && arrayListLJII2.size() > 0 && (arrayListLJII = ((C947730af2) aLambdaS25S0600000_22.l4).LIZ.LJII()) != null && (redPacket = arrayListLJII.get(0)) != null && (str2 = redPacket.prompt) != null && str2.length() > 0) {
            i = 1;
        }
        linkedHashMap.put("is_red_envelope_live_preview", Integer.valueOf(i));
        UtilsReportKt.LIZIZ("livesdk_live_announce_card_click", linkedHashMap, (InterfaceC948580agP) aLambdaS25S0600000_22.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x01ff A[PHI: r10
      0x01ff: PHI (r10v3 java.lang.Integer) = (r10v2 java.lang.Integer), (r10v6 java.lang.Integer), (r10v6 java.lang.Integer), (r10v6 java.lang.Integer) binds: [B:96:0x01fb, B:64:0x017a, B:66:0x0180, B:68:0x0186] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS25S0600000_22 r27, java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS25S0600000_22.invoke$3(kotlin.jvm.internal.ALambdaS25S0600000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0600000_22(WeakReference weakReference, WeakReference<C947290aeK> weakReference2, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function4<? super String, ? super ArrayList<String>, ? super String, ? super Function0<Unit>, Unit> function4, C947290aeK c947290aeK, Function1<? super Function1<? super UrgeState, ? extends UrgeState>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = weakReference;
        this.l1 = weakReference2;
        this.l0 = booleanRef;
        this.l4 = booleanRef2;
        this.l2 = function4;
        this.l5 = c947290aeK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0600000_22(Ref.ObjectRef objectRef, Ref.ObjectRef<LayoutEvent> objectRef2, Ref.ObjectRef<LayoutEvent> objectRef3, Function1<? super Function1<? super Double, Double>, Unit> function1, Function1<? super Function1<? super Boolean, Boolean>, Unit> function12, Function0<? extends ShowRecommendHeight> function0, Function1<? super Function1<? super ShowRecommendHeight, ? extends ShowRecommendHeight>, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l0 = objectRef;
        this.l5 = objectRef2;
        this.l1 = objectRef3;
        this.l2 = function1;
        this.l4 = function12;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0600000_22(C947730af2 c947730af2, C947730af2 c947730af22, InterfaceC948580agP interfaceC948580agP, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function0, Function0<? extends Map<String, Object>> function02, Function0<String> function03, Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l4 = c947730af2;
        this.l2 = c947730af22;
        this.l0 = interfaceC948580agP;
        this.l3 = function0;
        this.l1 = function02;
        this.l5 = function03;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0600000_22(LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1, LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$12, C0APH c0aph, C0M4N c0m4n, C933160aHX c933160aHX, C933520aI7 c933520aI7, Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l5 = liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
        this.l1 = liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$12;
        this.l3 = c0aph;
        this.l2 = c0m4n;
        this.l0 = c933160aHX;
        this.l4 = c933520aI7;
    }
}
