package com.ss.android.ugc.aweme.detail.ultra.ui;

import X.C19512111Fk;
import X.C1BQP;
import X.C20123413hl;
import X.C2209381BSj;
import X.C546350LOc;
import X.C549580LaD;
import X.C858730Xfg;
import X.C858740Xfh;
import X.C858760Xfj;
import X.InterfaceC2209461BSr;
import X.InterfaceC828170WUa;
import X.InterfaceC858750Xfi;
import Y.AObserverS256S0100000_26;
import Y.AObserverS258S0100000_28;
import Y.AObserverS272S0100000_44;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.ViewPagerFragmentComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl;
import com.ss.android.ugc.aweme.detail.widget.DetailScrollableViewPager;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes40.dex */
public final class DetailContainerFragment extends AmeBaseFragment implements InterfaceC2209461BSr {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 224));

    @Override // X.InterfaceC2209461BSr
    public final boolean V6(int i, Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/ultra/ui/DetailContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DetailContainerFragment";
    }

    @Override // X.InterfaceC2209461BSr
    public final String zg() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewPagerFragmentComponent viewPagerFragmentComponent = (ViewPagerFragmentComponent) ((UltraDetailFeedContextImpl) this.c.getValue()).XR0(Reflection.getOrCreateKotlinClass(ViewPagerFragmentComponent.class));
        viewPagerFragmentComponent.getClass();
        C2209381BSj c2209381BSj = (C2209381BSj) viewPagerFragmentComponent.j.getValue();
        c2209381BSj.LIZ("page_root");
        c2209381BSj.LJ("page_root", this);
        c2209381BSj.LIZLLL(this, "page_root");
    }

    @Override // X.InterfaceC2209461BSr
    public final boolean Da(Bundle args, String to) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(args, "args");
        ViewPagerFragmentComponent viewPagerFragmentComponent = (ViewPagerFragmentComponent) ((UltraDetailFeedContextImpl) this.c.getValue()).XR0(Reflection.getOrCreateKotlinClass(ViewPagerFragmentComponent.class));
        viewPagerFragmentComponent.getClass();
        int iIndexOf = 0;
        if (viewPagerFragmentComponent.f == null) {
            return false;
        }
        boolean z = args.getBoolean("checkShowing", false);
        boolean z2 = args.getBoolean("smoothScroll", false);
        if (z) {
            if (viewPagerFragmentComponent.LJIL().isCurrentPager(to)) {
                return false;
            }
            if (!viewPagerFragmentComponent.d.isEmpty()) {
                Iterator<T> it = viewPagerFragmentComponent.d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((C858740Xfh) next).LIZIZ.equals(to)) {
                        if (next == null) {
                            break;
                        }
                    }
                }
            } else {
                viewPagerFragmentComponent.LJIL().setShowPage(to);
            }
        }
        if (!viewPagerFragmentComponent.d.isEmpty()) {
            Iterator<T> it2 = viewPagerFragmentComponent.d.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((C858740Xfh) next2).LIZIZ.equals(to)) {
                    if (next2 != null) {
                        iIndexOf = viewPagerFragmentComponent.d.indexOf(next2);
                    }
                }
            }
        }
        if (z2) {
            ScrollableViewPager scrollableViewPager = viewPagerFragmentComponent.f;
            if (scrollableViewPager != null) {
                scrollableViewPager.LJJJ(iIndexOf, z2);
            }
        } else {
            ScrollableViewPager scrollableViewPager2 = viewPagerFragmentComponent.f;
            if (scrollableViewPager2 != null) {
                scrollableViewPager2.setCurrentItem(iIndexOf);
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        DetailScrollableViewPager detailScrollableViewPager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final ViewPagerFragmentComponent viewPagerFragmentComponent = (ViewPagerFragmentComponent) ((UltraDetailFeedContextImpl) this.c.getValue()).XR0(Reflection.getOrCreateKotlinClass(ViewPagerFragmentComponent.class));
        viewPagerFragmentComponent.getClass();
        View view2 = getView();
        ScrollableViewPager scrollableViewPager = null;
        if (view2 != null) {
            scrollableViewPager = (ScrollableViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.viewpager);
        }
        viewPagerFragmentComponent.f = scrollableViewPager;
        C858730Xfg c858730Xfg = new C858730Xfg();
        c858730Xfg.LIZIZ(UltraDetailFeedFragment.class, "page_feed", 0, 1.0f, getArguments());
        ((C2209381BSj) viewPagerFragmentComponent.j.getValue()).LIZIZ(0, "page_root", "page_feed", true, true);
        if (viewPagerFragmentComponent.LJIILL().getConfig().LIZ.LIZ.LIZ) {
            c858730Xfg.LIZ(new Bundle(), "page_profile", C19512111Fk.LIZIZ.getProfilePageClass());
            ((C2209381BSj) viewPagerFragmentComponent.j.getValue()).LIZIZ(1, "page_root", "page_profile", true, false);
        }
        c858730Xfg.LIZIZ = new InterfaceC858750Xfi() { // from class: X.19c3
            @Override // X.InterfaceC858750Xfi
            public final void LIZ() {
            }

            @Override // X.InterfaceC858750Xfi
            public final void LIZJ(HashMap<Integer, CommonPageFragment> map) {
            }

            @Override // X.InterfaceC858750Xfi
            public final void LIZIZ(List<C858740Xfh> mainPages) {
                Intrinsics.checkNotNullParameter(mainPages, "mainPages");
                viewPagerFragmentComponent.d = mainPages;
            }
        };
        C858760Xfj c858760XfjLIZJ = c858730Xfg.LIZJ(getFragmentManager());
        viewPagerFragmentComponent.e = c858760XfjLIZJ;
        ScrollableViewPager scrollableViewPager2 = viewPagerFragmentComponent.f;
        if (scrollableViewPager2 != null) {
            scrollableViewPager2.setAdapter(c858760XfjLIZJ);
        }
        ScrollableViewPager scrollableViewPager3 = viewPagerFragmentComponent.f;
        if (scrollableViewPager3 != null) {
            scrollableViewPager3.LIZJ(new ViewPager.OnPageChangeListener() { // from class: X.0hv9
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    viewPagerFragmentComponent.LJIL().Nl1(i);
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    C2209371BSi.LJ(C2209211BRs.LIZ(viewPagerFragmentComponent.LJIILL().getActivity()).f, "page_root", i);
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                    viewPagerFragmentComponent.LJIL().Ml1(f, i, i2);
                }
            });
        }
        if ((viewPagerFragmentComponent.f instanceof DetailScrollableViewPager) && viewPagerFragmentComponent.LJIILL().getConfig().LIZ.LIZ.LIZ) {
            ScrollableViewPager scrollableViewPager4 = viewPagerFragmentComponent.f;
            if ((scrollableViewPager4 instanceof DetailScrollableViewPager) && (detailScrollableViewPager = (DetailScrollableViewPager) scrollableViewPager4) != null) {
                detailScrollableViewPager.setScrollableInterceptor(new InterfaceC828170WUa() { // from class: X.0LP8
                    @Override // X.InterfaceC828170WUa
                    public final boolean LIZ(Context context) {
                        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                        String strLIZ = C549580LaD.LIZ(viewPagerFragmentComponent.LJIILL());
                        ViewPagerFragmentComponent viewPagerFragmentComponent2 = viewPagerFragmentComponent;
                        Aweme awemeLJJL = viewPagerFragmentComponent2.LJIILL().R90().mAdapter.LJJL(viewPagerFragmentComponent2.LJIILL().Iw().LJIJJLI());
                        if (!C21629519e6.LJJLIIIJLJLI(awemeLJJL)) {
                            awemeLJJL = null;
                        }
                        return feedPinchService.supportHighPriorityToProfile(context, strLIZ, awemeLJJL, viewPagerFragmentComponent.LJIILL().Iw().LJIJJ());
                    }

                    @Override // X.InterfaceC828170WUa
                    public final boolean isInLeftSlideArea(Context context, float f, float f2) {
                        return FeedPinchService.INSTANCE.isInLeftSlideArea(context, f, f2);
                    }
                });
            }
        }
        viewPagerFragmentComponent.LJIL().xl1(viewPagerFragmentComponent.LJIILL().getActivity(), new AObserverS256S0100000_26(viewPagerFragmentComponent, 7));
        viewPagerFragmentComponent.LJIL().zl1(viewPagerFragmentComponent.LJIILL().getActivity(), new AObserverS272S0100000_44(viewPagerFragmentComponent, 12));
        viewPagerFragmentComponent.LJIL().yl1(viewPagerFragmentComponent.LJIILL().getActivity(), new AObserverS256S0100000_26(viewPagerFragmentComponent, 8));
        viewPagerFragmentComponent.c = BusinessComponentServiceUtils.newScrollSwitchHelper(viewPagerFragmentComponent.LJIILL().getActivity(), viewPagerFragmentComponent.f, viewPagerFragmentComponent.e);
        C858760Xfj c858760Xfj = viewPagerFragmentComponent.e;
        if (c858760Xfj != null) {
            c858760Xfj.notifyDataSetChanged();
        }
        viewPagerFragmentComponent.LJIL().Hl1(C1BQP.LIZ(), "page_feed", false);
        viewPagerFragmentComponent.LJIJJLI(viewPagerFragmentComponent.LJIILL().getConfig().LIZ.LIZ.LIZIZ);
        viewPagerFragmentComponent.LJIL().ul1(viewPagerFragmentComponent.LJIILL().getActivity(), new AObserverS258S0100000_28(viewPagerFragmentComponent, 7));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C546350LOc c546350LOcLIZIZ = NitaOptInflate.LIZIZ(R.layout.__res_0x7f0d0b25, getActivity());
        C20123413hl.LIZIZ(Boolean.valueOf(c546350LOcLIZIZ.LIZIZ), C549580LaD.LIZ((UltraDetailFeedContextImpl) this.c.getValue()), "fragment_xml_cache");
        return c546350LOcLIZIZ.LIZ;
    }
}
