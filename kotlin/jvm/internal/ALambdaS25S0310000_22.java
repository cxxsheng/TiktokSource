package kotlin.jvm.internal;

import X.C0E5W;
import X.C288390BBy;
import X.C933830aIc;
import X.C933920aIl;
import X.C947180ae9;
import X.C947190aeA;
import X.C948680agZ;
import X.C948730age;
import X.C948920agx;
import X.C949190ahO;
import X.C950360ajH;
import X.InterfaceC279550Aqk;
import X.InterfaceC947210aeC;
import X.InterfaceC947220aeD;
import X.InterfaceC947230aeE;
import X.InterfaceC947260aeH;
import X.InterfaceC947270aeI;
import X.InterfaceC948580agP;
import android.content.Context;
import com.bytedance.android.dynamic.LiveDynamicPageFetchType;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.rts.foundation.RTSStringKt;
import com.bytedance.salamander.endlive.LogClass;
import com.google.gson.JsonElement;
import com.relax.relaxframework.ScrollViewEventScroll;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.anchor.framework.impl.LiveReserveAnchorImpl;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory;
import com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory$getDataFetcher$1;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS25S0310000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS25S0310000_22 r5, java.lang.Object r6) {
        /*
            X.0aiU r6 = (X.C949870aiU) r6
            java.lang.String r0 = "res"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Class<X.0agA> r1 = X.C948430agA.class
            X.0aiT r0 = r6.LIZIZ
            if (r0 == 0) goto L6d
            java.lang.String r0 = r0.LIZJ
        Lf:
            java.util.Map r3 = X.C950530ajY.LJI(r1, r0)
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.String r2 = "data"
            java.lang.Object r0 = r3.get(r2)
            if (r0 == 0) goto L67
            java.lang.String r0 = "status_code"
            java.lang.Object r1 = r3.get(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            if (r0 != 0) goto L67
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
            java.lang.Object r0 = r3.get(r2)
            r4.element = r0
            java.lang.Object r0 = r5.l0
            X.0age r0 = (X.C948730age) r0
            if (r0 == 0) goto L4e
            kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super X.0agA, X.0agA>, kotlin.Unit> r3 = r0.LJIIIZ
            kotlin.jvm.internal.ALambdaS92S0110000_22 r2 = new kotlin.jvm.internal.ALambdaS92S0110000_22
            boolean r1 = r5.z3
            r0 = 0
            r2.<init>(r1, r4, r0)
            r3.invoke(r2)
        L4e:
            java.lang.Object r1 = r5.l1
            kotlin.jvm.internal.Ref$BooleanRef r1 = (kotlin.jvm.internal.Ref.BooleanRef) r1
            r0 = 0
            r1.element = r0
            java.lang.Object r1 = r5.l2
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0 = 9
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r0 = kotlin.jvm.internal.AFLambdaS377S0000000_19.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r0 = (kotlin.jvm.internal.AFLambdaS377S0000000_19) r0
            r1.invoke(r0)
        L64:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L67:
            java.lang.String r0 = "网络错误，请稍后重试"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L64
        L6d:
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS25S0310000_22.invoke$0(kotlin.jvm.internal.ALambdaS25S0310000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S0310000_22 aLambdaS25S0310000_22, Object obj) {
        HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData;
        Boolean hasMore;
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData;
        Boolean hasMore2;
        Intrinsics.checkNotNullParameter((ScrollViewEventScroll) obj, "<unused var>");
        if ((!aLambdaS25S0310000_22.z3 || ((hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS25S0310000_22.l0).invoke()) != null && (hasMore2 = hTSLiveLiveDynamicDetailsForAnchorData.getHasMore()) != null && hasMore2.booleanValue())) && (aLambdaS25S0310000_22.z3 || ((hTSLiveLiveDynamicDetailsForAudienceData = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS25S0310000_22.l1).invoke()) != null && (hasMore = hTSLiveLiveDynamicDetailsForAudienceData.getHasMore()) != null && hasMore.booleanValue()))) {
            ((Function1) aLambdaS25S0310000_22.l2).invoke(AFLambdaS320S0000000_22.get$arr$(76));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS25S0310000_22 aLambdaS25S0310000_22, Object obj) {
        int size;
        ArrayList<C948680agZ> paidLive;
        if (((Boolean) obj).booleanValue()) {
            if (!aLambdaS25S0310000_22.z3) {
                ALambdaS495S0200000_22 aLambdaS495S0200000_22 = new ALambdaS495S0200000_22((Function0) aLambdaS25S0310000_22.l0, (Function0<HTSLivePaidLiveContainer>) aLambdaS25S0310000_22.l2, (Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit>) 11);
                Function0 function0 = (Function0) aLambdaS25S0310000_22.l0;
                int i = 0;
                while (true) {
                    HTSLivePaidLiveContainer hTSLivePaidLiveContainer = (HTSLivePaidLiveContainer) function0.invoke();
                    if (hTSLivePaidLiveContainer != null && (paidLive = hTSLivePaidLiveContainer.getPaidLive()) != null) {
                        size = paidLive.size();
                    } else {
                        size = 0;
                    }
                    if (i >= size) {
                        break;
                    }
                    aLambdaS495S0200000_22.invoke(Integer.valueOf(i));
                    i++;
                }
            } else {
                ((Function2) aLambdaS25S0310000_22.l1).invoke(LiveDynamicPageFetchType.DYNAMIC_SHOW, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS25S0310000_22 aLambdaS25S0310000_22, Object obj) {
        Throwable th = (Throwable) obj;
        if (aLambdaS25S0310000_22.z3) {
            ((LiveReserveAnchorImpl) aLambdaS25S0310000_22.l2).LJIL(0, (VideoItemParams) aLambdaS25S0310000_22.l1, (CommonAnchorBasicInfoStruct) aLambdaS25S0310000_22.l0);
        } else {
            DmtToast.makeNeutralToast(((VideoItemParams) aLambdaS25S0310000_22.l1).fragment.getContext(), R.string.__res_0x7f1151b1).show();
        }
        ((LiveReserveAnchorImpl) aLambdaS25S0310000_22.l2).b = null;
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        CrashlyticsWrapper.log(6, "LiveReserveAnchorImpl", message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS25S0310000_22 aLambdaS25S0310000_22, Object obj) {
        String enterFromMerge;
        String enterMethod;
        String anchorId;
        Object obj2;
        Map map = (Map) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS25S0310000_22.l0;
        String str = "";
        if (interfaceC948580agP == null || (enterFromMerge = interfaceC948580agP.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        linkedHashMap.put("enter_from_merge", enterFromMerge);
        InterfaceC948580agP interfaceC948580agP2 = (InterfaceC948580agP) aLambdaS25S0310000_22.l0;
        if (interfaceC948580agP2 == null || (enterMethod = interfaceC948580agP2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        linkedHashMap.put("enter_method", enterMethod);
        InterfaceC948580agP interfaceC948580agP3 = (InterfaceC948580agP) aLambdaS25S0310000_22.l0;
        if (interfaceC948580agP3 == null || (anchorId = interfaceC948580agP3.getAnchorId()) == null) {
            anchorId = "";
        }
        linkedHashMap.put("anchor_id", anchorId);
        boolean z = aLambdaS25S0310000_22.z3;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_anchor", obj2);
        String strLJIILIIL = ((C949190ahO) aLambdaS25S0310000_22.l2).LIZ.LJIILIIL();
        if (strLJIILIIL == null) {
            strLJIILIIL = "";
        }
        linkedHashMap.put("ticket_id", strLJIILIIL);
        String strLJIIZILJ = ((C949190ahO) aLambdaS25S0310000_22.l2).LIZ.LJIIZILJ();
        if (strLJIIZILJ != null) {
            str = strLJIIZILJ;
        }
        linkedHashMap.put("ticket_name", str);
        Long lLJIIIIZZ = ((C949190ahO) aLambdaS25S0310000_22.l2).LIZ.LJIIIIZZ();
        if (lLJIIIIZZ == null || lLJIIIIZZ.longValue() != 0 || ((Boolean) ((Function0) aLambdaS25S0310000_22.l1).invoke()).booleanValue()) {
            str2 = "0";
        }
        linkedHashMap.put("is_able_click", str2);
        if (map != null) {
            C950360ajH.LIZIZ(map, new ALambdaS939S0100000_2(linkedHashMap, (Map<String, Object>) 0));
        }
        UtilsReportKt.LIZ("livesdk_paidlive_reserve_click", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS25S0310000_22 aLambdaS25S0310000_22, Object obj) {
        InterfaceC947260aeH interfaceC947260aeH;
        Object obj2;
        String idStr;
        String uuid = (String) obj;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C947180ae9 c947180ae9 = (C947180ae9) ((WeakReference) aLambdaS25S0310000_22.l0).get();
        if (c947180ae9 != null) {
            InterfaceC947210aeC interfaceC947210aeCLIZJ = c947180ae9.LIZJ();
            InterfaceC947230aeE pageSource = interfaceC947210aeCLIZJ.getPageSource();
            InterfaceC947220aeD roomInfo = interfaceC947210aeCLIZJ.getRoomInfo();
            InterfaceC947260aeH interfaceC947260aeH2 = c947180ae9.LIZLLL;
            if (interfaceC947260aeH2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endLiveService");
                interfaceC947260aeH2 = null;
            }
            int iLJIILIIL = interfaceC947260aeH2.LJIILIIL();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_method", pageSource.getEnterMethod());
            linkedHashMap.put("enter_from_merge", pageSource.getEnterFromMerge());
            linkedHashMap.put("action_type", pageSource.getActionType());
            Room room = roomInfo.getRoom();
            if (room == null || (idStr = room.getIdStr()) == null) {
                idStr = "";
            }
            linkedHashMap.put("room_id", idStr);
            linkedHashMap.put("anchor_id", c947180ae9.LIZIZ());
            pageSource.getRequestId();
            linkedHashMap.put("request_id", "");
            linkedHashMap.put("event_page", "finish");
            linkedHashMap.put("guide_scene", "room_end");
            linkedHashMap.put("click_area", "enter_tablive");
            linkedHashMap.put("guide_position", RTSStringKt.String(Integer.valueOf(iLJIILIIL + 1)));
            linkedHashMap.put("tablive_guide_id", uuid);
            linkedHashMap.put("tablive_guide_anchor_id", "");
            InterfaceC947270aeI interfaceC947270aeILIZLLL = c947180ae9.LIZLLL();
            LogClass logClass = LogClass.Room;
            LogClass logClass2 = LogClass.PageSource;
            interfaceC947270aeILIZLLL.LJ("livesdk_tablive_guide_click", linkedHashMap, C948920agx.LJIIJJI(logClass, logClass2), null);
            c947180ae9.LIZLLL().LJ("livesdk_finish_livextab_landing_click", linkedHashMap, C948920agx.LJIIJJI(logClass, logClass2), null);
        }
        C947180ae9 c947180ae92 = (C947180ae9) ((WeakReference) aLambdaS25S0310000_22.l0).get();
        String str = ProfileManager.VERSION;
        if (c947180ae92 != null) {
            boolean z = aLambdaS25S0310000_22.z3;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (!z) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap2.put("new_xtab", obj2);
            linkedHashMap2.put("type", "click_before");
            c947180ae92.LIZLLL().LJ("livesdk_end_page_xtab_relax", linkedHashMap2, C948920agx.LJIIJJI(LogClass.Room, LogClass.PageSource), null);
        }
        C947190aeA c947190aeA = (C947190aeA) ((WeakReference) aLambdaS25S0310000_22.l2).get();
        if (c947190aeA != null) {
            interfaceC947260aeH = c947190aeA.LIZLLL;
        } else {
            interfaceC947260aeH = null;
        }
        Context context = ((C947190aeA) aLambdaS25S0310000_22.l1).LJFF;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("enter_method", "live_end");
        linkedHashMap3.put("enter_from", "live_end");
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("guide_scene", "room_end");
        linkedHashMap4.put("tablive_guide_id", uuid);
        if (interfaceC947260aeH != null) {
            interfaceC947260aeH.LJIIJ(context, linkedHashMap3, linkedHashMap4);
        }
        C947180ae9 c947180ae93 = (C947180ae9) ((WeakReference) aLambdaS25S0310000_22.l0).get();
        if (c947180ae93 != null) {
            boolean z2 = aLambdaS25S0310000_22.z3;
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            if (!z2) {
                str = "0";
            }
            linkedHashMap5.put("new_xtab", str);
            linkedHashMap5.put("type", "click_after");
            c947180ae93.LIZLLL().LJ("livesdk_end_page_xtab_relax", linkedHashMap5, C948920agx.LJIIJJI(LogClass.Room, LogClass.PageSource), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS25S0310000_22 aLambdaS25S0310000_22, Object obj) {
        ArrayList arrayList;
        long j;
        Integer numValueOf;
        C288390BBy response = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        InterfaceC279550Aqk interfaceC279550Aqk = (InterfaceC279550Aqk) aLambdaS25S0310000_22.l0;
        if (interfaceC279550Aqk != null && interfaceC279550Aqk.getContentCategory() == 2) {
            ((InterfaceC279550Aqk) aLambdaS25S0310000_22.l0).LJIIJJI();
        }
        ((AbsLiveTabExtensionsFactory) aLambdaS25S0310000_22.l1).f = ((FeedExtra) response.LIZJ).u;
        FeedItemList feedItemList = new FeedItemList();
        AbsLiveTabExtensionsFactory absLiveTabExtensionsFactory = (AbsLiveTabExtensionsFactory) aLambdaS25S0310000_22.l1;
        AbsLiveTabExtensionsFactory$getDataFetcher$1 absLiveTabExtensionsFactory$getDataFetcher$1 = (AbsLiveTabExtensionsFactory$getDataFetcher$1) aLambdaS25S0310000_22.l2;
        boolean z = aLambdaS25S0310000_22.z3;
        List<T> list = response.LIZIZ;
        String imprId = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                Room room = ((FeedItem) obj2).getRoom();
                absLiveTabExtensionsFactory$getDataFetcher$1.getClass();
                if (room != null) {
                    if (z) {
                        if (!room.isMediaRoom() && !room.isMergeVSRoom() && !room.isVrRoom()) {
                            StreamUrl streamUrl = room.getStreamUrl();
                            if (streamUrl == null || streamUrl.streamOrientation != 2) {
                                StreamUrlExtra streamUrlExtraSafely = room.getStreamUrlExtraSafely();
                                if (streamUrlExtraSafely.getWidth() > streamUrlExtraSafely.getHeight()) {
                                }
                            }
                        }
                    }
                    arrayList2.add(obj2);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                FeedItem feedItem = (FeedItem) it.next();
                C933920aIl c933920aIl = C933920aIl.LIZ;
                Intrinsics.checkNotNull(feedItem);
                FeedExtra feedExtra = (FeedExtra) response.LIZJ;
                c933920aIl.getClass();
                arrayList.add(C933920aIl.LIZJ(feedItem, feedExtra));
            }
        } else {
            arrayList = null;
        }
        feedItemList.setItems(arrayList);
        FeedExtra feedExtra2 = (FeedExtra) response.LIZJ;
        if (feedExtra2 != null) {
            j = feedExtra2.g;
        } else {
            j = 0;
        }
        feedItemList.setMaxCursor(j);
        feedItemList.setLogPb((LogPbBean) GsonProtectorUtils.fromJson(C0E5W.LIZJ, (JsonElement) ((FeedExtra) response.LIZJ).LIZ(), LogPbBean.class));
        feedItemList.setHasMore(response.LIZJ.hasMore ? 1 : 0);
        C933830aIc c933830aIc = absLiveTabExtensionsFactory.h;
        List<T> list2 = response.LIZIZ;
        if (list2 != 0) {
            numValueOf = Integer.valueOf(list2.size());
        } else {
            numValueOf = null;
        }
        LogPbBean logPb = feedItemList.getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        }
        c933830aIc.LIZIZ(numValueOf, imprId, 0, 0, 0, response.LIZ, 0);
        return feedItemList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0310000_22(boolean z, boolean z2, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function0, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function02, Function1<? super Function0<Unit>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.z3 = z;
        this.l0 = z2;
        this.l1 = function0;
        this.l2 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S0310000_22(boolean z, LiveReserveAnchorImpl liveReserveAnchorImpl, VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.l2 = liveReserveAnchorImpl;
        this.l1 = videoItemParams;
        this.l0 = commonAnchorBasicInfoStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0310000_22(boolean z, boolean z2, Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit> function2, Function0<HTSLivePaidLiveContainer> function0, Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.z3 = z;
        this.l1 = z2;
        this.l0 = function2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0310000_22(InterfaceC948580agP interfaceC948580agP, InterfaceC948580agP interfaceC948580agP2, boolean z, C949190ahO c949190ahO, Function0<Boolean> function0) {
        super(1);
        this.$t = function0;
        this.l0 = interfaceC948580agP;
        this.z3 = interfaceC948580agP2;
        this.l2 = z;
        this.l1 = c949190ahO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0310000_22(WeakReference weakReference, WeakReference<C947180ae9> weakReference2, boolean z, WeakReference<C947190aeA> weakReference3, C947190aeA c947190aeA) {
        super(1);
        this.$t = c947190aeA;
        this.l0 = weakReference;
        this.z3 = weakReference2;
        this.l2 = z;
        this.l1 = weakReference3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S0310000_22(InterfaceC279550Aqk interfaceC279550Aqk, AbsLiveTabExtensionsFactory absLiveTabExtensionsFactory, AbsLiveTabExtensionsFactory$getDataFetcher$1 absLiveTabExtensionsFactory$getDataFetcher$1, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC279550Aqk;
        this.l1 = absLiveTabExtensionsFactory;
        this.l2 = absLiveTabExtensionsFactory$getDataFetcher$1;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0310000_22(C948730age c948730age, C948730age c948730age2, Ref.BooleanRef booleanRef, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = c948730age;
        this.l1 = c948730age2;
        this.l2 = booleanRef;
        this.z3 = function1;
    }
}
