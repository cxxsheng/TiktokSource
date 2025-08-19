package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C0WY0;
import X.C0XF5;
import X.C0XFV;
import X.C0XJ0;
import X.C0XOJ;
import X.C0XRT;
import X.C0XS1;
import X.C0XS2;
import X.C0XS7;
import X.C1BQX;
import X.C1BSL;
import X.C788130Up6;
import X.C852460XPl;
import X.C852470XPm;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import X.InterfaceC853080XRv;
import X.RunnableC853100XRx;
import Y.AObjectS157S0100000_19;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.HomeSideBarAbilityComponent;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg.SideBarNotificationCellComponent;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.sidebar.setting.BusinessRefreshSideBarConfigWhiteList;
import com.ss.android.ugc.aweme.sidebar.utils.HomeSideBarLargeModeUtils;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS0S2120000_20;
import kotlin.jvm.internal.ALambdaS27S2000000_20;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HomeSideBarAbilityComponent extends BaseComponent<ViewModel> implements C0XRT {
    public static final /* synthetic */ Collection k;
    public final Map<String, Map<String, MutableLiveData<Object>>> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 289));
    public final List<InterfaceC565180LzN> c = new ArrayList();
    public final List<C0XS7> d = new ArrayList();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(457));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 453));
    public final HomeSideBarLargeModeUtils g = new HomeSideBarLargeModeUtils();
    public RunnableC853100XRx h;
    public C0XJ0 i;
    public InterfaceC853080XRv j;

    static {
        ArrayList arrayList = new ArrayList(1);
        k = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return k;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "HomeSideBarAbilityComponent";
    }

    @Override // X.InterfaceC851170XKm
    public final C0WY0 LJIL() {
        return this.g;
    }

    @Override // X.InterfaceC851170XKm
    public final boolean LJIIZILJ() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC851170XKm
    public final int LIZ() {
        return ((Number) this.e.getValue()).intValue();
    }

    @Override // X.C0XJ0
    public final String LJI() {
        String strLJI;
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 == null || (strLJI = c0xj0.LJI()) == null) {
            return "";
        }
        return strLJI;
    }

    @Override // X.C0XJ0
    public final String LJIIL() {
        String strLJIIL;
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 == null || (strLJIIL = c0xj0.LJIIL()) == null) {
            return "";
        }
        return strLJIIL;
    }

    @Override // X.C0XS1
    public final void LJIJ() {
        C0XS1 c0xs1;
        C0XJ0 c0xj0 = this.i;
        if ((c0xj0 instanceof C0XS1) && (c0xs1 = (C0XS1) c0xj0) != null) {
            c0xs1.LJIJ();
        }
    }

    @Override // X.C0XJ0
    public final String LJJIIJZLJL() {
        String strLJJIIJZLJL;
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 == null || (strLJJIIJZLJL = c0xj0.LJJIIJZLJL()) == null) {
            return "";
        }
        return strLJJIIJZLJL;
    }

    @Override // X.C0XJ0
    public final boolean LJJIIZI() {
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 != null) {
            return c0xj0.LJJIIZI();
        }
        return false;
    }

    @Override // X.C0XS1
    public final void LJJIJIL() {
        C0XS1 c0xs1;
        C0XJ0 c0xj0 = this.i;
        if ((c0xj0 instanceof C0XS1) && (c0xs1 = (C0XS1) c0xj0) != null) {
            c0xs1.LJJIJIL();
        }
    }

    @Override // X.C0XJ0
    public final C0XOJ LJJIL() {
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 != null) {
            return c0xj0.LJJIL();
        }
        return null;
    }

    @Override // X.C0XJ0
    public final long LJJJJIZL() {
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 != null) {
            return c0xj0.LJJJJIZL();
        }
        return -1L;
    }

    @Override // X.C0XJ0
    public final long LJJLI() {
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 != null) {
            return c0xj0.LJJLI();
        }
        return 0L;
    }

    public final AbstractC21647719h2 LLI() {
        return (AbstractC21647719h2) this.b.getValue();
    }

    @Override // X.C0XRK
    public final void Y1() {
        LLFZ();
        InterfaceC853080XRv interfaceC853080XRv = this.j;
        if (interfaceC853080XRv != null) {
            interfaceC853080XRv.Y1();
        }
    }

    @Override // X.C0XJ0
    public final String getEnterFrom() {
        String enterFrom;
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 == null || (enterFrom = c0xj0.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    @Override // X.C0XJ0
    public final String getEnterMethod() {
        String enterMethod;
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 == null || (enterMethod = c0xj0.getEnterMethod()) == null) {
            return "";
        }
        return enterMethod;
    }

    @Override // X.C0XRK
    public final void LJIILL() {
        Iterator<C0XS7> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIIJLLLLLLLZ() {
        C1BQX.LIZIZ.LIZLLL("HomeSideBarAbilityComponent", "Components Release");
        ((LinkedHashMap) this.a).clear();
    }

    @Override // X.C0XRK
    public final void LLFII() {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC565180LzN) it.next()).onOpen();
        }
        RunnableC853100XRx runnableC853100XRx = this.h;
        if (runnableC853100XRx != null) {
            runnableC853100XRx.run();
        }
    }

    public final void LLFZ() {
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, activity);
        if (iScrollSwitchAbility != null) {
            iScrollSwitchAbility.g41("page_side_bar");
        }
    }

    @Override // X.InterfaceC851170XKm
    public final boolean LJIILIIL() {
        if (HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen()) {
            AbstractC21647719h2 abstractC21647719h2LLI = LLI();
            if (abstractC21647719h2LLI != null && abstractC21647719h2LLI.isCurrentPager("page_side_bar")) {
                return true;
            }
            AbstractC21647719h2 abstractC21647719h2LLI2 = LLI();
            if (abstractC21647719h2LLI2 != null && abstractC21647719h2LLI2.isCurrentPager("page_setting")) {
                return true;
            }
            return false;
        }
        AbstractC21647719h2 abstractC21647719h2LLI3 = LLI();
        if (abstractC21647719h2LLI3 != null && abstractC21647719h2LLI3.isCurrentPager("page_side_bar")) {
            return true;
        }
        return false;
    }

    @Override // X.C0XRK
    public final void LJJIJ() {
        C0XS1 c0xs1;
        C0XJ0 c0xj0 = this.i;
        if ((c0xj0 instanceof C0XS1) && (c0xs1 = (C0XS1) c0xj0) != null) {
            c0xs1.LJIJ();
        }
        Iterator<InterfaceC565180LzN> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onClose();
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJLJJLL(InterfaceC565180LzN interfaceC565180LzN) {
        LJIJJLI(null, interfaceC565180LzN);
    }

    @Override // X.InterfaceC851170XKm
    public final void LJLL(boolean z) {
        LJJLJ("auto", z);
    }

    @Override // X.C0XJ0
    public final int LJLLI(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return 1;
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJZ(InterfaceC565180LzN interfaceC565180LzN) {
        if (interfaceC565180LzN != null) {
            ((ArrayList) this.c).remove(interfaceC565180LzN);
        }
    }

    @Override // X.C0XJ0
    public final void LJJLIIIIJ(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 != null) {
            c0xj0.LJJLIIIIJ(businessId);
        }
    }

    @Override // X.C0XJ0
    public final void LJJLL(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        LLFZ();
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 != null) {
            c0xj0.LJJLL(businessId);
        }
    }

    @Override // X.C0XJ0
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LLFZ();
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 != null) {
            c0xj0.setEnterFrom(enterFrom);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void x1(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        LLFZ();
        InterfaceC853080XRv interfaceC853080XRv = this.j;
        if (interfaceC853080XRv != null) {
            interfaceC853080XRv.x1(businessId);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final boolean LJJIJL(String businessId) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = (HomeSideBarContainerViewModel) this.f.getValue();
        if (homeSideBarContainerViewModel != null && (copyOnWriteArrayList = homeSideBarContainerViewModel.h) != null) {
            return copyOnWriteArrayList.contains(businessId);
        }
        return false;
    }

    @Override // X.C0XFV
    public final BaseSideBarCellComponent LJL(String businessId) {
        C0XFV c0xfv;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        C0XJ0 c0xj0 = this.i;
        if (!(c0xj0 instanceof C0XFV) || (c0xfv = (C0XFV) c0xj0) == null) {
            return null;
        }
        return c0xfv.LJL(businessId);
    }

    @Override // X.InterfaceC851170XKm
    public final void LLD(C852460XPl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.d).contains(listener)) {
            ((ArrayList) this.d).add(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        Fragment fragment = getFragment();
        if (fragment != null) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(InterfaceC829820Wa9.class, this, fragment);
            EzHomePage.INSTANCE.setHomeSideBarLifecycleOwner(fragment);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJLL(AObjectS157S0100000_19 observer) {
        LiveData liveData;
        Intrinsics.checkNotNullParameter(observer, "observer");
        Map map = (Map) ((LinkedHashMap) this.a).get("customer_service_component");
        if (map != null && (liveData = (LiveData) map.get("notice_outer_sidebar_dot")) != null) {
            liveData.removeObserver(observer);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIIJLJLI(SideBarNotificationCellComponent self) {
        Intrinsics.checkNotNullParameter(self, "self");
        String str = self.a.LIZJ;
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateOutEntryNumDot:");
        sb.append(str);
        sb.append(" num:");
        sb.append(0);
        c1bqx.LIZLLL("HomeSideBarAbilityComponent", StringBuilderCache.release(sb));
        C0XF5 homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility();
        if (homeSideBarEntranceAbility != null) {
            homeSideBarEntranceAbility.updateNumberDotTips(str, 0, null, null, null, null, null);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJLIL(AObjectS157S0100000_19 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.a.containsKey("customer_service_component")) {
            this.a.put("customer_service_component", new LinkedHashMap());
        }
        Map map = (Map) ((LinkedHashMap) this.a).get("customer_service_component");
        if (map != null) {
            if (!map.containsKey("notice_outer_sidebar_dot")) {
                map.put("notice_outer_sidebar_dot", new MutableLiveData());
            }
            LiveData liveData = (LiveData) map.get("notice_outer_sidebar_dot");
            if (liveData != null) {
                liveData.observeForever(observer);
            }
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJLI(String str, boolean z) {
        LJJLIIIJ(str, "", z);
    }

    @Override // X.C0XJ0
    public final void setEnterMethod(String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LLFZ();
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 != null) {
            c0xj0.setEnterMethod(enterMethod, z);
        }
    }

    @Override // X.C0XFV
    public final void LJJIZ(String businessId, List<String> tabIds) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        InterfaceC853080XRv interfaceC853080XRv = this.j;
        if (interfaceC853080XRv != null) {
            interfaceC853080XRv.yj(businessId, tabIds);
        }
    }

    @Override // X.C0XRK
    public final void LJLIIIL(C0XJ0 innerAbility, InterfaceC853080XRv fragmentAbility) {
        Intrinsics.checkNotNullParameter(innerAbility, "innerAbility");
        Intrinsics.checkNotNullParameter(fragmentAbility, "fragmentAbility");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindInnerAbility, innerAbility:");
        sb.append(innerAbility);
        sb.append(", fragmentAbility:");
        sb.append(fragmentAbility);
        c1bqx.LIZLLL("HomeSideBarAbilityComponent", StringBuilderCache.release(sb));
        this.i = innerAbility;
        this.j = fragmentAbility;
    }

    @Override // X.InterfaceC851170XKm
    public final void LJIJJLI(final LifecycleOwner lifecycleOwner, InterfaceC565180LzN interfaceC565180LzN) {
        Lifecycle.State currentState;
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        Lifecycle.State currentState2 = null;
        if (lifecycleOwner != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null) {
            currentState = lifecycle2.getCurrentState();
        } else {
            currentState = null;
        }
        if (currentState != Lifecycle.State.DESTROYED && !CollectionsKt___CollectionsKt.contains(this.c, interfaceC565180LzN)) {
            if (interfaceC565180LzN != null) {
                ((ArrayList) this.c).add(interfaceC565180LzN);
                if (lifecycleOwner != null) {
                    final WeakReference weakReference = new WeakReference(interfaceC565180LzN);
                    lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver(this, lifecycleOwner, weakReference) { // from class: X.0UqH
                        public final LifecycleOwner a;
                        public final WeakReference<InterfaceC565180LzN> b;
                        public final /* synthetic */ HomeSideBarAbilityComponent c;

                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                            InterfaceC565180LzN interfaceC565180LzN2;
                            Intrinsics.checkNotNullParameter(source, "source");
                            Intrinsics.checkNotNullParameter(event, "event");
                            if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED && (interfaceC565180LzN2 = this.b.get()) != null) {
                                this.c.LJJJJZ(interfaceC565180LzN2);
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(lifecycleOwner, "mOwner");
                            Intrinsics.checkNotNullParameter(weakReference, "mWrapped");
                            this.c = this;
                            this.a = lifecycleOwner;
                            this.b = weakReference;
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current lifecycle state:");
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            currentState2 = lifecycle.getCurrentState();
        }
        sb.append(currentState2);
        sb.append(", or has contained this listener");
        c1bqx.LIZ("HomeSideBarAbilityComponent", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJ(String businessId, String businessScene) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        BusinessRefreshSideBarConfigWhiteList.LIZ.getClass();
        if (!BusinessRefreshSideBarConfigWhiteList.LIZ(businessScene)) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshSideBarConfig failed.");
            sb.append(businessId);
            sb.append(" scene:");
            sb.append(businessScene);
            sb.append(" not in white list.");
            c1bqx.LJIIIIZZ("HomeSideBarAbilityComponent", StringBuilderCache.release(sb));
            return;
        }
        if (!LJIILIIL()) {
            C1BQX c1bqx2 = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshSideBarConfig failed.");
            sb2.append(businessId);
            sb2.append(" scene:");
            sb2.append(businessScene);
            sb2.append(" sidebar is not opening.");
            c1bqx2.LJIIIIZZ("HomeSideBarAbilityComponent", StringBuilderCache.release(sb2));
            this.h = new RunnableC853100XRx(this, businessId, businessScene);
            return;
        }
        this.h = null;
        HomeSideBarServiceProxy.INSTANCE.businessInHomeSideBar(businessId, new ALambdaS27S2000000_20(businessId, businessScene, 0));
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLJ(String method, boolean z) {
        Intrinsics.checkNotNullParameter(method, "method");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeSideBar smooth:");
        sb.append(z);
        sb.append(" method:");
        sb.append(method);
        c1bqx.LIZLLL("HomeSideBarAbilityComponent", StringBuilderCache.release(sb));
        InterfaceC853080XRv interfaceC853080XRv = this.j;
        if (interfaceC853080XRv != null) {
            interfaceC853080XRv.setQuitMethod(method);
        }
        TabRouteConfig tabRouteConfig = new TabRouteConfig("close_side_bar", method, "HomeSideBarAbilityNew_closeSideBar", 0);
        AbstractC21647719h2 abstractC21647719h2LLI = LLI();
        if (abstractC21647719h2LLI != null) {
            abstractC21647719h2LLI.Hl1(tabRouteConfig, "page_feed", z);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIIJ(String str, String targetBusinessId, boolean z) {
        FragmentActivity activity;
        FragmentActivity activity2;
        Intrinsics.checkNotNullParameter(targetBusinessId, "targetBusinessId");
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        Fragment fragment = getFragment();
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(activity)) {
            Fragment fragment2 = getFragment();
            if (fragment2 != null && (activity2 = fragment2.getActivity()) != null) {
                iPadMultiScreenDelegate.LIZJ(activity2, true, "click_sidebar", new ALambdaS0S2120000_20(this, str, true, targetBusinessId, z, 0));
                return;
            }
            return;
        }
        LLII(str, targetBusinessId, true, z);
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJI(Object obj, String businessId, String key) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.a.containsKey(businessId)) {
            this.a.put(businessId, new LinkedHashMap());
        }
        Map map = (Map) ((LinkedHashMap) this.a).get(businessId);
        if (map != null) {
            if (!map.containsKey(key)) {
                map.put(key, new MutableLiveData());
            }
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                LiveData liveData = (LiveData) map.get(key);
                if (liveData != null) {
                    liveData.setValue(obj);
                    return;
                }
                return;
            }
            LiveData liveData2 = (LiveData) map.get(key);
            if (liveData2 == null) {
                return;
            }
            liveData2.postValue(obj);
        }
    }

    @Override // X.C0XJ0
    public final void LJJIJLIJ(String businessId, String text, IHomePageBubbleListener iHomePageBubbleListener, String str) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(text, "text");
        C0XJ0 c0xj0 = this.i;
        if (c0xj0 != null) {
            c0xj0.LJJIJLIJ(businessId, text, iHomePageBubbleListener, str);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIJ(String enterFrom, String enterEntrancePendantStatus, String businessId, String componentId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterEntrancePendantStatus, "enterEntrancePendantStatus");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        LLFZ();
        InterfaceC853080XRv interfaceC853080XRv = this.j;
        if (interfaceC853080XRv != null) {
            interfaceC853080XRv.setEnterFrom(enterFrom);
        }
        InterfaceC853080XRv interfaceC853080XRv2 = this.j;
        if (interfaceC853080XRv2 != null) {
            interfaceC853080XRv2.GJ(enterEntrancePendantStatus);
        }
        InterfaceC853080XRv interfaceC853080XRv3 = this.j;
        if (interfaceC853080XRv3 != null) {
            interfaceC853080XRv3.mP(businessId);
        }
        InterfaceC853080XRv interfaceC853080XRv4 = this.j;
        if (interfaceC853080XRv4 != null) {
            interfaceC853080XRv4.Gw(componentId);
        }
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJLZIJ(String businessId, String key, LifecycleOwner lifecycleOwner, Observer<Object> observer) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.a.containsKey(businessId)) {
            this.a.put(businessId, new LinkedHashMap());
        }
        Map map = (Map) ((LinkedHashMap) this.a).get(businessId);
        if (map != null) {
            if (!map.containsKey(key)) {
                map.put(key, new MutableLiveData());
            }
            LiveData liveData = (LiveData) map.get(key);
            if (liveData != null) {
                liveData.observe(lifecycleOwner, observer);
            }
        }
    }

    public final void LLII(String str, String str2, boolean z, boolean z2) {
        String str3;
        String str4;
        String strCurrentShowTab;
        C0XJ0 c0xj0;
        AbstractC21647719h2 abstractC21647719h2LLI;
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSideBar enterFrom:");
        sb.append(str);
        sb.append(", business_id:");
        sb.append(str2);
        sb.append(", track_default_info:");
        sb.append(z2);
        c1bqx.LIZLLL("HomeSideBarAbilityComponent", StringBuilderCache.release(sb));
        LLFZ();
        if (str == null) {
            str3 = "unknown";
        } else {
            str3 = str;
        }
        if (z2) {
            str4 = "click";
        } else {
            str4 = "auto";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("HomeSideBarAbilityComponent_internalOpenSideBar_");
        sb2.append(str2);
        TabRouteConfig tabRouteConfig = new TabRouteConfig(str3, str4, StringBuilderCache.release(sb2), 0);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        C852470XPm c852470XPm = C852470XPm.LIZIZ;
        if (!Intrinsics.areEqual(strCurrentShowTab, c852470XPm.LIZ())) {
            AbstractC21647719h2 abstractC21647719h2LLI2 = LLI();
            if ((abstractC21647719h2LLI2 == null || !abstractC21647719h2LLI2.isCurrentPager("page_feed")) && (abstractC21647719h2LLI = LLI()) != null) {
                abstractC21647719h2LLI.Kl1(tabRouteConfig);
            }
            C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
            if (iMPFPageAbility != null) {
                iMPFPageAbility.Sj0(c852470XPm.LIZ(), tabRouteConfig);
            }
        }
        if (z2) {
            C0XJ0 c0xj02 = this.i;
            if (c0xj02 != null) {
                c0xj02.setEnterMethod("click", false);
            }
            C0XJ0 c0xj03 = this.i;
            if (c0xj03 != null) {
                c0xj03.setEnterFrom("");
            }
        } else {
            C0XJ0 c0xj04 = this.i;
            if (c0xj04 != null) {
                c0xj04.setEnterMethod("auto", false);
            }
            if (str != null && str.length() != 0 && (c0xj0 = this.i) != null) {
                c0xj0.setEnterFrom(str);
            }
        }
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            C0XS2 c0xs2 = (C0XS2) C788130Up6.LJFF(C0XS2.class, mainActivityLifecycleOwner);
            if (c0xs2 != null) {
                c0xs2.dismissShareDialog();
            }
        }
        if (str2.length() > 0) {
            InterfaceC853080XRv interfaceC853080XRv = this.j;
            if (interfaceC853080XRv != null) {
                interfaceC853080XRv.mP(str2);
            }
            InterfaceC853080XRv interfaceC853080XRv2 = this.j;
            if (interfaceC853080XRv2 != null) {
                interfaceC853080XRv2.LLLIZZ(str2);
            }
        }
        if (LJIILIIL()) {
            InterfaceC853080XRv interfaceC853080XRv3 = this.j;
            if (interfaceC853080XRv3 != null) {
                interfaceC853080XRv3.yL();
            }
            InterfaceC853080XRv interfaceC853080XRv4 = this.j;
            if (interfaceC853080XRv4 != null) {
                interfaceC853080XRv4.vm(null);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(c852470XPm.LIZ(), "homepage_profile")) {
            AbstractC21647719h2 abstractC21647719h2LLI3 = LLI();
            if (abstractC21647719h2LLI3 == null) {
                return;
            }
            abstractC21647719h2LLI3.Hl1(tabRouteConfig, "page_setting", z);
            return;
        }
        AbstractC21647719h2 abstractC21647719h2LLI4 = LLI();
        if (abstractC21647719h2LLI4 == null) {
            return;
        }
        abstractC21647719h2LLI4.Hl1(tabRouteConfig, "page_side_bar", z);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Fragment fragment;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && (fragment = getFragment()) != null) {
            EzHomePage.INSTANCE.clearHomeSideBarLifecycleOwner(fragment);
        }
    }
}
