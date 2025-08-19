package com.ss.android.ugc.aweme.homepage.tab.mob;

import X.AbstractC21647719h2;
import X.C1044620dBJ;
import X.C1BKW;
import X.C1BN0;
import X.C1BT3;
import X.C1BVQ;
import X.C2208331BOi;
import X.C2209211BRs;
import X.C2248621Csz;
import X.C2386471INm;
import X.C2386491INo;
import X.C2386501INp;
import X.C2386511INq;
import X.C2386521INr;
import X.C2386581INx;
import X.C565630M0g;
import X.C888230YmA;
import X.InterfaceC1234520i7b;
import X.InterfaceC2386531INs;
import X.InterfaceC854610XXs;
import X.InterfaceC884570YgG;
import Y.ACallableS410S0100000_23;
import Y.ACallableS9S1000000_23;
import Y.AObserverS273S0100000_46;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.experiment.HpLastTabStayTimeDelayExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpLaunchKeyPointExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabStayTimeAddColdLaunchExp;
import com.ss.android.ugc.aweme.homepage.tab.ab.HomepageFixEmptyBadgeMobExp;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpEnableMobHpEnterFromExp;
import com.ss.android.ugc.aweme.homepage.tab.mob.Entrance;
import com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachService;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class MainPageMobHelperNewProxy implements C1BT3 {
    public static ActivityStack.OnAppBackGroundListener LIZIZ;
    public static int LJI;
    public static boolean LJII;
    public static C2386581INx LJIIIZ;
    public static C2386471INm LJIIJJI;
    public static String LJIILIIL;
    public static final MainPageMobHelperNewProxy LIZ = new MainPageMobHelperNewProxy();
    public static final Map<String, C2386511INq> LIZJ = new LinkedHashMap();
    public static final Map<String, C1BVQ> LIZLLL = new LinkedHashMap();
    public static final Map<String, Long> LJ = new LinkedHashMap();
    public static final Map<Integer, C2386501INp> LJFF = new LinkedHashMap();
    public static String LJIIIIZZ = "";
    public static final C2386491INo LJIIJ = new InterfaceC1234520i7b() { // from class: X.1INo
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0496  */
        /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v121, types: [T, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v41, types: [T, java.lang.Object] */
        @Override // X.InterfaceC1234520i7b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJLLLLLL(final java.lang.String r58, final X.C14ED r59) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 1390
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2386491INo.LJLLLLLL(java.lang.String, X.14ED):void");
        }
    };
    public static boolean LJIIL = true;

    public static void LJIILIIL() {
        Keva keva = C2208331BOi.LIZ;
        final AFLambdaS407S0000000_48 callback = AFLambdaS407S0000000_48.get$arr$(59);
        Intrinsics.checkNotNullParameter(callback, "callback");
        String string = C2208331BOi.LIZ.getString("tab_stay_time_list", "");
        if (string == null || string.length() == 0) {
            callback.invoke(CollectionsKt__CollectionsKt.emptyList());
        }
        Task.callInBackground(new ACallableS9S1000000_23(string, 2)).continueWith(new Continuation() { // from class: X.02eB
            /* JADX WARN: Multi-variable type inference failed */
            @Override // bolts.Continuation
            public final Object then(Task task) {
                Function1<List<? extends Map<String, String>>, Unit> function1 = callback;
                Object result = task.getResult();
                Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                function1.invoke(result);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b A[PHI: r10
      0x002b: PHI (r10v4 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String) binds: [B:10:0x0029, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033 A[PHI: r10
      0x0033: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:10:0x0029, B:12:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037 A[PHI: r10 r11
      0x0037: PHI (r10v1 java.lang.String) = (r10v3 java.lang.String), (r10v4 java.lang.String) binds: [B:14:0x0035, B:12:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r11v0 java.lang.String) = (r11v2 java.lang.String), (r11v3 java.lang.String) binds: [B:14:0x0035, B:12:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C1BT3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() {
        /*
            r39 = this;
            java.util.Map<java.lang.Integer, X.1INp> r0 = com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy.LJFF
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r7 = r0.iterator()
        Lc:
            boolean r0 = r7.hasNext()
            r12 = 0
            if (r0 == 0) goto La1
            java.lang.Object r1 = r7.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            android.os.Bundle r4 = X.C1BR0.LIZ
            java.lang.String r36 = "landing"
            if (r4 == 0) goto L27
            java.lang.String r0 = "enter_from"
            java.lang.String r10 = r4.getString(r0)
            if (r10 != 0) goto L2b
        L27:
            r10 = r36
            if (r4 == 0) goto L33
        L2b:
            java.lang.String r0 = "enter_method"
            java.lang.String r11 = r4.getString(r0)
            if (r11 != 0) goto L37
        L33:
            r11 = r36
            if (r4 == 0) goto L41
        L37:
            java.lang.String r0 = "hp_landing_stg_id"
            java.lang.String r0 = r4.getString(r0)
            if (r0 == 0) goto L41
            r36 = r0
        L41:
            com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy r3 = com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy.LIZ
            java.lang.Object r8 = r1.getValue()
            X.1INp r8 = (X.C2386501INp) r8
            X.1INs r0 = X.C2386521INr.LIZ
            java.lang.Object r0 = r1.getValue()
            X.1INp r0 = (X.C2386501INp) r0
            java.lang.String r6 = r0.LIZ
            com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent r5 = com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent.EVENT_ENTER_HOMEPAGE_TAB
            X.1BKW r2 = new X.1BKW
            java.lang.Object r0 = r1.getValue()
            X.1INp r0 = (X.C2386501INp) r0
            java.lang.String r1 = r0.LJI
            boolean r0 = com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy.LJII
            r2.<init>(r10, r11, r1, r0)
            java.util.Map r35 = X.C2386521INr.LJIILIIL(r6, r5, r2)
            r9 = 0
            r19 = 0
            r38 = -335544327(0xffffffffebfffff9, float:-6.1896976E26)
            r13 = r12
            r14 = r9
            r15 = r12
            r16 = r12
            r17 = r9
            r18 = r12
            r21 = r9
            r22 = r19
            r24 = r12
            r25 = r9
            r26 = r9
            r27 = r9
            r28 = r9
            r29 = r9
            r30 = r12
            r31 = r19
            r33 = r9
            r34 = r9
            r37 = r9
            X.1INp r2 = X.C2386501INp.LIZ(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r33, r34, r35, r36, r37, r38)
            X.1INs r0 = X.C2386521INr.LIZ
            java.util.Map r1 = r0.LJJIJ(r4)
            r0 = 0
            r3.LJIIJ(r2, r1, r0, r12)
            goto Lc
        La1:
            java.util.Map<java.lang.Integer, X.1INp> r0 = com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy.LJFF
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            r0 = 0
            X.C1BR0.LIZ = r0
            com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy.LJII = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy.LJI():void");
    }

    @Override // X.C1BT3
    public final void LJII(String str) {
        LJIIIZ = new C2386581INx(1, str, null, 6000L);
    }

    public static boolean LJIILJJIL(String str) {
        InterfaceC854610XXs interfaceC854610XXs;
        String currentTabId;
        ITopTabAbility topTabAbility;
        String strCurrentShowTab;
        if (!Intrinsics.areEqual(str, "homepage_home") || ((topTabAbility = EzHomePage.getTopTabAbility()) != null && (strCurrentShowTab = topTabAbility.currentShowTab()) != null && strCurrentShowTab.length() != 0)) {
            if (Intrinsics.areEqual(str, "homepage_hot_container")) {
                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                if (topTabAbility2 == null || (interfaceC854610XXs = (InterfaceC854610XXs) topTabAbility2.getTabAbility(InterfaceC854610XXs.class)) == null || (currentTabId = interfaceC854610XXs.getCurrentTabId()) == null || currentTabId.length() == 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    @Override // X.C1BT3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.homepage.tab.mob.Entrance r5) {
        /*
            r4 = this;
            java.lang.String r0 = "entrance"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r1 == 0) goto L45
            java.lang.String r0 = r1.currentShowTab()
            java.lang.String r2 = "homepage_home"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r1 == 0) goto L45
            X.1INs r0 = X.C2386521INr.LIZ
            java.lang.String r0 = r1.currentShowTab()
            java.lang.String r3 = X.C2386521INr.LIZLLL(r0, r2)
            if (r3 != 0) goto L2d
            java.lang.String r3 = r1.currentShowTab()
        L2d:
            X.1INm r2 = new X.1INm
            if (r3 != 0) goto L33
            java.lang.String r3 = ""
        L33:
            long r0 = java.lang.System.currentTimeMillis()
            r2.<init>(r5, r3, r0)
            com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy.LJIIJJI = r2
            r0 = 0
            com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy.LJIIL = r0
            return
        L40:
            java.lang.String r3 = r1.currentShowTab()
            goto L2d
        L45:
            r3 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy.LIZJ(com.ss.android.ugc.aweme.homepage.tab.mob.Entrance):void");
    }

    @Override // X.C1BT3
    public final void LIZLLL(int i) {
        if (LJIIL) {
            return;
        }
        C2386471INm c2386471INm = LJIIJJI;
        if (c2386471INm != null) {
            if (i == 3 && !c2386471INm.LIZ.isMPFResumeMeansEntranceLeave()) {
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("entrance_id", c2386471INm.LIZ.getMobString());
            eventMapBuilderNewBuilder.appendParam("tab_id", c2386471INm.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - c2386471INm.LIZJ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_entrance_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy", "com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy", "mobEntranceTimeEvent", "(I)V", "0");
            LJIIL = true;
        }
        if (i != 1) {
            LJIIJJI = null;
        }
    }

    @Override // X.C1BT3
    public final void LLFFF(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.kf1(LJIIJ);
        }
        LJIILIIL = C2209211BRs.LIZ(activity).d.LIZJ("page_root");
        AbstractC21647719h2.w.getClass();
        C565630M0g.LIZ(activity).ul1(activity, new AObserverS273S0100000_46(activity, 25));
        if (LIZIZ == null) {
            ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.1INn
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppBackground() throws JSONException {
                    C2386511INq c2386511INqLIZ;
                    MainPageMobHelperNewProxy mainPageMobHelperNewProxy = MainPageMobHelperNewProxy.LIZ;
                    mainPageMobHelperNewProxy.getClass();
                    List eventList = MainPageMobHelperNewProxy.LJIIL("root", "background");
                    mainPageMobHelperNewProxy.LIZLLL(1);
                    if (HpTabStayTimeAddColdLaunchExp.LIZ()) {
                        Keva keva = C2208331BOi.LIZ;
                        Intrinsics.checkNotNullParameter(eventList, "eventList");
                        if (((Boolean) HpLastTabStayTimeDelayExp.LIZ.getValue()).booleanValue()) {
                            Task.callInBackground(new ACallableS410S0100000_23(eventList, 17));
                        } else {
                            GsonUtil.LIZ.getClass();
                            C2208331BOi.LIZ.storeStringJustDisk("tab_stay_time_list", GsonUtil.LIZIZ(eventList));
                        }
                        for (Map.Entry entry : ((LinkedHashMap) MainPageMobHelperNewProxy.LIZJ).entrySet()) {
                            Map<String, C2386511INq> map = MainPageMobHelperNewProxy.LIZJ;
                            Object key = entry.getKey();
                            C2386511INq c2386511INq = (C2386511INq) entry.getValue();
                            if (c2386511INq != null) {
                                c2386511INqLIZ = C2386511INq.LIZ(c2386511INq, null, null, null, 0L, 0, null, 0L, null, 0L, 0, null, null, null, null, 0, 0, System.currentTimeMillis(), 0L, null, null, null, null, 33423359);
                            } else {
                                c2386511INqLIZ = null;
                            }
                            map.put(key, c2386511INqLIZ);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppForeground() {
                    C2386471INm c2386471INm;
                    long jCurrentTimeMillis;
                    MainPageMobHelperNewProxy.LIZ.getClass();
                    for (Map.Entry entry : ((LinkedHashMap) MainPageMobHelperNewProxy.LIZJ).entrySet()) {
                        C2386511INq c2386511INq = (C2386511INq) entry.getValue();
                        if (c2386511INq == null) {
                            break;
                        }
                        if (HpTabStayTimeAddColdLaunchExp.LIZ()) {
                            jCurrentTimeMillis = c2386511INq.LJIJ + (System.currentTimeMillis() - c2386511INq.LJIIZILJ);
                        } else {
                            jCurrentTimeMillis = 0;
                        }
                        MainPageMobHelperNewProxy.LIZJ.put(entry.getKey(), C2386511INq.LIZ(c2386511INq, null, null, null, System.currentTimeMillis(), 0, null, 0L, null, 0L, 0, null, null, null, null, 0, 0, 0L, jCurrentTimeMillis, null, null, null, null, 33292279));
                    }
                    MainPageMobHelperNewProxy.LIZ.getClass();
                    C2386471INm c2386471INm2 = MainPageMobHelperNewProxy.LJIIJJI;
                    if (c2386471INm2 != null) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        Entrance entrance = c2386471INm2.LIZ;
                        String tabId = c2386471INm2.LIZIZ;
                        Intrinsics.checkNotNullParameter(entrance, "entrance");
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        c2386471INm = new C2386471INm(entrance, tabId, jCurrentTimeMillis2);
                    } else {
                        c2386471INm = null;
                    }
                    MainPageMobHelperNewProxy.LJIIJJI = c2386471INm;
                    MainPageMobHelperNewProxy.LJIIL = false;
                }
            };
            LIZIZ = onAppBackGroundListener;
            ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
        }
        if (HpTabStayTimeAddColdLaunchExp.LIZ()) {
            if (((Boolean) HpLastTabStayTimeDelayExp.LIZ.getValue()).booleanValue() && ((Boolean) HpLaunchKeyPointExp.LIZ.getValue()).booleanValue()) {
                CopyOnWriteArrayList<InterfaceC884570YgG> copyOnWriteArrayList = C888230YmA.LIZ;
                C888230YmA.LIZ.add(new InterfaceC884570YgG() { // from class: X.1INy
                    @Override // X.InterfaceC884570YgG
                    public final /* synthetic */ void LIZ() {
                    }

                    @Override // X.InterfaceC884570YgG
                    public final void LIZIZ(boolean z) {
                        if (z) {
                            MainPageMobHelperNewProxy.LIZ.getClass();
                            MainPageMobHelperNewProxy.LJIILIIL();
                        } else {
                            ThreadUtils.LIZJ(5000L, new Runnable() { // from class: X.1INz
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    MainPageMobHelperNewProxy.LIZ.getClass();
                                    MainPageMobHelperNewProxy.LJIILIIL();
                                }
                            });
                        }
                    }
                });
                return;
            }
            LJIILIIL();
        }
    }

    @Override // X.C1BT3
    public final void LJ(String landBy, boolean z) {
        Intrinsics.checkNotNullParameter(landBy, "landBy");
        LJII = z;
        LJIIIIZZ = landBy;
    }

    @Override // X.C1BT3
    public final void LJFF(String str, String str2) {
        LJIIIZ = new C2386581INx(2, str, str2, 5000L);
    }

    public static void LJIIIZ(EventMapBuilder eventMapBuilder, TabRouteConfig tabRouteConfig) {
        String str;
        String str2;
        String str3;
        String str4 = null;
        if (tabRouteConfig != null) {
            str = tabRouteConfig.c;
        } else {
            str = null;
        }
        eventMapBuilder.appendParam("hp_route_cid", str);
        if (((Boolean) HpEnableMobHpEnterFromExp.LIZ.getValue()).booleanValue()) {
            if (tabRouteConfig != null) {
                str2 = tabRouteConfig.a;
            } else {
                str2 = null;
            }
            eventMapBuilder.appendParam("hp_enter_from", str2);
            if (tabRouteConfig != null) {
                str3 = tabRouteConfig.b;
            } else {
                str3 = null;
            }
            eventMapBuilder.appendParam("hp_enter_method", str3);
        }
        if (tabRouteConfig != null) {
            str4 = tabRouteConfig.e;
        }
        eventMapBuilder.appendParam("hp_route_uri", str4);
    }

    public static List LJIIL(String parentTabId, String reportReason) throws JSONException {
        long jLongValue;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        Intrinsics.checkNotNullParameter(reportReason, "reportReason");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2386511INq c2386511INq = (C2386511INq) ((LinkedHashMap) LIZJ).get(parentTabId);
        if (c2386511INq != null) {
            Long l = (Long) ((LinkedHashMap) LJ).get(c2386511INq.LIZ);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("tab_id", c2386511INq.LIZ);
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis - c2386511INq.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("parent_tab", parentTabId);
            eventMapBuilderNewBuilder.appendParam("enter_from", c2386511INq.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("enter_method", c2386511INq.LIZJ);
            eventMapBuilderNewBuilder.appendParam("hp_landing_stg_id", c2386511INq.LJJ);
            eventMapBuilderNewBuilder.appendParam("report_reason", reportReason);
            eventMapBuilderNewBuilder.appendParam("has_red_dot", c2386511INq.LJ);
            eventMapBuilderNewBuilder.appendParam("dot_id", c2386511INq.LJFF);
            eventMapBuilderNewBuilder.appendParam("last_dot_time", c2386511INq.LJI);
            eventMapBuilderNewBuilder.appendParam("bubble_id", c2386511INq.LJII);
            eventMapBuilderNewBuilder.appendParam("bubble_type", c2386511INq.LJIIIIZZ);
            eventMapBuilderNewBuilder.appendParam("last_bubble_time", c2386511INq.LJIIIZ);
            eventMapBuilderNewBuilder.appendParam("has_foreignization", c2386511INq.LJIIJ);
            eventMapBuilderNewBuilder.appendParam("foreignization_type", c2386511INq.LJIIJJI);
            eventMapBuilderNewBuilder.appendParam("tab_order", c2386511INq.LJIILL);
            eventMapBuilderNewBuilder.appendParam("hp_anchor_order", c2386511INq.LJIILLIIL);
            if (HpTabStayTimeAddColdLaunchExp.LIZ()) {
                eventMapBuilderNewBuilder.appendParam("hp_enter_timestamp", jLongValue);
                long j = jCurrentTimeMillis - jLongValue;
                eventMapBuilderNewBuilder.appendParam("hp_total_duration", j - c2386511INq.LJIJ);
                eventMapBuilderNewBuilder.appendParam("hp_absolute_duration", j);
                int i = c2386511INq.LJIJI + 1;
                c2386511INq.LJIJI = i;
                eventMapBuilderNewBuilder.appendParam("hp_session_number", i);
            }
            MainPageMobHelperNewProxy mainPageMobHelperNewProxy = LIZ;
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            TabRouteConfig tabRouteConfig = c2386511INq.LJJI;
            mainPageMobHelperNewProxy.getClass();
            LJIIIZ(eventMapBuilderNewBuilder, tabRouteConfig);
            if (((Boolean) HomepageFixEmptyBadgeMobExp.LIZ.getValue()).booleanValue()) {
                eventMapBuilderNewBuilder.appendParam("dot_text", c2386511INq.LJIIL);
                eventMapBuilderNewBuilder.appendParam("hp_dot_num", c2386511INq.LJIILIIL);
                eventMapBuilderNewBuilder.appendParam("dot_type", c2386511INq.LJIILJJIL);
            } else {
                C1044620dBJ.LIZ("dot_text", c2386511INq.LJIIL, eventMapBuilderNewBuilder);
                C1044620dBJ.LIZ("hp_dot_num", c2386511INq.LJIILIIL, eventMapBuilderNewBuilder);
                C1044620dBJ.LIZ("dot_type", c2386511INq.LJIILJJIL, eventMapBuilderNewBuilder);
            }
            Set set = CollectionsKt___CollectionsKt.toSet(eventMapBuilderNewBuilder.builder().keySet());
            Map<String, String> map2 = c2386511INq.LJIL;
            if (map2 != null && !map2.isEmpty() && (map = c2386511INq.LJIL) != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    MainPageMobHelperNewProxy mainPageMobHelperNewProxy2 = LIZ;
                    String key = entry.getKey();
                    String value = entry.getValue();
                    mainPageMobHelperNewProxy2.getClass();
                    LIZIZ(eventMapBuilderNewBuilder, set, key, value);
                }
            }
            MainPageMobHelperNewProxy mainPageMobHelperNewProxy3 = LIZ;
            Map<String, Object> map3 = c2386511INq.LJIJJ;
            Map<String, Object> map4 = c2386511INq.LJIJJLI;
            mainPageMobHelperNewProxy3.getClass();
            LIZ(eventMapBuilderNewBuilder, "mobTabStayTimeEvent", set, map3, map4);
            InterfaceC2386531INs interfaceC2386531INs = C2386521INr.LIZ;
            String tabId = c2386511INq.LIZ;
            C1BKW c1bkw = new C1BKW(c2386511INq.LIZIZ, c2386511INq.LIZJ, parentTabId, LJII);
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Map<String, String> extraWhenTabStayTimeMob = C2386521INr.LIZ.getExtraWhenTabStayTimeMob(tabId, c1bkw);
            if (extraWhenTabStayTimeMob != null) {
                for (Map.Entry<String, String> entry2 : extraWhenTabStayTimeMob.entrySet()) {
                    MainPageMobHelperNewProxy mainPageMobHelperNewProxy4 = LIZ;
                    String key2 = entry2.getKey();
                    String value2 = entry2.getValue();
                    mainPageMobHelperNewProxy4.getClass();
                    LIZIZ(eventMapBuilderNewBuilder, set, key2, value2);
                }
            }
            ArrayList arrayList = new ArrayList();
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_tab_stay_time", mapBuilder, "com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy", "com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy", "mobTabStayTimeEvent", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "0");
            Intrinsics.checkNotNull(mapBuilder);
            arrayList.add(mapBuilder);
            if (((LinkedHashMap) LIZJ).get(c2386511INq.LIZ) != null) {
                MainPageMobHelperNewProxy mainPageMobHelperNewProxy5 = LIZ;
                String str = c2386511INq.LIZ;
                mainPageMobHelperNewProxy5.getClass();
                arrayList.addAll(LJIIL(str, reportReason));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILL(X.C2386511INq r44, java.lang.String r45) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy.LJIILL(X.1INq, java.lang.String):void");
    }

    public static void LIZIZ(EventMapBuilder eventMapBuilder, Set set, String str, Object obj) {
        if (set.contains(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hpb_");
            sb.append(str);
            eventMapBuilder.appendParam(StringBuilderCache.release(sb), obj);
            return;
        }
        eventMapBuilder.appendParam(str, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f A[PHI: r12
      0x005f: PHI (r12v4 java.lang.String) = (r12v0 java.lang.String), (r12v5 java.lang.String) binds: [B:17:0x005d, B:15:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067 A[PHI: r12
      0x0067: PHI (r12v3 java.lang.String) = (r12v0 java.lang.String), (r12v4 java.lang.String) binds: [B:17:0x005d, B:19:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b A[PHI: r12 r13
      0x006b: PHI (r12v1 java.lang.String) = (r12v3 java.lang.String), (r12v4 java.lang.String) binds: [B:21:0x0069, B:19:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r13v0 java.lang.String) = (r13v2 java.lang.String), (r13v3 java.lang.String) binds: [B:21:0x0069, B:19:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C1BT3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.String r42, java.lang.String r43, java.lang.String r44, boolean r45) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy.LJIIIIZZ(java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02e2  */
    /* JADX WARN: Type inference failed for: r0v64, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v71, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v80, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(final X.C2386501INp r14, final java.util.Map<java.lang.String, ? extends java.lang.Object> r15, final boolean r16, final boolean r17) {
        /*
            Method dump skipped, instructions count: 843
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy.LJIIJ(X.1INp, java.util.Map, boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0219  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(X.C2386501INp r44, java.util.Map<java.lang.String, ? extends java.lang.Object> r45, boolean r46, boolean r47) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy.LJIIJJI(X.1INp, java.util.Map, boolean, boolean):void");
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, String str, Set set, Map map, Map map2) throws JSONException {
        if (eventMapBuilder.builder().containsKey(MiPushMessage.KEY_EXTRA)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" 埋点存在 EXTRA 字段冲突");
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (MsgReachFrameConfigAB.LIZ()) {
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    C2248621Csz c2248621Csz = IMsgReachService.l1;
                    if (!c2248621Csz.LJIIIIZZ().contains(entry.getKey()) && !c2248621Csz.LJIIL().contains(entry.getKey())) {
                        MainPageMobHelperNewProxy mainPageMobHelperNewProxy = LIZ;
                        String str2 = (String) entry.getKey();
                        Object value = entry.getValue();
                        mainPageMobHelperNewProxy.getClass();
                        LIZIZ(eventMapBuilder, set, str2, value);
                    } else {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map2 != null) {
                for (Map.Entry entry2 : map2.entrySet()) {
                    C2248621Csz c2248621Csz2 = IMsgReachService.l1;
                    if (!c2248621Csz2.LJIIIIZZ().contains(entry2.getKey()) && !c2248621Csz2.LJIIL().contains(entry2.getKey())) {
                        MainPageMobHelperNewProxy mainPageMobHelperNewProxy2 = LIZ;
                        String str3 = (String) entry2.getKey();
                        Object value2 = entry2.getValue();
                        mainPageMobHelperNewProxy2.getClass();
                        LIZIZ(eventMapBuilder, set, str3, value2);
                    } else {
                        jSONObject.put((String) entry2.getKey(), entry2.getValue());
                    }
                }
            }
        }
        eventMapBuilder.appendParam(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }
}
