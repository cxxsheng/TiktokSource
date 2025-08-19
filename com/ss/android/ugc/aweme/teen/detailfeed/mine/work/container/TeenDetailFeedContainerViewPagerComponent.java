package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.container;

import X.C1303860jvR;
import X.C1304830jx0;
import X.C1306160jz9;
import X.C1306990k0U;
import Y.AObjectS165S0100000_28;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.ui.NoScrollDmtRtlViewPager;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.BaseScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.profile.account.TeenProfileServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenDetailFeedContainerViewPagerComponent extends TeenBaseFragmentComponent {
    public final Lazy b = TeenBaseFragmentComponent.LLIFFJFJJ(this, C1306160jz9.class);
    public final List<Class<? extends TeenAmeBaseFragment>> c = new ArrayList();
    public final ArrayList<TeenAmeBaseFragment> d = new ArrayList<>();
    public final Lazy e = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 769));
    public final Lazy f = LLFZ(ScrollSwitchViewModel.class);

    public final NoScrollDmtRtlViewPager LLIIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getFragment().getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z61);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        return (NoScrollDmtRtlViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        BaseScrollSwitchViewModel baseScrollSwitchViewModel = (BaseScrollSwitchViewModel) this.f.getValue();
        if (baseScrollSwitchViewModel != null) {
            Fragment fragment = getFragment();
            List<? extends C1303860jvR> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1303860jvR(C1304830jx0.class, "teen_page_feed", 0, 1.0f));
            if (Intrinsics.areEqual(((C1306160jz9) this.b.getValue()).LJIIIZ(), Boolean.TRUE)) {
                listMutableListOf.add(new C1303860jvR(TeenProfileServiceImpl.LJIIJ().LJIIIIZZ(), "teen_page_profile", 1, 1.0f));
            }
            baseScrollSwitchViewModel.setMainPages(listMutableListOf);
            baseScrollSwitchViewModel.setDataStreamBridgeForCurrentPagerItem(new DataStreamBridge() { // from class: X.0jvg
                @Override // com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge
                public final int getValue() {
                    NoScrollDmtRtlViewPager noScrollDmtRtlViewPagerLLIIZ = this.LIZ.LLIIZ();
                    if (noScrollDmtRtlViewPagerLLIIZ != null) {
                        return noScrollDmtRtlViewPagerLLIIZ.getCurrentItem();
                    }
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge
                public final void setValue(int i) throws Resources.NotFoundException {
                    NoScrollDmtRtlViewPager noScrollDmtRtlViewPagerLLIIZ = this.LIZ.LLIIZ();
                    if (noScrollDmtRtlViewPagerLLIIZ != null) {
                        noScrollDmtRtlViewPagerLLIIZ.setCurrentItem(i);
                    }
                }

                @Override // com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.DataStreamBridge
                public final void setValue(int i, boolean z) throws Resources.NotFoundException {
                    NoScrollDmtRtlViewPager noScrollDmtRtlViewPagerLLIIZ = this.LIZ.LLIIZ();
                    if (noScrollDmtRtlViewPagerLLIIZ != null) {
                        noScrollDmtRtlViewPagerLLIIZ.LJJJ(i, z);
                    }
                }
            });
            Intrinsics.checkNotNull(fragment);
            baseScrollSwitchViewModel.Zk1(fragment, new AObjectS165S0100000_28(this, 146));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException, NoSuchMethodException, SecurityException {
        FragmentManager fragmentManager;
        Activity activity;
        super.onViewCreated(view, bundle);
        if (!((C1306160jz9) this.b.getValue()).LJIIJJI() && (activity = getActivity()) != null) {
            activity.finish();
        }
        ((ArrayList) this.c).add(C1304830jx0.class);
        if (Intrinsics.areEqual(((C1306160jz9) this.b.getValue()).LJIIIZ(), Boolean.TRUE)) {
            ((ArrayList) this.c).add(TeenProfileServiceImpl.LJIIJ().LJIIIIZZ());
        }
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) ((Class) it.next()).newInstance();
            Bundle arguments = getFragment().getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            fragment.setArguments(arguments);
            this.d.add(fragment);
        }
        NoScrollDmtRtlViewPager noScrollDmtRtlViewPagerLLIIZ = LLIIZ();
        if (noScrollDmtRtlViewPagerLLIIZ != null) {
            noScrollDmtRtlViewPagerLLIIZ.setOffscreenPageLimit(2);
            Fragment fragment2 = getFragment();
            if (fragment2 != null && (fragmentManager = fragment2.getFragmentManager()) != null) {
                noScrollDmtRtlViewPagerLLIIZ.setAdapter(new C1306990k0U(fragmentManager, this.d));
                PagerAdapter adapter = noScrollDmtRtlViewPagerLLIIZ.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
                noScrollDmtRtlViewPagerLLIIZ.LIZJ((ViewPager.OnPageChangeListener) this.e.getValue());
            }
        }
        LLIIJLIL();
    }
}
