package com.ss.android.ugc.aweme.homepage.tab;

import X.C039G;
import X.C0M1D;
import X.C0O4K;
import X.C1267060iy5;
import X.C14ED;
import X.C1BN0;
import X.C1BR3;
import X.C1BS2;
import X.C1BT2;
import X.C1BT3;
import X.C1BTG;
import X.C2208591BPi;
import X.C2208921BQp;
import X.C2208931BQq;
import X.C2209021BQz;
import X.C788130Up6;
import X.InterfaceC1234520i7b;
import X.InterfaceC2207861BMn;
import X.InterfaceC2209471BSs;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotGestureController;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotManager;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.tab.MPFTabChangeComponent;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MPFTabChangeComponent extends BaseComponent<ViewModel> implements C1BN0 {
    public static final /* synthetic */ Collection o;
    public boolean c;
    public boolean e;
    public final Map<String, String> f;
    public final Map<String, Boolean> g;
    public final List<InterfaceC1234520i7b> h;
    public List<C2209021BQz> i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C2208931BQq f10366m;
    public final Lazy n;
    public final Map<String, Pair<Integer, String>> a = new LinkedHashMap();
    public boolean b = true;
    public final Map<String, List<InterfaceC1234520i7b>> d = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList(1);
        o = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return o;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFTabChangeComponent";
    }

    @Override // X.C1BN0
    public final boolean ww() {
        return this.e;
    }

    @Override // X.C1BN0
    public final TabRouteConfig BC() {
        return new TabRouteConfig("slide", "slide", "hp_user_slide", 0);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1BQq] */
    public MPFTabChangeComponent() {
        new LinkedHashMap();
        this.f = new LinkedHashMap();
        this.g = new LinkedHashMap();
        this.h = new ArrayList();
        this.k = true;
        this.l = true;
        this.f10366m = new InterfaceC2209471BSs() { // from class: X.1BQq
            public final void LIZ(String tabTag, String str, boolean z, boolean z2) {
                int tabPosition;
                Intrinsics.checkNotNull(tabTag);
                Map<String, C20191813sn> map = C2208701BPt.LIZ;
                Intrinsics.checkNotNullParameter(tabTag, "tabTag");
                String strLJJI = C1BTA.LIZIZ.LJJI(tabTag);
                if (strLJJI == null) {
                    strLJJI = "";
                }
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    tabPosition = bottomTabAbility.getTabPosition(strLJJI);
                } else {
                    tabPosition = -1;
                }
                MPFTabChangeComponent mPFTabChangeComponent = this.a;
                mPFTabChangeComponent.LLII(tabPosition, strLJJI, "root", mPFTabChangeComponent.b);
                this.a.a.put("root", new Pair<>(Integer.valueOf(tabPosition), strLJJI));
                this.a.b = false;
            }

            @Override // X.InterfaceC2209471BSs
            public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                LIZ(str, str2, z, z2);
            }
        };
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 767));
    }

    @Override // X.C1BN0
    public final void bH0(final InterfaceC1234520i7b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BQs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MPFTabChangeComponent mPFTabChangeComponent = this.a;
                if (mPFTabChangeComponent.j) {
                    mPFTabChangeComponent.LLFZ(new C2209021BQz(listener, null, false));
                    return;
                }
                ((ArrayList) mPFTabChangeComponent.h).remove(listener);
                Map<String, List<InterfaceC1234520i7b>> map = this.a.d;
                InterfaceC1234520i7b interfaceC1234520i7b = listener;
                Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                while (it.hasNext()) {
                    ((List) ((Map.Entry) it.next()).getValue()).remove(interfaceC1234520i7b);
                }
            }
        });
    }

    @Override // X.C1BN0
    public final void kf1(final InterfaceC1234520i7b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BQr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MPFTabChangeComponent mPFTabChangeComponent = this.a;
                if (mPFTabChangeComponent.j) {
                    mPFTabChangeComponent.LLFZ(new C2209021BQz(listener, null, true));
                    return;
                }
                Map<String, List<InterfaceC1234520i7b>> map = mPFTabChangeComponent.d;
                InterfaceC1234520i7b interfaceC1234520i7b = listener;
                Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                while (it.hasNext()) {
                    ((List) ((Map.Entry) it.next()).getValue()).add(interfaceC1234520i7b);
                }
                ((ArrayList) this.a.h).add(listener);
            }
        });
    }

    public final void LLFZ(C2209021BQz c2209021BQz) {
        if (this.i == null) {
            this.i = new ArrayList();
        }
        List<C2209021BQz> list = this.i;
        if (list != null) {
            ((ArrayList) list).add(c2209021BQz);
        }
    }

    @Override // X.C1BN0
    public final boolean P50(String parentTabId) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        Boolean bool = (Boolean) ((LinkedHashMap) this.g).get(parentTabId);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.C1BN0
    public final String WW0(String parentTabId) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        String str = (String) ((LinkedHashMap) this.f).get(parentTabId);
        if (str == null) {
            return "click";
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    public static boolean LLI(String str) {
        boolean z;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (!Intrinsics.areEqual(str, "homepage_home") && !Intrinsics.areEqual(str, "homepage_hot_container") && !Intrinsics.areEqual(str, "homepage_hot")) {
                z = false;
            } else {
                z = true;
            }
            callResult.value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // X.C1BN0
    public final void fF(FlippableViewPager flippableViewPager) {
        if (flippableViewPager != null) {
            flippableViewPager.LIZJ(new C2208921BQp(this, "homepage_home"));
            Object value = this.n.getValue();
            if (flippableViewPager.b2 == null) {
                flippableViewPager.b2 = new ArrayList();
            }
            ((ArrayList) flippableViewPager.b2).add(value);
        }
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BQv
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "homepage_home";

            @Override // java.lang.Runnable
            public final void run() {
                if (((LinkedHashMap) this.a.d).get(this.b) == null) {
                    this.a.d.put(this.b, new ArrayList());
                }
                List list = (List) ((LinkedHashMap) this.a.d).get(this.b);
                if (list != null) {
                    C02Z9.LIZ(this.a.h, list);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(C1BN0.class, this, activity);
        C0M1D.LIZ(getActivity()).x7(this.f10366m);
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BQx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (((LinkedHashMap) this.a.d).get("root") == null) {
                    this.a.d.put("root", new ArrayList());
                }
            }
        });
    }

    @Override // X.C1BN0
    public final void Un0(InterfaceC2207861BMn interfaceC2207861BMn, final String parentTabId) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        if (!(interfaceC2207861BMn instanceof InterfaceC2207861BMn)) {
            return;
        }
        interfaceC2207861BMn.addOnPageChangeListener(new C2208921BQp(this, parentTabId));
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BQw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (((LinkedHashMap) this.a.d).get(parentTabId) == null) {
                    this.a.d.put(parentTabId, new ArrayList());
                }
                List list = (List) ((LinkedHashMap) this.a.d).get(parentTabId);
                if (list != null) {
                    C02Z9.LIZ(this.a.h, list);
                }
            }
        });
    }

    @Override // X.C1BN0
    public final void i71(String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            this.f.put(str2, str);
        } else {
            C1BTG.LIZIZ.LJIIIIZZ("MPFTabChangeComponent", "setEnterMethod failed, parentTabId is empty.");
        }
    }

    @Override // X.C1BN0
    public final void yV(final InterfaceC1234520i7b listener, final String parentTabId) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BQt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MPFTabChangeComponent mPFTabChangeComponent = this.a;
                if (mPFTabChangeComponent.j) {
                    mPFTabChangeComponent.LLFZ(new C2209021BQz(listener, parentTabId, true));
                    return;
                }
                if (((LinkedHashMap) mPFTabChangeComponent.d).get(parentTabId) == null) {
                    this.a.d.put(parentTabId, new ArrayList());
                }
                List list = (List) ((LinkedHashMap) this.a.d).get(parentTabId);
                if (list != null) {
                    list.add(listener);
                }
            }
        });
    }

    @Override // X.C1BN0
    public final void zM0(final InterfaceC1234520i7b listener, final String parentTabId) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BQu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MPFTabChangeComponent mPFTabChangeComponent = this.a;
                if (mPFTabChangeComponent.j) {
                    mPFTabChangeComponent.LLFZ(new C2209021BQz(listener, parentTabId, false));
                    return;
                }
                List list = (List) ((LinkedHashMap) mPFTabChangeComponent.d).get(parentTabId);
                if (list != null) {
                    list.remove(listener);
                }
            }
        });
    }

    public final void LLII(int i, String str, String str2, boolean z) {
        int iIntValue;
        String str3;
        Boolean boolValueOf;
        Pair pair = (Pair) ((LinkedHashMap) this.a).get(str2);
        if (pair != null) {
            iIntValue = ((Number) pair.getFirst()).intValue();
        } else {
            iIntValue = -1;
        }
        Pair pair2 = (Pair) ((LinkedHashMap) this.a).get(str2);
        if (pair2 == null || (str3 = (String) pair2.getSecond()) == null) {
            str3 = "";
        }
        if (!this.c) {
            C1BT3 c1bt3 = C1BT2.LIZ;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNullParameter(activity, "activity");
            C1BT2.LIZ.LLFFF(activity);
            this.c = true;
        }
        if (this.k && !LLI(str)) {
            C2208591BPi.LIZIZ.LIZLLL("cancelDelay", "immediatelyRunTask by checkInitTab");
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIILL("tab_change");
            this.k = false;
        }
        if (this.l && !LLI(str) && SurfaceSnapShotAB.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryPausePlay() called, snapShotPlayerManager = ");
            sb.append(SnapShotPlayer.LJIIIIZZ);
            sb.append(", isPlaying = ");
            IPlayerManager iPlayerManager = SnapShotPlayer.LJIIIIZZ;
            if (iPlayerManager != null) {
                boolValueOf = Boolean.valueOf(iPlayerManager.isPlaying());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            StringBuilderCache.release(sb);
            IPlayerManager iPlayerManager2 = SnapShotPlayer.LJIIIIZZ;
            if (iPlayerManager2 != null) {
                iPlayerManager2.LJIIIZ();
            }
            SnapShotPlayer.LJIIIIZZ = null;
            SnapShotManager.LIZ().LIZ(SnapShotGestureController.QuitAction.TAB_CHANGED);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("backToNormalPlayMode tabChange: ");
            sb2.append(str);
            C1267060iy5.LIZ(StringBuilderCache.release(sb2));
            this.l = false;
        }
        this.j = true;
        List list = (List) ((LinkedHashMap) this.d).get(str2);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1234520i7b) it.next()).LJLLLLLL(str, new C14ED(i, iIntValue, str3, str2, z));
            }
        }
        this.j = false;
        List<C2209021BQz> list2 = this.i;
        if (list2 != null && !((ArrayList) list2).isEmpty()) {
            List<C2209021BQz> list3 = this.i;
            if (list3 != null) {
                Iterator it2 = ((ArrayList) list3).iterator();
                while (it2.hasNext()) {
                    C2209021BQz c2209021BQz = (C2209021BQz) it2.next();
                    String str4 = c2209021BQz.LIZIZ;
                    if (str4 == null) {
                        if (c2209021BQz.LIZJ) {
                            kf1(c2209021BQz.LIZ);
                        } else {
                            bH0(c2209021BQz.LIZ);
                        }
                    } else if (c2209021BQz.LIZJ) {
                        yV(c2209021BQz.LIZ, str4);
                    } else {
                        zM0(c2209021BQz.LIZ, str4);
                    }
                }
            }
            this.i = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        FlippableViewPager viewPager;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C0M1D.LIZ(getActivity()).Wh(this.f10366m);
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BQy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((LinkedHashMap) this.a.d).clear();
                }
            });
            C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
            if (iMFViewPagerAbility != null && (viewPager = iMFViewPagerAbility.getViewPager()) != null) {
                Object value = this.n.getValue();
                List<C1BR3> list = viewPager.b2;
                if (list != null) {
                    ((ArrayList) list).remove(value);
                }
            }
        }
    }
}
