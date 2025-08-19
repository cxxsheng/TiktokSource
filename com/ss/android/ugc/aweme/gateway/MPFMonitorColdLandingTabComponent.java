package com.ss.android.ugc.aweme.gateway;

import X.C039G;
import X.C0O4K;
import X.C1100704Cc;
import X.C1BN0;
import X.C1BN2;
import X.C788130Up6;
import X.C888230YmA;
import X.C973130bK0;
import X.C973240bKB;
import X.C973310bKI;
import X.InterfaceC1234520i7b;
import X.InterfaceC2244681Cmd;
import X.InterfaceC884570YgG;
import X.InterfaceC973140bK1;
import X.InterfaceC973150bK2;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.gateway.MPFMonitorColdLandingTabComponent;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.gateway.experiment.HpColdLaunchCheckLandingDelayTime;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class MPFMonitorColdLandingTabComponent extends ViewBaseComponent<ViewModel> implements InterfaceC973140bK1 {
    public static boolean k;
    public static C973240bKB l;

    /* renamed from: m, reason: collision with root package name */
    public static C973240bKB f10316m;
    public static final /* synthetic */ Collection n;
    public boolean i;
    public final Map<String, C973240bKB> d = new LinkedHashMap();
    public final Map<String, C973240bKB> e = new LinkedHashMap();
    public String f = "";
    public final CopyOnWriteArrayList<InterfaceC973150bK2> g = new CopyOnWriteArrayList<>();
    public final C973310bKI h = new InterfaceC1234520i7b() { // from class: X.0bKI
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            C973240bKB c973240bKB = new C973240bKB(tabId, (TabRouteConfig) ((LinkedHashMap) C1BNC.LIZ).get(tabId), C2386521INr.LIZ.LJJIJIL());
            if (otherTabChangeInfo.LJ && !this.a.d.containsKey(otherTabChangeInfo.LIZLLL)) {
                this.a.d.put(otherTabChangeInfo.LIZLLL, c973240bKB);
            }
            this.a.e.put(otherTabChangeInfo.LIZLLL, c973240bKB);
        }
    };
    public int j = -1;

    static {
        ArrayList arrayList = new ArrayList(1);
        n = arrayList;
        arrayList.add(new C0O4K(201, -99999, State.ON_VIEW_CREATED, false, "onCreateView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), n);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFMonitorColdLandingTabComponent";
    }

    public final void LLIIIL() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (l != null && f10316m != null) {
            boolean zBooleanValue = true;
            Boolean boolValueOf = null;
            if (!this.i) {
                this.i = true;
                C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
                if (mPFTabChangeAbility != null) {
                    mPFTabChangeAbility.bH0(this.h);
                }
            }
            C973240bKB firstTabInfo = l;
            Intrinsics.checkNotNull(firstTabInfo);
            C973240bKB secondTabInfo = f10316m;
            Intrinsics.checkNotNull(secondTabInfo);
            Intrinsics.checkNotNullParameter(firstTabInfo, "firstTabInfo");
            Intrinsics.checkNotNullParameter(secondTabInfo, "secondTabInfo");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("hp_first_tab_id", firstTabInfo.LIZ);
                jSONObject.put("hp_first_top_tab_id", firstTabInfo.LIZLLL);
                jSONObject.put("hp_first_bottom_tab_id", firstTabInfo.LJ);
                jSONObject.put("hp_first_duration_since_launch", firstTabInfo.LIZJ);
                TabRouteConfig tabRouteConfig = firstTabInfo.LIZIZ;
                String str9 = "";
                if (tabRouteConfig == null || (str = tabRouteConfig.c) == null) {
                    str = "";
                }
                jSONObject.put("hp_first_route_cid", str);
                TabRouteConfig tabRouteConfig2 = firstTabInfo.LIZIZ;
                if (tabRouteConfig2 == null || (str2 = tabRouteConfig2.b) == null) {
                    str2 = "";
                }
                jSONObject.put("hp_first_enter_method", str2);
                TabRouteConfig tabRouteConfig3 = firstTabInfo.LIZIZ;
                if (tabRouteConfig3 == null || (str3 = tabRouteConfig3.a) == null) {
                    str3 = "";
                }
                jSONObject.put("hp_first_enter_from", str3);
                TabRouteConfig tabRouteConfig4 = firstTabInfo.LIZIZ;
                if (tabRouteConfig4 == null || (str4 = tabRouteConfig4.e) == null) {
                    str4 = "";
                }
                jSONObject.put("hp_first_extra_info", str4);
                jSONObject.put("hp_second_tab_id", secondTabInfo.LIZ);
                jSONObject.put("hp_second_top_tab_id", secondTabInfo.LIZLLL);
                jSONObject.put("hp_second_bottom_tab_id", secondTabInfo.LJ);
                jSONObject.put("hp_second_duration_since_launch", secondTabInfo.LIZJ);
                TabRouteConfig tabRouteConfig5 = secondTabInfo.LIZIZ;
                if (tabRouteConfig5 == null || (str5 = tabRouteConfig5.c) == null) {
                    str5 = "";
                }
                jSONObject.put("hp_second_route_cid", str5);
                TabRouteConfig tabRouteConfig6 = secondTabInfo.LIZIZ;
                if (tabRouteConfig6 == null || (str6 = tabRouteConfig6.b) == null) {
                    str6 = "";
                }
                jSONObject.put("hp_second_enter_method", str6);
                TabRouteConfig tabRouteConfig7 = secondTabInfo.LIZIZ;
                if (tabRouteConfig7 == null || (str7 = tabRouteConfig7.a) == null) {
                    str7 = "";
                }
                jSONObject.put("hp_second_enter_from", str7);
                TabRouteConfig tabRouteConfig8 = secondTabInfo.LIZIZ;
                if (tabRouteConfig8 != null && (str8 = tabRouteConfig8.e) != null) {
                    str9 = str8;
                }
                jSONObject.put("hp_second_extra_info", str9);
                jSONObject.put("hp_delay_check_time", ((Number) HpColdLaunchCheckLandingDelayTime.LIZ.getValue()).longValue());
                LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
                if (mainActivityLifecycleOwner != null) {
                    C788130Up6.LIZ.getClass();
                    InterfaceC2244681Cmd interfaceC2244681Cmd = (InterfaceC2244681Cmd) C788130Up6.LJFF(InterfaceC2244681Cmd.class, mainActivityLifecycleOwner);
                    if (interfaceC2244681Cmd != null) {
                        boolValueOf = Boolean.valueOf(interfaceC2244681Cmd.FO());
                    }
                    if (boolValueOf != null) {
                        zBooleanValue = boolValueOf.booleanValue();
                    }
                    jSONObject.put("hp_is_direct_start_homepage", zBooleanValue);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gateway.TabGatewayMob", "onTabColdLaunchEnterTabInfo", "java/lang/Throwable", ProfileManager.VERSION);
            }
            C1BN2.LIZIZ.LIZ("TabColdLandingErrorMonitor", "report hp_cold_launch_first_landing_tab: " + jSONObject);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_cold_launch_first_landing_tab", jSONObject, "com.ss.android.ugc.aweme.gateway.TabGatewayMob", "com.ss.android.ugc.aweme.gateway.TabGatewayMob", "onTabColdLaunchEnterTabInfo", "(Lcom/ss/android/ugc/aweme/gateway/ColdLandingTabInfo;Lcom/ss/android/ugc/aweme/gateway/ColdLandingTabInfo;)V", "0");
            Iterator<InterfaceC973150bK2> it = this.g.iterator();
            while (it.hasNext()) {
                InterfaceC973150bK2 next = it.next();
                C973240bKB c973240bKB = l;
                Intrinsics.checkNotNull(c973240bKB);
                C973240bKB c973240bKB2 = f10316m;
                Intrinsics.checkNotNull(c973240bKB2);
                next.LIZ(c973240bKB, c973240bKB2);
            }
            this.g.clear();
        }
    }

    @Override // X.InterfaceC973140bK1
    public final void BL(C973130bK0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C973240bKB c973240bKB = l;
        if (c973240bKB != null && f10316m != null) {
            Intrinsics.checkNotNull(c973240bKB);
            C973240bKB c973240bKB2 = f10316m;
            Intrinsics.checkNotNull(c973240bKB2);
            listener.LIZ(c973240bKB, c973240bKB2);
            return;
        }
        this.g.add(listener);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        if (k) {
            return;
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC973140bK1.class, this, activity);
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.kf1(this.h);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        int iHashCode;
        String strCurrentShowTab;
        super.run(i, state, bundle, c039g, z);
        if (i == 201 && !k) {
            k = true;
            LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
            if (mainActivityLifecycleOwner != null) {
                iHashCode = mainActivityLifecycleOwner.hashCode();
            } else {
                iHashCode = -1;
            }
            this.j = iHashCode;
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
                strCurrentShowTab = "unknown_tab";
            }
            this.f = strCurrentShowTab;
            C1BN2 c1bn2 = C1BN2.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observeEnterTabInfo: lifecycleHashCode=");
            sb.append(this.j);
            sb.append(", landingBottomTabId=");
            sb.append(this.f);
            c1bn2.LIZLLL("MPFMonitorColdLandingTabComponent", StringBuilderCache.release(sb));
            CopyOnWriteArrayList<InterfaceC884570YgG> copyOnWriteArrayList = C888230YmA.LIZ;
            C888230YmA.LIZ.add(new InterfaceC884570YgG() { // from class: X.0bKF
                @Override // X.InterfaceC884570YgG
                public final void LIZ() {
                    final MPFMonitorColdLandingTabComponent mPFMonitorColdLandingTabComponent = this.LIZ;
                    ThreadUtils.LIZJ(((Number) HpColdLaunchCheckLandingDelayTime.LIZ.getValue()).longValue(), new Runnable() { // from class: X.0bKD
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Type inference failed for: r3v1, types: [T, X.0bKB] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            String strRQ;
                            String strCurrentShowTab2;
                            String strCurrentShowTab3;
                            LifecycleOwner mainActivityLifecycleOwner2 = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
                            if (mainActivityLifecycleOwner2 != null && mPFMonitorColdLandingTabComponent.j == mainActivityLifecycleOwner2.hashCode()) {
                                final MPFMonitorColdLandingTabComponent mPFMonitorColdLandingTabComponent2 = mPFMonitorColdLandingTabComponent;
                                mPFMonitorColdLandingTabComponent2.getClass();
                                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                                if (bottomTabAbility2 != null) {
                                    strRQ = bottomTabAbility2.rQ();
                                } else {
                                    strRQ = null;
                                }
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                if (strRQ != null && strRQ.length() != 0) {
                                    ?? r3 = (C973240bKB) ((LinkedHashMap) mPFMonitorColdLandingTabComponent2.e).get(C1BTA.LIZIZ.LJJII(strRQ));
                                    objectRef.element = r3;
                                    if (r3 != 0) {
                                        IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
                                        String str = "";
                                        if (bottomTabAbility3 == null || (strCurrentShowTab2 = bottomTabAbility3.currentShowTab()) == null) {
                                            strCurrentShowTab2 = "";
                                        }
                                        r3.LJ = strCurrentShowTab2;
                                        if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_home")) {
                                            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                                            if (topTabAbility != null && (strCurrentShowTab3 = topTabAbility.currentShowTab()) != null) {
                                                str = strCurrentShowTab3;
                                            }
                                            r3.LIZLLL = str;
                                        }
                                    }
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("currentTabId: ");
                                sb2.append(strRQ);
                                sb2.append(", tabInfoMap: ");
                                sb2.append(mPFMonitorColdLandingTabComponent2.e);
                                final String strRelease = StringBuilderCache.release(sb2);
                                ThreadUtils.LIZJ(5000L, new Runnable() { // from class: X.0bKG
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final Ref.ObjectRef<C973240bKB> objectRef2 = objectRef;
                                        final String str2 = strRelease;
                                        final MPFMonitorColdLandingTabComponent mPFMonitorColdLandingTabComponent3 = mPFMonitorColdLandingTabComponent2;
                                        C978540bSj.LIZ(new Runnable() { // from class: X.0bKE
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                boolean z2 = MPFMonitorColdLandingTabComponent.k;
                                                C973240bKB c973240bKB = objectRef2.element;
                                                MPFMonitorColdLandingTabComponent.f10316m = c973240bKB;
                                                if (c973240bKB == null) {
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("handleSecondTabEnterInfo secondEnterTabInfo is null! ");
                                                    sb3.append(str2);
                                                    String strRelease2 = StringBuilderCache.release(sb3);
                                                    C1BN2.LIZIZ.LIZ("MPFMonitorColdLandingTabComponent", strRelease2);
                                                    Ensure.ensureNotReachHere("HomeSideBar", new Throwable(strRelease2), "secondEnterTabInfo == null", (Map<String, String>) MapsKt__MapsKt.emptyMap());
                                                }
                                                C1BN2 c1bn22 = C1BN2.LIZIZ;
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("handleSecondTabEnterInfo end, secondEnterTabInfo: ");
                                                sb4.append(MPFMonitorColdLandingTabComponent.f10316m);
                                                sb4.append(", ");
                                                sb4.append(str2);
                                                c1bn22.LIZLLL("MPFMonitorColdLandingTabComponent", StringBuilderCache.release(sb4));
                                                mPFMonitorColdLandingTabComponent3.LLIIIL();
                                            }
                                        }, "MPFMonitorColdLandingTabComponent-handleSecondTabEnterInfo").LIZ();
                                    }
                                });
                                return;
                            }
                            C1BN2.LIZIZ.LIZ("MPFMonitorColdLandingTabComponent", "onFirstWindowFocusChanged delayTask discarded because of lifecycleHashCode changes");
                        }
                    });
                }

                @Override // X.InterfaceC884570YgG
                public final void LIZIZ(boolean z2) {
                    final MPFMonitorColdLandingTabComponent mPFMonitorColdLandingTabComponent = this.LIZ;
                    ThreadUtils.LIZJ(5000L, new Runnable() { // from class: X.0bKH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final MPFMonitorColdLandingTabComponent mPFMonitorColdLandingTabComponent2 = mPFMonitorColdLandingTabComponent;
                            C978540bSj.LIZ(new Runnable() { // from class: X.0bKC
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z3;
                                    C973240bKB c973240bKB;
                                    String str;
                                    C973240bKB c973240bKB2;
                                    LifecycleOwner mainActivityLifecycleOwner2 = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
                                    if (mainActivityLifecycleOwner2 != null && mPFMonitorColdLandingTabComponent2.j == mainActivityLifecycleOwner2.hashCode()) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (!z3) {
                                        C1BN2.LIZIZ.LIZ("MPFMonitorColdLandingTabComponent", "onFirstRenderVideoFrame delayTask discarded because of lifecycleHashCode changes");
                                        return;
                                    }
                                    MPFMonitorColdLandingTabComponent mPFMonitorColdLandingTabComponent3 = mPFMonitorColdLandingTabComponent2;
                                    if (Intrinsics.areEqual(mPFMonitorColdLandingTabComponent3.f, "homepage_home")) {
                                        c973240bKB = (C973240bKB) ((LinkedHashMap) mPFMonitorColdLandingTabComponent3.d).get(mPFMonitorColdLandingTabComponent3.f);
                                        if (c973240bKB != null) {
                                            if (Intrinsics.areEqual(c973240bKB.LIZ, "homepage_hot_container")) {
                                                c973240bKB2 = (C973240bKB) ((LinkedHashMap) mPFMonitorColdLandingTabComponent3.d).get(c973240bKB.LIZ);
                                            } else {
                                                c973240bKB2 = c973240bKB;
                                            }
                                            MPFMonitorColdLandingTabComponent.l = c973240bKB2;
                                        }
                                    } else {
                                        MPFMonitorColdLandingTabComponent.l = (C973240bKB) ((LinkedHashMap) mPFMonitorColdLandingTabComponent3.d).get(C1BTA.LIZIZ.LJJII(mPFMonitorColdLandingTabComponent3.f));
                                        c973240bKB = null;
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("bottomTabId: ");
                                    sb2.append(mPFMonitorColdLandingTabComponent3.f);
                                    sb2.append(", firstTabEnterInfoMap: ");
                                    sb2.append(mPFMonitorColdLandingTabComponent3.d);
                                    String strRelease = StringBuilderCache.release(sb2);
                                    C973240bKB c973240bKB3 = MPFMonitorColdLandingTabComponent.l;
                                    if (c973240bKB3 == null) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("handleFirstTabEnterInfo firstEnterTabInfo is null! ");
                                        sb3.append(strRelease);
                                        String strRelease2 = StringBuilderCache.release(sb3);
                                        C1BN2.LIZIZ.LIZ("MPFMonitorColdLandingTabComponent", strRelease2);
                                        Ensure.ensureNotReachHere("HomeSideBar", new Throwable(strRelease2), "firstEnterTabInfo == null", (Map<String, String>) MapsKt__MapsKt.emptyMap());
                                        MPFMonitorColdLandingTabComponent.l = new C973240bKB("unknown_tab", null, 0L);
                                    } else {
                                        String str2 = mPFMonitorColdLandingTabComponent3.f;
                                        Intrinsics.checkNotNullParameter(str2, "<set-?>");
                                        c973240bKB3.LJ = str2;
                                        if (c973240bKB == null || (str = c973240bKB.LIZ) == null) {
                                            str = "";
                                        }
                                        c973240bKB3.LIZLLL = str;
                                    }
                                    C1BN2 c1bn22 = C1BN2.LIZIZ;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("handleFirstTabEnterInfo end, firstEnterTabInfo: ");
                                    sb4.append(MPFMonitorColdLandingTabComponent.l);
                                    sb4.append(", ");
                                    sb4.append(strRelease);
                                    c1bn22.LIZLLL("MPFMonitorColdLandingTabComponent", StringBuilderCache.release(sb4));
                                    mPFMonitorColdLandingTabComponent3.LLIIIL();
                                }
                            }, "MPFMonitorColdLandingTabComponent-handleFirstTabEnterInfo").LIZ();
                        }
                    });
                }
            });
        }
    }
}
