package kotlin.jvm.internal;

import X.C947180ae9;
import X.C947290aeK;
import X.C947440aeZ;
import X.C948120aff;
import X.C948530agK;
import X.C948540agL;
import X.C948680agZ;
import X.C948730age;
import X.C948740agf;
import X.C948920agx;
import X.C949190ahO;
import X.C950330ajE;
import X.C950340ajF;
import X.C950390ajK;
import X.C950530ajY;
import X.InterfaceC947260aeH;
import X.InterfaceC948580agP;
import com.bytedance.android.dynamic.ComponentsPaidLivePaidLiveInfoKt;
import com.bytedance.android.dynamic.UtilsOpenKt;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.dynamic.model.HTSLiveHistoryPrecipitationDetail;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.salamander.endlive.LogClass;
import com.relax.relaxframework.TapEvent;
import com.xiaomi.camera.sdk.BuildConfig;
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
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS2S0610000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public boolean z6;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, X.1GHp] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S0610000_22 aLambdaS2S0610000_22, Object obj) {
        String anchorId;
        C948740agf c948740agf = (C948740agf) obj;
        if (c948740agf != null) {
            ((Function1) aLambdaS2S0610000_22.l4).invoke(AFLambdaS365S0000000_12.get$arr$(8));
            String strLJFF = c948740agf.LJFF();
            String str = "";
            if (strLJFF == null) {
                strLJFF = "";
            }
            InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS2S0610000_22.l3;
            if (interfaceC948580agP != null && (anchorId = interfaceC948580agP.getAnchorId()) != null) {
                str = anchorId;
            }
            ALambdaS2S0610000_22 aLambdaS2S0610000_222 = new ALambdaS2S0610000_22((Function1) aLambdaS2S0610000_22.l4, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) c948740agf, (C948740agf) aLambdaS2S0610000_22.z6, (boolean) aLambdaS2S0610000_22.l2, (Function0<HTSLiveLiveDynamicDetailsForAudienceData>) aLambdaS2S0610000_22.l3, (InterfaceC948580agP) aLambdaS2S0610000_22.l1, (Function0<String>) aLambdaS2S0610000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) 1);
            ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12((Function1) aLambdaS2S0610000_22.l4, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 9);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appointment_id", strLJFF), TuplesKt.to("anchor_id", str));
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            C950340ajF.LIZ(new C950390ajK(Boolean.TRUE, "https://webcast.amemv.com/webcast/appointment/im/share", "GET", null, TypeIntrinsics.asMutableMap(mapMutableMapOf), null, 8168), new ALambdaS495S0200000_22(aLambdaS843S0100000_12, (Function0<HTSLivePaidLiveContainer>) aLambdaS2S0610000_222, (Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit>) 17));
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS2S0610000_22.l5;
            objectRef.element = C947440aeZ.LIZIZ(3000, new ALambdaS537S0200000_12(objectRef, (Ref.ObjectRef<Object>) aLambdaS2S0610000_22.l4, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 4));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS2S0610000_22 aLambdaS2S0610000_22, Object res) {
        ArrayList<HTSLiveHistoryPrecipitationDetail> historyData;
        ArrayList<HTSLiveHistoryPrecipitationDetail> historyData2;
        Intrinsics.checkNotNullParameter(res, "res");
        Function1 function1 = null;
        int size = 0;
        if (aLambdaS2S0610000_22.z6) {
            ((Function1) aLambdaS2S0610000_22.l4).invoke(new ALambdaS906S0100000_22((HTSLiveLiveDynamicDetailsForAnchorData) res, 19));
            double dDoubleValue = ((Number) ((Function0) aLambdaS2S0610000_22.l1).invoke()).doubleValue();
            IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
            HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS2S0610000_22.l0).invoke();
            if (hTSLiveLiveDynamicDetailsForAnchorData != null && (historyData2 = hTSLiveLiveDynamicDetailsForAnchorData.getHistoryData()) != null) {
                size = historyData2.size();
            }
            Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
            if (dDoubleValue >= size * 75) {
                T t2 = ((Ref.ObjectRef) aLambdaS2S0610000_22.l3).element;
                if (t2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("dynamicLoadMore");
                } else {
                    function1 = (Function1) t2;
                }
                function1.invoke(AFLambdaS320S0000000_22.get$arr$(BuildConfig.VERSION_CODE));
            }
        } else {
            ((Function1) aLambdaS2S0610000_22.l5).invoke(new ALambdaS906S0100000_22((HTSLiveLiveDynamicDetailsForAudienceData) res, 20));
            double dDoubleValue2 = ((Number) ((Function0) aLambdaS2S0610000_22.l1).invoke()).doubleValue();
            IntCompanionObject intCompanionObject2 = IntCompanionObject.INSTANCE;
            HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS2S0610000_22.l2).invoke();
            if (hTSLiveLiveDynamicDetailsForAudienceData != null && (historyData = hTSLiveLiveDynamicDetailsForAudienceData.getHistoryData()) != null) {
                size = historyData.size();
            }
            Intrinsics.checkNotNullParameter(intCompanionObject2, "<this>");
            if (dDoubleValue2 >= size * 75) {
                T t3 = ((Ref.ObjectRef) aLambdaS2S0610000_22.l3).element;
                if (t3 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("dynamicLoadMore");
                } else {
                    function1 = (Function1) t3;
                }
                function1.invoke(AFLambdaS320S0000000_22.get$arr$(122));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS2S0610000_22 aLambdaS2S0610000_22, Object obj) {
        EndingPageAnchorInfo anchorInfo;
        String str;
        String str2;
        Room room;
        String nickName;
        EndingPageAnchorInfo anchorInfo2;
        Room room2;
        User owner;
        String idStr;
        IUser iUserAuthor;
        EndingPageAnchorInfo anchorInfo3;
        TapEvent e = (TapEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        C947290aeK c947290aeK = (C947290aeK) ((WeakReference) aLambdaS2S0610000_22.l3).get();
        if (c947290aeK != null) {
            C947180ae9 c947180ae9 = c947290aeK.LJFF;
            Room room3 = null;
            if (c947180ae9 != null) {
                boolean zBooleanValue = ((Boolean) ((Function0) aLambdaS2S0610000_22.l1).invoke()).booleanValue();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("event_page", "live_end");
                if (zBooleanValue) {
                    str = "set";
                } else {
                    str = "not_set";
                }
                linkedHashMap.put("status", str);
                if (zBooleanValue) {
                    str2 = "cancel";
                } else {
                    str2 = "watch";
                }
                linkedHashMap.put("click_type", str2);
                LiveEndInfo liveEndInfo = c947180ae9.LJ;
                if (liveEndInfo != null && (anchorInfo3 = liveEndInfo.getAnchorInfo()) != null) {
                    room = anchorInfo3.getRoom();
                } else {
                    room = null;
                }
                String str3 = "";
                if (room == null || (iUserAuthor = room.author()) == null || (nickName = iUserAuthor.getNickName()) == null) {
                    nickName = "";
                }
                linkedHashMap.put("event_author_name", nickName);
                LiveEndInfo liveEndInfo2 = c947180ae9.LJ;
                if (liveEndInfo2 != null && (anchorInfo2 = liveEndInfo2.getAnchorInfo()) != null && (room2 = anchorInfo2.getRoom()) != null && (owner = room2.getOwner()) != null && (idStr = owner.getIdStr()) != null) {
                    str3 = idStr;
                }
                linkedHashMap.put("event_author_id", str3);
                c947180ae9.LIZLLL().LJIIJ("livesdk_watch_express_click", linkedHashMap, C948920agx.LJIIJJI(LogClass.PageSource, LogClass.Room), null);
            }
            InterfaceC947260aeH interfaceC947260aeH = c947290aeK.LJII;
            if (interfaceC947260aeH != null) {
                LiveEndInfo liveEndInfoInvoke = ((C947290aeK) aLambdaS2S0610000_22.l2).LIZJ.invoke();
                if (liveEndInfoInvoke != null && (anchorInfo = liveEndInfoInvoke.getAnchorInfo()) != null) {
                    room3 = anchorInfo.getRoom();
                }
                interfaceC947260aeH.LJIL(room3, ((Number) ((Function0) aLambdaS2S0610000_22.l4).invoke()).longValue(), ((Boolean) ((Function0) aLambdaS2S0610000_22.l1).invoke()).booleanValue(), new ALambdaS474S0200000_1((Function1) aLambdaS2S0610000_22.l5, (Function1<? super Long, ? extends IGift>) aLambdaS2S0610000_22.l0, (Function1<? super IGift, Boolean>) 12));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0610000_22 aLambdaS2S0610000_22, Object obj) {
        HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData;
        String anchorNickName;
        String anchorId;
        String enterFromMerge;
        String enterMethod;
        String str;
        C948530agK c948530agKLIZ;
        String strLIZ;
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS2S0610000_22.l0).invoke();
        String str2 = "";
        if ((hTSLiveLiveDynamicDetailsForAnchorData == null || (anchorNickName = hTSLiveLiveDynamicDetailsForAnchorData.getAnchorNickName()) == null) && ((hTSLiveLiveDynamicDetailsForAudienceData = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS2S0610000_22.l2).invoke()) == null || (anchorNickName = hTSLiveLiveDynamicDetailsForAudienceData.getAnchorNickName()) == null)) {
            anchorNickName = "";
        }
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS2S0610000_22.l5;
        if (interfaceC948580agP == null || (anchorId = interfaceC948580agP.getAnchorId()) == null) {
            anchorId = "";
        }
        InterfaceC948580agP interfaceC948580agP2 = (InterfaceC948580agP) aLambdaS2S0610000_22.l5;
        if (interfaceC948580agP2 == null || (enterFromMerge = interfaceC948580agP2.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        InterfaceC948580agP interfaceC948580agP3 = (InterfaceC948580agP) aLambdaS2S0610000_22.l5;
        if (interfaceC948580agP3 == null || (enterMethod = interfaceC948580agP3.getEnterMethod()) == null) {
            enterMethod = "";
        }
        C948540agL c948540agL = (C948540agL) ((Function0) aLambdaS2S0610000_22.l1).invoke();
        if (c948540agL != null && (c948530agKLIZ = c948540agL.LIZ()) != null && (strLIZ = c948530agKLIZ.LIZ()) != null) {
            str2 = strLIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append((String) ((Function2) aLambdaS2S0610000_22.l3).invoke("anchor_nick_name", anchorNickName));
        sb.append((String) ((Function2) aLambdaS2S0610000_22.l3).invoke("anchor_id", anchorId));
        sb.append((String) ((Function2) aLambdaS2S0610000_22.l3).invoke("enter_from_merge", enterFromMerge));
        sb.append((String) ((Function2) aLambdaS2S0610000_22.l3).invoke("enter_method", enterMethod));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", StringBuilderCache.release(sb)));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950330ajE.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf), AFLambdaS356S0000000_4.get$arr$(15));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (aLambdaS2S0610000_22.z6) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_anchor", str);
        linkedHashMap.put("discussion_volume", ((Function0) aLambdaS2S0610000_22.l4).invoke());
        UtilsReportKt.LIZIZ("livesdk_live_trend_discussion_volume_click", linkedHashMap, (InterfaceC948580agP) aLambdaS2S0610000_22.l5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0087 A[LOOP:0: B:22:0x0081->B:24:0x0087, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS2S0610000_22 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S0610000_22.invoke$3(kotlin.jvm.internal.ALambdaS2S0610000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S0610000_22 aLambdaS2S0610000_22, Object obj) {
        String anchorId;
        String anchorId2;
        String anchorId3;
        String anchorId4;
        String source = (String) obj;
        Intrinsics.checkNotNullParameter(source, "source");
        if (((C949190ahO) aLambdaS2S0610000_22.l4).LIZ != null) {
            String str = "trend";
            if (((Boolean) ((Function0) aLambdaS2S0610000_22.l2).invoke()).booleanValue() && ((Boolean) ((Function0) aLambdaS2S0610000_22.l0).invoke()).booleanValue()) {
                C948680agZ c948680agZ = ((C949190ahO) aLambdaS2S0610000_22.l4).LIZ;
                String strLJIILL = c948680agZ.LJIILL();
                String strLJII = c948680agZ.LJII();
                if (Intrinsics.areEqual(source, "button") || aLambdaS2S0610000_22.z6) {
                    strLJIILL = strLJII;
                }
                if (strLJIILL != null && strLJIILL.length() > 0) {
                    Intrinsics.checkNotNull(strLJIILL);
                } else {
                    ArrayList<String> arrayList = ComponentsPaidLivePaidLiveInfoKt.LIZ;
                    strLJIILL = "sslocal://webcast_redirect?entry=paid_ticket_anchor_detail";
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("need_login", ProfileManager.VERSION);
                String strLJIILIIL = ((C949190ahO) aLambdaS2S0610000_22.l4).LIZ.LJIILIIL();
                if (strLJIILIIL == null) {
                    strLJIILIIL = "";
                }
                linkedHashMap.put("ticket_id", strLJIILIIL);
                linkedHashMap.put("enter_from_merge", "live_trend");
                linkedHashMap.put("enter_method", "reserve_card");
                linkedHashMap.put("ticket_entrance", "paidlive_reserve_card");
                String strLJIIIZ = ((C949190ahO) aLambdaS2S0610000_22.l4).LIZ.LJIIIZ();
                if (strLJIIIZ == null) {
                    strLJIIIZ = "";
                }
                linkedHashMap.put("room_id", strLJIIIZ);
                InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS2S0610000_22.l1;
                if (interfaceC948580agP == null || (anchorId3 = interfaceC948580agP.getAnchorId()) == null) {
                    anchorId3 = "";
                }
                linkedHashMap.put("anchor_id", anchorId3);
                if (!aLambdaS2S0610000_22.z6) {
                    str = "others";
                }
                linkedHashMap.put("from_content_type", str);
                String strLJIILIIL2 = ((C949190ahO) aLambdaS2S0610000_22.l4).LIZ.LJIILIIL();
                if (strLJIILIIL2 == null) {
                    strLJIILIIL2 = "";
                }
                linkedHashMap.put("from_content_id", strLJIILIIL2);
                InterfaceC948580agP interfaceC948580agP2 = (InterfaceC948580agP) aLambdaS2S0610000_22.l1;
                if (interfaceC948580agP2 == null || (anchorId4 = interfaceC948580agP2.getAnchorId()) == null) {
                    anchorId4 = "";
                }
                linkedHashMap.put("from_author_id", anchorId4);
                linkedHashMap.put("ticket_entrance_area", source);
                String strLIZ = C950530ajY.LIZ(strLJIILL, linkedHashMap);
                if (strLIZ == null) {
                    strLIZ = "";
                }
                if (strLIZ.length() > 0) {
                    UtilsOpenKt.LIZ.invoke(strLIZ);
                }
            } else {
                C948680agZ c948680agZ2 = ((C949190ahO) aLambdaS2S0610000_22.l4).LIZ;
                String strLJIILL2 = c948680agZ2.LJIILL();
                String strLJII2 = c948680agZ2.LJII();
                if (Intrinsics.areEqual(source, "button") || (aLambdaS2S0610000_22.z6 && ((Boolean) ((Function0) aLambdaS2S0610000_22.l3).invoke()).booleanValue())) {
                    strLJIILL2 = strLJII2;
                }
                if (strLJIILL2 != null && strLJIILL2.length() > 0) {
                    Intrinsics.checkNotNull(strLJIILL2);
                } else {
                    strLJIILL2 = "sslocal://webcast_redirect?entry=paid_live_ticket_popup";
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                String strLJIILIIL3 = ((C949190ahO) aLambdaS2S0610000_22.l4).LIZ.LJIILIIL();
                if (strLJIILIIL3 == null) {
                    strLJIILIIL3 = "";
                }
                linkedHashMap2.put("ticket_id", strLJIILIIL3);
                linkedHashMap2.put("enter_from_merge", "live_trend");
                linkedHashMap2.put("enter_method", "reserve_card");
                linkedHashMap2.put("ticket_entrance", "paidlive_reserve_card");
                String strLJIIIZ2 = ((C949190ahO) aLambdaS2S0610000_22.l4).LIZ.LJIIIZ();
                if (strLJIIIZ2 == null) {
                    strLJIIIZ2 = "";
                }
                linkedHashMap2.put("room_id", strLJIIIZ2);
                InterfaceC948580agP interfaceC948580agP3 = (InterfaceC948580agP) aLambdaS2S0610000_22.l1;
                if (interfaceC948580agP3 == null || (anchorId = interfaceC948580agP3.getAnchorId()) == null) {
                    anchorId = "";
                }
                linkedHashMap2.put("anchor_id", anchorId);
                if (!aLambdaS2S0610000_22.z6) {
                    str = "others";
                }
                linkedHashMap2.put("from_content_type", str);
                String strLJIILIIL4 = ((C949190ahO) aLambdaS2S0610000_22.l4).LIZ.LJIILIIL();
                if (strLJIILIIL4 == null) {
                    strLJIILIIL4 = "";
                }
                linkedHashMap2.put("from_content_id", strLJIILIIL4);
                InterfaceC948580agP interfaceC948580agP4 = (InterfaceC948580agP) aLambdaS2S0610000_22.l1;
                if (interfaceC948580agP4 == null || (anchorId2 = interfaceC948580agP4.getAnchorId()) == null) {
                    anchorId2 = "";
                }
                linkedHashMap2.put("from_author_id", anchorId2);
                linkedHashMap2.put("ticket_entrance_area", source);
                String strLIZ2 = C950530ajY.LIZ(strLJIILL2, linkedHashMap2);
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                if (strLIZ2.length() > 0) {
                    UtilsOpenKt.LIZ.invoke(strLIZ2);
                }
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("ticket_entrance_area", source);
            ((Function1) aLambdaS2S0610000_22.l5).invoke(linkedHashMap3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS2S0610000_22 r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S0610000_22.invoke$1(kotlin.jvm.internal.ALambdaS2S0610000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0610000_22(Function0 function0, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function02, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function03, InterfaceC948580agP interfaceC948580agP, Function0<C948540agL> function04, Function2<? super String, ? super String, String> function2, boolean z, Function0<String> function05) {
        super(1);
        this.$t = function05;
        this.l0 = function0;
        this.l2 = function02;
        this.l5 = function03;
        this.l1 = interfaceC948580agP;
        this.l3 = function04;
        this.z6 = function2;
        this.l4 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0610000_22(WeakReference weakReference, WeakReference<C947290aeK> weakReference2, Function0<Boolean> function0, C947290aeK c947290aeK, Function0<Long> function02, boolean z, Function1<? super Function1<? super Long, Long>, Unit> function1, Function1<? super Long, Boolean> function12) {
        super(1);
        this.$t = function12;
        this.l3 = weakReference;
        this.l1 = weakReference2;
        this.l2 = function0;
        this.l4 = c947290aeK;
        this.z6 = function02;
        this.l5 = z;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0610000_22(C949190ahO c949190ahO, C949190ahO c949190ahO2, Function0<Boolean> function0, Function0<Boolean> function02, boolean z, InterfaceC948580agP interfaceC948580agP, Function0<Boolean> function03, Function1<? super Map<String, Object>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l4 = c949190ahO;
        this.l2 = c949190ahO2;
        this.l0 = function0;
        this.z6 = function02;
        this.l1 = z;
        this.l3 = interfaceC948580agP;
        this.l5 = function03;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0610000_22(Function1 function1, Function1<? super Function1<? super Boolean, Boolean>, Unit> function12, C948740agf c948740agf, boolean z, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function0, InterfaceC948580agP interfaceC948580agP, Function0<String> function02, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function03) {
        super(1);
        this.$t = function03;
        this.l5 = function1;
        this.l3 = function12;
        this.z6 = c948740agf;
        this.l2 = z;
        this.l4 = function0;
        this.l1 = interfaceC948580agP;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0610000_22(Function1 function1, Function1<? super Function1<? super Boolean, Boolean>, Unit> function12, InterfaceC948580agP interfaceC948580agP, Ref.ObjectRef<Object> objectRef, boolean z, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function0, Function0<String> function02, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function03) {
        super(1);
        this.$t = function03;
        this.l4 = function1;
        this.l3 = function12;
        this.l5 = interfaceC948580agP;
        this.z6 = objectRef;
        this.l2 = z;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0610000_22(boolean z, boolean z2, Function1<? super Function1<? super HTSLiveLiveDynamicDetailsForAnchorData, HTSLiveLiveDynamicDetailsForAnchorData>, Unit> function1, Function0<Double> function0, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function02, Ref.ObjectRef<Function1<Function0<Unit>, Unit>> objectRef, Function1<? super Function1<? super HTSLiveLiveDynamicDetailsForAudienceData, HTSLiveLiveDynamicDetailsForAudienceData>, Unit> function12, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function03) {
        super(1);
        this.$t = function03;
        this.z6 = z;
        this.l4 = z2;
        this.l1 = function1;
        this.l0 = function0;
        this.l3 = function02;
        this.l5 = objectRef;
        this.l2 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0610000_22(boolean z, boolean z2, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function0, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function02, InterfaceC948580agP interfaceC948580agP, C948120aff c948120aff, C948730age c948730age, Ref.BooleanRef booleanRef) {
        super(1);
        this.$t = booleanRef;
        this.z6 = z;
        this.l0 = z2;
        this.l1 = function0;
        this.l4 = function02;
        this.l5 = interfaceC948580agP;
        this.l2 = c948120aff;
        this.l3 = c948730age;
    }
}
