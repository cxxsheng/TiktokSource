package com.ss.android.ugc.aweme.sidebar.combine;

import X.AbstractC21647719h2;
import X.C0XPU;
import X.C0XT5;
import X.C1BQX;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1853410yDo;
import X.InterfaceC852170XOi;
import X.InterfaceC852380XPd;
import X.InterfaceC858790Xfm;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.crash.Ensure;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.ui.view.MainScrollableViewPager;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HomeSideBarFragmentV2New extends CommonPageFragment implements InterfaceC1853410yDo, ViewPager.OnPageChangeListener, InterfaceC858790Xfm {
    public MainScrollableViewPager c;
    public AbstractC21647719h2 d;
    public boolean e;
    public C0XPU f;
    public boolean g;
    public final Lazy h;

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sidebar/combine/HomeSideBarFragmentV2New";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HomeSideBarFragmentV2New";
    }

    @Override // X.InterfaceC1853410yDo
    public final String getTetrisPageName() {
        return "page_side_bar";
    }

    @Override // X.InterfaceC858790Xfm
    public final boolean SU() {
        return C0XT5.LIZ();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.onPause("left_sidebar");
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.onResume("left_sidebar");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.LJJL("left_sidebar");
        }
        this.g = true;
        this.f = null;
    }

    public HomeSideBarFragmentV2New() {
        if (C0XT5.LIZ()) {
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIILIIL(new Runnable() { // from class: X.0XPW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XPX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
                            if (mainActivityLifecycleOwner != null) {
                                C788130Up6.LIZ.getClass();
                                IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, mainActivityLifecycleOwner);
                                if (iScrollSwitchAbility != null) {
                                    iScrollSwitchAbility.g41("page_side_bar");
                                } else {
                                    C1BQX.LIZIZ.LIZ("HomeSideBarFragV2New", "get IScrollSwitchAbility null");
                                }
                            }
                        }
                    });
                }
            }, "side");
        }
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 729));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.Tl0("left_sidebar");
        }
        MainScrollableViewPager mainScrollableViewPager = this.c;
        if (mainScrollableViewPager != null) {
            mainScrollableViewPager.LJJIJLIJ(this);
        }
        MainScrollableViewPager mainScrollableViewPager2 = this.c;
        if (mainScrollableViewPager2 != null) {
            ((ArrayList) mainScrollableViewPager2.P4).remove(this.h.getValue());
        }
    }

    public final C0XPU uV() {
        HomeSideBarLogicManager homeSideBarLogicManagerUl = null;
        if (this.g) {
            return null;
        }
        C0XPU c0xpu = this.f;
        if (c0xpu != null) {
            return c0xpu;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC852170XOi interfaceC852170XOi = (InterfaceC852170XOi) C788130Up6.LJFF(InterfaceC852170XOi.class, activity);
            if (interfaceC852170XOi != null) {
                homeSideBarLogicManagerUl = interfaceC852170XOi.ul("left_sidebar");
            }
            this.f = homeSideBarLogicManagerUl;
        }
        return homeSideBarLogicManagerUl;
    }

    @Override // X.InterfaceC1853410yDo
    public final Fragment getFragmentByName(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return null;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.Ql0(i, "left_sidebar");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b337213", (String) null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AbstractC21647719h2.w.getClass();
            this.d = C565630M0g.LIZ(activity);
        }
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.LLJJJ("left_sidebar");
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        AbstractC21647719h2 abstractC21647719h2 = this.d;
        if (abstractC21647719h2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollStateManager");
            abstractC21647719h2 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(abstractC21647719h2.getPagerNameByIndex(i), "page_side_bar");
        if ((C0XT5.LIZ() || LargeFontModeService.LIZ().fontHotSwitchEnable()) && zAreEqual && this.e) {
            C1BQX.LIZIZ.LIZLLL("HomeSideBarFragV2New", "selected Repeat，do nothing");
            return;
        }
        if (zAreEqual) {
            C0XPU c0xpuUV = uV();
            if (c0xpuUV != null) {
                c0xpuUV.gM0("left_sidebar");
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageShowParams pageShowParams = new PageShowParams();
            pageShowParams.setReuse(true);
            btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
        } else if (this.e) {
            C0XPU c0xpuUV2 = uV();
            if (c0xpuUV2 != null) {
                c0xpuUV2.cS("left_sidebar");
            }
            BtmSDK.INSTANCE.onPageHide((Fragment) this, Boolean.FALSE);
        }
        C0XPU c0xpuUV3 = uV();
        if (c0xpuUV3 != null) {
            c0xpuUV3.W71("left_sidebar");
        }
        this.e = zAreEqual;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ScrollableViewPager viewPager;
        MainScrollableViewPager mainScrollableViewPager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.uz("left_sidebar");
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C788130Up6.LIZ.getClass();
            IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, activity);
            AbstractC21647719h2 abstractC21647719h2 = null;
            if (iScrollSwitchAbility != null) {
                viewPager = iScrollSwitchAbility.getViewPager();
            } else {
                viewPager = null;
            }
            if (viewPager instanceof MainScrollableViewPager) {
                mainScrollableViewPager = (MainScrollableViewPager) viewPager;
            } else {
                mainScrollableViewPager = null;
            }
            this.c = mainScrollableViewPager;
            if (mainScrollableViewPager != null) {
                Object value = this.h.getValue();
                List<InterfaceC852380XPd> list = mainScrollableViewPager.P4;
                if (list != null && !((ArrayList) list).contains(value)) {
                    ((ArrayList) mainScrollableViewPager.P4).add(value);
                }
            }
            MainScrollableViewPager mainScrollableViewPager2 = this.c;
            if (mainScrollableViewPager2 != null) {
                mainScrollableViewPager2.LIZJ(this);
            }
            if (C0XT5.LIZ() || LargeFontModeService.LIZ().fontHotSwitchEnable()) {
                AbstractC21647719h2 abstractC21647719h22 = this.d;
                if (abstractC21647719h22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollStateManager");
                    abstractC21647719h22 = null;
                }
                if (abstractC21647719h22.isCurrentPager("page_side_bar")) {
                    AbstractC21647719h2 abstractC21647719h23 = this.d;
                    if (abstractC21647719h23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scrollStateManager");
                    } else {
                        abstractC21647719h2 = abstractC21647719h23;
                    }
                    onPageSelected(abstractC21647719h2.kl1("page_side_bar"));
                }
            }
        }
        if (this.c == null) {
            Ensure.ensureNotReachHereWithLogType("HomeSideBar", new Throwable("mainRootViewPager is null"), "HomeSideBarFragV2New_RootViewPagerNull");
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            return c0xpuUV.fO0("left_sidebar", inflater);
        }
        return null;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        String strCurrentShowTab;
        C0XPU c0xpuUV;
        if (i == 0) {
            C0XPU c0xpuUV2 = uV();
            if (c0xpuUV2 != null) {
                c0xpuUV2.NX(1.0f - f, "left_sidebar");
                return;
            }
            return;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_profile") || (c0xpuUV = uV()) == null) {
            return;
        }
        c0xpuUV.jz0("left_sidebar");
    }
}
