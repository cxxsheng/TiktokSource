package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1B8J;
import X.C1BN0;
import X.InterfaceC1234520i7b;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2feed.helper.C2FrameworkHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.C2TopTabHideTabChangeComponent;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2TopTabHideTabChangeComponent extends C1B8J {
    public boolean c;
    public final String b = "C2TopTabHideComponent";
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 297));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 298));
    public final Function0<Unit> f = new ALambdaS877S0100000_46(this, 299);

    @Override // X.C1B8J
    public final void onDestroy() {
        C2OtherEntranceViewModel c2OtherEntranceViewModel = (C2OtherEntranceViewModel) this.d.getValue();
        if (c2OtherEntranceViewModel != null) {
            Function0<Unit> action = this.f;
            Intrinsics.checkNotNullParameter(action, "action");
            ((ArrayList) c2OtherEntranceViewModel.k).remove(action);
        }
        FragmentActivity activity = LJIILIIL().getFragment().getActivity();
        if (activity != null) {
            boolean z = C2FrameworkHelper.LIZ;
            C2FrameworkHelper.LIZIZ(activity, "C2FrameworkHelper_resetStatusCauseViewDestroyed", false);
            C2FrameworkHelper.LIZ(false);
            C2FrameworkHelper.LIZ = false;
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.1BIQ
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    if (Intrinsics.areEqual(tabId, "homepage_hot") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_square")) {
                        C2TopTabHideTabChangeComponent c2TopTabHideTabChangeComponent = this.a;
                        c2TopTabHideTabChangeComponent.c = false;
                        FragmentActivity activity = c2TopTabHideTabChangeComponent.LJIILIIL().getFragment().getActivity();
                        if (activity != null) {
                            C2FrameworkHelper.LIZIZ(activity, "C2TopTabHideComponent_onViewCreated_observeTabChange", false);
                        }
                        C2FrameworkHelper.LIZ(false);
                        return;
                    }
                    if (!Intrinsics.areEqual(tabId, "homepage_square") || !Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot")) {
                        return;
                    }
                    C2TopTabHideTabChangeComponent c2TopTabHideTabChangeComponent2 = this.a;
                    c2TopTabHideTabChangeComponent2.c = true;
                    FragmentActivity activity2 = c2TopTabHideTabChangeComponent2.LJIILIIL().getFragment().getActivity();
                    if (activity2 != null) {
                        C2FrameworkHelper.LIZIZ(activity2, "C2TopTabHideComponent_onViewCreated_observeTabChange", true);
                    }
                    C2FrameworkHelper.LIZ(true);
                }
            }, "homepage_hot_container");
        }
        C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility2 != null) {
            mPFTabChangeAbility2.yV(new InterfaceC1234520i7b() { // from class: X.1BIR
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    if (!Intrinsics.areEqual(tabId, "homepage_hot_container") && this.a.c) {
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        if (topTabAbility != null) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putBoolean("smoothScroll", false);
                            bundle2.putString("enterType", "c2_top_tabs_hidden_but_tab_change");
                            topTabAbility.switchToTab("homepage_hot", new TabRouteConfig("homepage_square", "c2_top_tabs_hidden_but_tab_change", "C2TopTabHideComponent_onViewCreated_observeTabChange", bundle2));
                        }
                        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                        if (topTabAbility2 != null) {
                            topTabAbility2.enableViewPagerPaging(true);
                        }
                    }
                }
            }, "homepage_home");
        }
        LifecycleOwnerKt.getLifecycleScope(LJIILIIL().getFragment()).launchWhenCreated(new C2TopTabHideTabChangeComponent$observeTabChange$3(this, null));
        C2OtherEntranceViewModel c2OtherEntranceViewModel = (C2OtherEntranceViewModel) this.d.getValue();
        if (c2OtherEntranceViewModel != null) {
            Function0<Unit> action = this.f;
            Intrinsics.checkNotNullParameter(action, "action");
            ((ArrayList) c2OtherEntranceViewModel.k).add(action);
        }
    }
}
