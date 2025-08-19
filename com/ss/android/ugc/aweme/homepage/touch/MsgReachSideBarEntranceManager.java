package com.ss.android.ugc.aweme.homepage.touch;

import O.O;
import X.AbstractC1021500ca1;
import X.AnonymousClass0877;
import X.C0UVW;
import X.C0UVX;
import X.C0XF5;
import X.C0XGD;
import X.C1013470cN4;
import X.C1021060cZJ;
import X.C1021350cZm;
import X.C1021390cZq;
import X.C1021450cZw;
import X.C1021510ca2;
import X.C1021610caC;
import X.C1022220cbB;
import X.C1022240cbD;
import X.C1022270cbG;
import X.C1748690vUu;
import X.C409410Fui;
import X.C786130Uls;
import X.C792250Uvk;
import X.C792260Uvl;
import X.C851220XKr;
import X.C853210XSi;
import X.C853640XTz;
import X.C964800b6Z;
import X.InterfaceC1021480cZz;
import X.InterfaceC1022260cbF;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ExtsKt;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachSideBarEntranceManager;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachLeftSideBarAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachLeftSideBarRedDotClearAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachLeftSideBarWithNoticeModuleAB;
import com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachFunnelChartMobExtKt;
import com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper;
import com.ss.android.ugc.aweme.homepage.touch.utils.CommonKt;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class MsgReachSideBarEntranceManager implements IMsgReachSideBarEntranceService {
    public static final MsgReachSideBarEntranceManager LIZIZ;
    public static final List<InterfaceC1022260cbF> LIZJ;
    public static List<C786130Uls> LIZLLL;
    public static C1021060cZJ LJ;
    public static C964800b6Z LJFF;
    public static C0UVW LJI;
    public static final AtomicBoolean LJII;
    public static String LJIIIIZZ;
    public static Pair<String, Long> LJIIIZ;
    public static boolean LJIIJ;
    public static final List<Integer> LJIIJJI;
    public static final C1022220cbB LJIIL;
    public static final Lazy LJIILIIL;

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final InterfaceC565180LzN LJIIL() {
        return LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final boolean Y() {
        return MsgReachLeftSideBarAB.LIZ();
    }

    public static void LJIILIIL() {
        ALog.i("MsgReachSideBarEntranceManager", "clearAllBadgeJournal");
        List<C786130Uls> list = LIZLLL;
        if (list != null) {
            list.clear();
        }
        C792260Uvl.LIZ().LIZJ(null);
    }

    public static boolean LJIJJ() {
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility == null || !homeSideBarAbility.LJIILIIL() || !LJIILL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void c0() {
        ALog.i("MsgReachSideBarEntranceManager", "onSideBarNoticePageOpen");
        LJ = null;
        LJIJ(null);
        ALog.i("MsgReachSideBarEntranceManager", "clearUnreadData");
        LJI = null;
        LJIILIIL();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0cbB] */
    static {
        MsgReachSideBarEntranceManager msgReachSideBarEntranceManager = new MsgReachSideBarEntranceManager();
        LIZIZ = msgReachSideBarEntranceManager;
        LIZJ = new CopyOnWriteArrayList();
        LJII = new AtomicBoolean(false);
        LJIIJ = true;
        LJIIJJI = new CopyOnWriteArrayList();
        LJIIL = new InterfaceC565180LzN() { // from class: X.0cbB
            @Override // X.InterfaceC565180LzN
            public final void onClose() {
            }

            @Override // X.InterfaceC565180LzN
            public final void onOpen() {
                List<C0UVX> listLIZIZ;
                C1021350cZm c1021350cZm;
                Integer numLJIIZILJ;
                MsgReachSideBarEntranceManager msgReachSideBarEntranceManager2 = MsgReachSideBarEntranceManager.LIZIZ;
                msgReachSideBarEntranceManager2.getClass();
                if (!MsgReachSideBarEntranceManager.LJIJJ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSideBarOpen, canSideBarNotificationModuleShow = ");
                    sb.append(MsgReachSideBarEntranceManager.LJIIJ);
                    ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
                    return;
                }
                C1021060cZJ c1021060cZJ = MsgReachSideBarEntranceManager.LJ;
                if ((c1021060cZJ != null && (c1021350cZm = c1021060cZJ.LJFF) != null && (numLJIIZILJ = c1021350cZm.LJIIZILJ()) != null && numLJIIZILJ.intValue() == 101) || ((Boolean) MsgReachLeftSideBarRedDotClearAB.LIZ.getValue()).booleanValue()) {
                    msgReachSideBarEntranceManager2.LJIJ(101);
                }
                MsgReachSideBarEntranceManager.LJIILIIL();
                C0UVW c0uvw = MsgReachSideBarEntranceManager.LJI;
                if (c0uvw != null && C1748690vUu.LIZIZ(c0uvw.LIZIZ())) {
                    C0UVW c0uvw2 = MsgReachSideBarEntranceManager.LJI;
                    if (c0uvw2 != null) {
                        listLIZIZ = c0uvw2.LIZIZ();
                    } else {
                        listLIZIZ = null;
                    }
                    long jLJIIZILJ = MsgReachSideBarEntranceManager.LJIIZILJ(listLIZIZ);
                    C792250Uvk c792250UvkLIZ = C792260Uvl.LIZ();
                    c792250UvkLIZ.LIZIZ.storeLong(c792250UvkLIZ.LIZIZ("last_enter_sidebar_time"), jLJIIZILJ);
                }
            }
        };
        LJIILIIL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS321S0000000_23.get$arr$(592));
        EventBusWrapper.register(msgReachSideBarEntranceManager);
    }

    public static boolean LJIILL() {
        String strCurrentShowTab;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "";
        }
        if ((!HomeSideBarServiceProxy.INSTANCE.disableEntranceBadgeShow(strCurrentShowTab)) && LJIIJ) {
            if (!((Boolean) MsgReachLeftSideBarWithNoticeModuleAB.LIZ.getValue()).booleanValue() || (!((CopyOnWriteArrayList) LJIIJJI).isEmpty())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJIJJLI() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (!Intrinsics.areEqual(LJIIIIZZ, curUserId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserChange from ");
            sb.append(LJIIIIZZ);
            sb.append(" to ");
            sb.append(curUserId);
            ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
            LJIIIIZZ = curUserId;
            LIZLLL = null;
            LJFF = null;
            LJI = null;
            LJ = null;
            LJIIJ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final C853210XSi LIZ() {
        C853210XSi c853210XSiLIZ;
        C0XF5 homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility();
        if (homeSideBarEntranceAbility != null) {
            c853210XSiLIZ = homeSideBarEntranceAbility.LIZ();
        } else {
            c853210XSiLIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentBadgeStatus: ");
        sb.append(c853210XSiLIZ);
        ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
        return c853210XSiLIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final Map<String, String> LJII() {
        C0XF5 homeSideBarEntranceAbility;
        String strLJIIIZ;
        C1021350cZm c1021350cZm;
        if (LJIILL() && LJ != null && (homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility()) != null && homeSideBarEntranceAbility.hasAnyDotTipShowing()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1021060cZJ c1021060cZJ = LJ;
            if (c1021060cZJ == null || (c1021350cZm = c1021060cZJ.LJFF) == null || (strLJIIIZ = c1021350cZm.LJIIIZ()) == null) {
                strLJIIIZ = "";
            }
            linkedHashMap.put("red_dot_trace_extra", strLJIIIZ);
            return linkedHashMap;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final Map<String, String> LJIIIZ() {
        C0XF5 homeSideBarEntranceAbility;
        if (LJIILL() && LJI != null && (homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility()) != null && homeSideBarEntranceAbility.hasAnyDotTipShowing()) {
            return LJIILJJIL(LJI);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final Map<String, String> LJIIJJI() {
        Object objEmptyList;
        List<C0UVX> listLIZIZ;
        if (LJ == null && C851220XKr.LIZIZ.LJFF() <= 0) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0UVW c0uvw = LJI;
        if (c0uvw != null && (listLIZIZ = c0uvw.LIZIZ()) != null) {
            objEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                objEmptyList.add(((C0UVX) it.next()).LIZJ());
            }
        } else {
            objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        linkedHashMap.put("msg_list", FormatExtensionKtKt.toJSONString(objEmptyList));
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final C0XGD d0() {
        int iIntValue;
        Integer numLIZ;
        C1021060cZJ c1021060cZJ = LJ;
        if (c1021060cZJ == null) {
            return null;
        }
        Integer numLJIIZILJ = c1021060cZJ.LJFF.LJIIZILJ();
        C409410Fui c409410FuiLJIILJJIL = c1021060cZJ.LJFF.LJIILJJIL();
        if (c409410FuiLJIILJJIL != null && (numLIZ = c409410FuiLJIILJJIL.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSideBarEntranceBadgeInfo: type = ");
        sb.append(numLJIIZILJ);
        sb.append(", count = ");
        sb.append(iIntValue);
        ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
        return new C0XGD(numLJIIZILJ, Integer.valueOf(iIntValue));
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LIZIZ(boolean z) {
        LJIIJ = z;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJFF(C853640XTz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) LIZJ).remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJI(InterfaceC1022260cbF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) LIZJ).add(listener);
    }

    public static long LJIIZILJ(List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            long j = Long.MIN_VALUE;
            while (it.hasNext()) {
                Long lLIZ = ((C0UVX) it.next()).LIZ();
                if (lLIZ != null) {
                    long jLongValue = lLIZ.longValue();
                    if (jLongValue > j) {
                        j = jLongValue;
                    }
                }
            }
            return j;
        }
        return 0L;
    }

    public static boolean LJIJI(C0UVW c0uvw) {
        C792250Uvk c792250UvkLIZ = C792260Uvl.LIZ();
        if (LJIIZILJ(c0uvw.LIZIZ()) <= c792250UvkLIZ.LIZIZ.getLong(c792250UvkLIZ.LIZIZ("last_enter_sidebar_time"), 0L)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJIIJ(int i) {
        if (!((Boolean) MsgReachLeftSideBarWithNoticeModuleAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LJIIJJI;
        copyOnWriteArrayList.remove(Integer.valueOf(i));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterSideBarNoticeEntranceComponent: size = ");
        sb.append(copyOnWriteArrayList.size());
        sb.append(", component = ");
        sb.append(i);
        ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onMsgReachRequestFinish(C1021610caC batch) {
        Intrinsics.checkNotNullParameter(batch, "batch");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMsgReachRequestFinish, batch is ");
        sb.append(batch);
        sb.append(", trigger is ");
        sb.append(batch.LIZ);
        ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
        EventBus.getDefault().removeStickyEvent(batch);
        C964800b6Z c964800b6Z = LJFF;
        if (c964800b6Z != null) {
            LIZIZ.getClass();
            LJIL(c964800b6Z, true);
        }
        LJFF = null;
    }

    public static Map LJIILJJIL(C0UVW c0uvw) throws JSONException {
        List<C0UVX> listLIZIZ;
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList();
        if (c0uvw != null && (listLIZIZ = c0uvw.LIZIZ()) != null) {
            for (C0UVX c0uvx : listLIZIZ) {
                String strLIZJ = c0uvx.LIZJ();
                if (strLIZJ != null) {
                    List<String> listLIZIZ2 = c0uvx.LIZIZ();
                    if (listLIZIZ2 == null) {
                        listLIZIZ2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    try {
                        jSONObject.put(strLIZJ, new JSONArray((Collection) listLIZIZ2));
                        arrayList.addAll(listLIZIZ2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.msg7", "cexmp", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        linkedHashMap.put("msg_list", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        linkedHashMap.put("sidebar_stg_effect_list", FormatExtensionKtKt.toJSONString(CollectionsKt___CollectionsKt.distinct(arrayList)));
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJIIIIZZ(int i) {
        if (!((Boolean) MsgReachLeftSideBarWithNoticeModuleAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LJIIJJI;
        if (!copyOnWriteArrayList.contains(Integer.valueOf(i))) {
            copyOnWriteArrayList.add(Integer.valueOf(i));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerSideBarNoticeEntranceComponent: size = ");
            sb.append(copyOnWriteArrayList.size());
            sb.append(", component = ");
            sb.append(i);
            ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0cbC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1021060cZJ c1021060cZJ;
                    C1021060cZJ c1021060cZJ2;
                    MsgReachSideBarEntranceManager msgReachSideBarEntranceManager = MsgReachSideBarEntranceManager.LIZIZ;
                    msgReachSideBarEntranceManager.getClass();
                    C0UVW c0uvw = MsgReachSideBarEntranceManager.LJI;
                    if (c0uvw != null && (c1021060cZJ = MsgReachSideBarEntranceManager.LJ) != null) {
                        C853210XSi c853210XSiLIZ = msgReachSideBarEntranceManager.LIZ();
                        if (c853210XSiLIZ != null) {
                            c1021060cZJ2 = c853210XSiLIZ.LJ;
                        } else {
                            c1021060cZJ2 = null;
                        }
                        if (!Intrinsics.areEqual(c1021060cZJ, c1021060cZJ2)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("tryUpdateBadgeAndData: showingEntity = ");
                            sb2.append(c1021060cZJ2);
                            ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb2));
                            MsgReachSideBarEntranceManager.LJJI(c0uvw, c1021060cZJ, null);
                        }
                    }
                }
            });
        }
    }

    public final void LJIJ(Integer num) {
        ALog.i("MsgReachSideBarEntranceManager", "hideBadgeAndNotify");
        C853210XSi c853210XSiLIZ = LIZ();
        if (c853210XSiLIZ != null && c853210XSiLIZ.LIZ) {
            C0XF5 homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility();
            if (homeSideBarEntranceAbility != null) {
                homeSideBarEntranceAbility.updateNumberDotTips("notification_module", 0, null, null, num, null, null);
                if (num == null) {
                    homeSideBarEntranceAbility.hideDotTips("notification_module", 1);
                } else {
                    homeSideBarEntranceAbility.hideDotTips("notification_module", num.intValue());
                }
            }
            Iterator it = ((CopyOnWriteArrayList) LIZJ).iterator();
            while (it.hasNext()) {
                InterfaceC1022260cbF interfaceC1022260cbF = (InterfaceC1022260cbF) it.next();
                MsgReachSideBarEntranceManager msgReachSideBarEntranceManager = LIZIZ;
                ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(interfaceC1022260cbF, 407);
                msgReachSideBarEntranceManager.getClass();
                LJJ("onComponentHide", aLambdaS854S0100000_23);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LIZJ(C1021510ca2 data) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(data, "data");
        C1021390cZq c1021390cZqLIZLLL = CommonKt.LIZLLL(data);
        if (c1021390cZqLIZLLL != null && (lValueOf = Long.valueOf(System.currentTimeMillis())) != null) {
            lValueOf.longValue();
            C1021450cZw.LIZ(c1021390cZqLIZLLL.LIZIZ, "timestamp_handler_received", lValueOf);
        }
        C1021060cZJ c1021060cZJ = (C1021060cZJ) CollectionsKt___CollectionsKt.firstOrNull((List) data.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receiveMsgReachUpdateData, componentEntity = ");
        sb.append(c1021060cZJ);
        ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
        if (c1021060cZJ == null) {
            return;
        }
        Pair pairLJIILLIIL = LJIILLIIL(c1021060cZJ.LIZJ);
        C0UVW c0uvw = (C0UVW) pairLJIILLIIL.getFirst();
        Integer num = (Integer) pairLJIILLIIL.getSecond();
        if (c0uvw == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("receiveMsgReachUpdateData, newUnreadData is null, componentEntity = ");
            sb2.append(c1021060cZJ);
            ALog.w("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb2));
            if (num != null) {
                if (num.intValue() == 21) {
                    MsgReachFunnelChartMobExtKt.LIZLLL(c1021060cZJ, num.intValue(), "side bar extra failed", null, null, false, 28);
                    return;
                } else if (num.intValue() == 22) {
                    MsgReachFunnelChartMobExtKt.LIZLLL(c1021060cZJ, num.intValue(), "side bar time expire", null, null, false, 28);
                    return;
                } else {
                    if (num.intValue() != 23) {
                        return;
                    }
                    MsgReachFunnelChartMobExtKt.LIZLLL(c1021060cZJ, num.intValue(), "side bar extra same", null, null, false, 28);
                    return;
                }
            }
            return;
        }
        LJI = c0uvw;
        LJJI(c0uvw, c1021060cZJ, CommonKt.LIZLLL(data));
        Iterator it = ((CopyOnWriteArrayList) LIZJ).iterator();
        while (it.hasNext()) {
            InterfaceC1022260cbF interfaceC1022260cbF = (InterfaceC1022260cbF) it.next();
            MsgReachSideBarEntranceManager msgReachSideBarEntranceManager = LIZIZ;
            ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(interfaceC1022260cbF, 409);
            msgReachSideBarEntranceManager.getClass();
            LJJ("onComponentChange", aLambdaS854S0100000_23);
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LIZLLL(String str) {
        C0UVW c0uvw;
        ALog.i("MsgReachSideBarEntranceManager", "onServerNotifyHideBadge");
        Pair pairLJIILLIIL = LJIILLIIL(str);
        C0UVW c0uvw2 = (C0UVW) pairLJIILLIIL.getFirst();
        pairLJIILLIIL.getSecond();
        if (c0uvw2 == null) {
            ALog.i("MsgReachSideBarEntranceManager", "onServerNotifyHideBadge, AvailableUnreadData is null");
            return;
        }
        LJI = c0uvw2;
        List<C0UVX> listLIZIZ = null;
        LJ = null;
        LJIJ(102);
        boolean zLJIJI = LJIJI(c0uvw2);
        if (LJIJJ() && !zLJIJI && (c0uvw = LJI) != null && C1748690vUu.LIZIZ(c0uvw.LIZIZ())) {
            C0UVW c0uvw3 = LJI;
            if (c0uvw3 != null) {
                listLIZIZ = c0uvw3.LIZIZ();
            }
            long jLJIIZILJ = LJIIZILJ(listLIZIZ);
            C792250Uvk c792250UvkLIZ = C792260Uvl.LIZ();
            c792250UvkLIZ.LIZIZ.storeLong(c792250UvkLIZ.LIZIZ("last_enter_sidebar_time"), jLJIIZILJ);
        }
        Iterator it = ((CopyOnWriteArrayList) LIZJ).iterator();
        while (it.hasNext()) {
            InterfaceC1022260cbF interfaceC1022260cbF = (InterfaceC1022260cbF) it.next();
            MsgReachSideBarEntranceManager msgReachSideBarEntranceManager = LIZIZ;
            ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(interfaceC1022260cbF, 408);
            msgReachSideBarEntranceManager.getClass();
            LJJ("onComponentChange", aLambdaS854S0100000_23);
        }
    }

    public static Pair LJIILLIIL(final String str) {
        JsonElement jsonElement;
        String string;
        Integer numLJ;
        Long lLIZ;
        Integer numLIZLLL;
        if (str != null) {
            try {
                if (!StringsKt__StringsKt.isBlank(str)) {
                    Json json = Json.INSTANCE;
                    JsonObject jsonObject = (JsonObject) json.getGson().fromJson(str, JsonObject.class);
                    if (jsonObject != null && (jsonElement = jsonObject.get("notification_module")) != null && (string = jsonElement.toString()) != null) {
                        C0UVW c0uvw = (C0UVW) json.getGson().fromJson(string, C0UVW.class);
                        if (c0uvw != null) {
                            Long lLIZ2 = c0uvw.LIZ();
                            if (lLIZ2 != null) {
                                boolean z = false;
                                if (lLIZ2.longValue() >= 0 && c0uvw.LIZIZ() != null) {
                                    List<C0UVX> listLIZIZ = c0uvw.LIZIZ();
                                    if (!(listLIZIZ instanceof Collection) || !listLIZIZ.isEmpty()) {
                                        for (C0UVX c0uvx : listLIZIZ) {
                                            String strLIZJ = c0uvx.LIZJ();
                                            if (strLIZJ == null || StringsKt__StringsKt.isBlank(strLIZJ) || (numLJ = c0uvx.LJ()) == null || numLJ.intValue() < 0 || (lLIZ = c0uvx.LIZ()) == null || lLIZ.longValue() < 0 || (numLIZLLL = c0uvx.LIZLLL()) == null || numLIZLLL.intValue() < 0) {
                                            }
                                        }
                                    }
                                    if (c0uvw.LIZJ(LJI)) {
                                        ALog.w("MsgReachSideBarEntranceManager", "unreadData is same to responseUnreadData");
                                        return new Pair(null, 23);
                                    }
                                    Long lLIZ3 = c0uvw.LIZ();
                                    if (lLIZ3 != null) {
                                        final long jLongValue = lLIZ3.longValue();
                                        final String curUserId = AccountProxyService.userService().getCurUserId();
                                        Pair<String, Long> pair = LJIIIZ;
                                        if (pair == null) {
                                            pair = TuplesKt.to(curUserId, 0L);
                                        }
                                        final String first = pair.getFirst();
                                        final long jLongValue2 = pair.getSecond().longValue();
                                        if (!Intrinsics.areEqual(first, curUserId) || jLongValue > jLongValue2) {
                                            z = true;
                                        }
                                        ExtsKt.onTrue(z, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.homepage.touch.MsgReachSideBarEntranceManager$checkAndUpdateNoticeSendTime$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                                bool.booleanValue();
                                                MsgReachSideBarEntranceManager msgReachSideBarEntranceManager = MsgReachSideBarEntranceManager.LIZIZ;
                                                MsgReachSideBarEntranceManager.LJIIIZ = TuplesKt.to(curUserId, Long.valueOf(jLongValue));
                                                return Unit.INSTANCE;
                                            }
                                        });
                                        ExtsKt.onFalse(z, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.homepage.touch.MsgReachSideBarEntranceManager$checkAndUpdateNoticeSendTime$2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                                bool.booleanValue();
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("updateNoticeSendTime fail, recordUid = ");
                                                sb.append(first);
                                                sb.append(", currentUid = ");
                                                sb.append(curUserId);
                                                sb.append(", recordTime = ");
                                                sb.append(jLongValue);
                                                sb.append(", currentTime = ");
                                                sb.append(jLongValue2);
                                                sb.append(", extra = ");
                                                sb.append(str);
                                                ALog.w("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
                                                return Unit.INSTANCE;
                                            }
                                        });
                                        if (z) {
                                            return new Pair(c0uvw, null);
                                        }
                                    } else {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("unreadData.noticeSendTime is null, extra = ");
                                        sb.append(str);
                                        ALog.w("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
                                    }
                                    return new Pair(null, 22);
                                }
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("unreadData verify fail, extra = ");
                            sb2.append(str);
                            ALog.w("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb2));
                            return new Pair(null, 21);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.msg7", "tmsrea5sidbarres1ent4", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("MsgReachSideBarEntranceManager", "toMsgReachSideBarResponseEntity error, extra = " + str + ", " + e);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("unreadData is null, extra = ");
        sb3.append(str);
        ALog.w("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb3));
        return new Pair(null, 21);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJ(C964800b6Z c964800b6Z) throws JSONException {
        List<C1022270cbG> list;
        Integer numValueOf;
        Integer numValueOf2;
        Object next;
        AtomicBoolean atomicBoolean = LJII;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            AccountProxyService.userService().addUserChangeListener((C1022240cbD) LJIILIIL.getValue());
        }
        if (c964800b6Z != null && (list = c964800b6Z.LIZJ) != null && !list.isEmpty()) {
            C0UVW c0uvw = LJI;
            if (c0uvw != null) {
                List<C1022270cbG> list2 = c964800b6Z.LIZJ;
                if (list2 != null) {
                    numValueOf = Integer.valueOf(list2.size());
                } else {
                    numValueOf = null;
                }
                List<C0UVX> listLIZIZ = c0uvw.LIZIZ();
                if (listLIZIZ != null) {
                    numValueOf2 = Integer.valueOf(listLIZIZ.size());
                } else {
                    numValueOf2 = null;
                }
                if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                    List<C1022270cbG> list3 = c964800b6Z.LIZJ;
                    if (list3 != null) {
                        for (C1022270cbG c1022270cbG : list3) {
                            List<C0UVX> listLIZIZ2 = c0uvw.LIZIZ();
                            if (listLIZIZ2 != null) {
                                Iterator<T> it = listLIZIZ2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (Intrinsics.areEqual(((C0UVX) next).LIZJ(), c1022270cbG.LIZLLL())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                C0UVX c0uvx = (C0UVX) next;
                                if (c0uvx == null || !Intrinsics.areEqual(c0uvx.LIZ(), c1022270cbG.LIZJ()) || !Intrinsics.areEqual(c0uvx.LJ(), c1022270cbG.LJ())) {
                                }
                            }
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isUnreadDataUpdated = false, oldUnreadData = ");
                    sb.append(c0uvw);
                    sb.append("\nnewUnreadData = ");
                    sb.append(c964800b6Z);
                    ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
                    ALog.i("MsgReachSideBarEntranceManager", "updateUnreadData failure, unread data and memory unread data are the same");
                    MsgReachMobHelper.LJII("sidebar_notice", false, 102, "unreadData is same", null, null);
                    return;
                }
            }
            LJIL(c964800b6Z, false);
            return;
        }
        ALog.i("MsgReachSideBarEntranceManager", "clearUnreadData");
        LJI = null;
        LJIJ(null);
        LJ = null;
        Iterator it2 = ((CopyOnWriteArrayList) LIZJ).iterator();
        while (it2.hasNext()) {
            InterfaceC1022260cbF interfaceC1022260cbF = (InterfaceC1022260cbF) it2.next();
            MsgReachSideBarEntranceManager msgReachSideBarEntranceManager = LIZIZ;
            ALambdaS548S0200000_23 aLambdaS548S0200000_23 = new ALambdaS548S0200000_23(interfaceC1022260cbF, c964800b6Z, 25);
            msgReachSideBarEntranceManager.getClass();
            LJJ("onComponentChange", aLambdaS548S0200000_23);
        }
        ALog.i("MsgReachSideBarEntranceManager", "updateUnreadData success, unread data is null, clear unread data and hide badge");
        MsgReachMobHelper.LJII("sidebar_notice", false, 101, "unreadData is null", null, null);
    }

    public static void LJJ(String str, Function0 function0) {
        try {
            function0.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.msg7", "trcat1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("MsgReachSideBarEntranceManager", O.C("tryCatch ", str, " error: ", e.getMessage()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0caO] */
    public static void LJIL(final C964800b6Z c964800b6Z, boolean z) {
        Object next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request start, unreadData = ");
        sb.append(c964800b6Z);
        ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
        if (LIZLLL == null) {
            List<C786130Uls> listLIZ = C792260Uvl.LIZ().LIZ();
            if (!TypeIntrinsics.isMutableList(listLIZ)) {
                listLIZ = null;
            }
            LIZLLL = listLIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request, badgeJournalList = ");
            sb2.append(LIZLLL);
            ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb2));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<C1022270cbG> list = c964800b6Z.LIZJ;
        if (list != null) {
            for (C1022270cbG c1022270cbG : list) {
                String strLIZLLL = c1022270cbG.LIZLLL();
                if (strLIZLLL != null) {
                    List<C786130Uls> list2 = LIZLLL;
                    int i = 0;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                C786130Uls c786130Uls = (C786130Uls) next;
                                if (Intrinsics.areEqual(c786130Uls.LIZ, strLIZLLL)) {
                                    long j = c786130Uls.LIZJ;
                                    Long lLIZJ = c1022270cbG.LIZJ();
                                    if (lLIZJ != null && j == lLIZJ.longValue()) {
                                        break;
                                    }
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C786130Uls c786130Uls2 = (C786130Uls) next;
                        if (c786130Uls2 != null) {
                            i = c786130Uls2.LIZIZ;
                        }
                    }
                    linkedHashMap.put(strLIZLLL, new AnonymousClass0877(c1022270cbG.LJ(), c1022270cbG.LIZ(), Integer.valueOf(i), c1022270cbG.LIZJ(), c1022270cbG.LIZIZ()));
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("left_sidebar_notice_info", linkedHashMap);
        linkedHashMap2.put("left_sidebar_notice_source", c964800b6Z.LIZ);
        linkedHashMap2.put("notice_send_time", c964800b6Z.LIZIZ);
        IMsgReachService.l1.LJIIJ(new AbstractC1021500ca1() { // from class: X.0caV
        }, new C1013470cN4(null, 0 == true ? 1 : 0, linkedHashMap2, 0 == true ? 1 : 0, new InterfaceC1021480cZz() { // from class: X.0caO
            @Override // X.InterfaceC1021480cZz
            public final void LIZ() {
                long jLongValue;
                Long l;
                Long l2 = c964800b6Z.LIZIZ;
                long jLongValue2 = 0;
                if (l2 != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                C964800b6Z c964800b6Z2 = MsgReachSideBarEntranceManager.LJFF;
                if (c964800b6Z2 != null && (l = c964800b6Z2.LIZIZ) != null) {
                    jLongValue2 = l.longValue();
                }
                if (jLongValue > jLongValue2) {
                    MsgReachSideBarEntranceManager.LJFF = c964800b6Z;
                }
            }
        }, z, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 971));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJI(X.C0UVW r19, X.C1021060cZJ r20, X.C1021390cZq r21) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachSideBarEntranceManager.LJJI(X.0UVW, X.0cZJ, X.0cZq):void");
    }
}
