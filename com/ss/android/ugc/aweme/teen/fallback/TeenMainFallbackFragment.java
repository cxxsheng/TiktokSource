package com.ss.android.ugc.aweme.teen.fallback;

import X.C1303600jv1;
import X.C1303660jv7;
import X.C1303680jv9;
import X.C1303720jvD;
import X.C1303730jvE;
import X.C1303750jvG;
import X.C23462091d;
import X.InterfaceC1303690jvA;
import X.InterfaceC1303740jvF;
import X.InterfaceC1303770jvI;
import X.InterfaceC1303780jvJ;
import X.InterfaceC1314980kDN;
import Y.ACallableS415S0100000_28;
import Y.AComparatorS81S0000000_28;
import Y.AObjectS144S0100000_4;
import Y.AObjectS165S0100000_28;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.teen.fallback.fragments.TeenSlideSettingsFallbackFragment;
import com.ss.android.ugc.aweme.teen.fallback.utils.ScrollableViewPagerFallback;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenMainFallbackFragment extends AbsFragment implements InterfaceC1303770jvI, InterfaceC1303780jvJ {
    public C1303720jvD mAdapter;
    public ScrollableViewPagerFallback mViewPager;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/fallback/TeenMainFallbackFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenMainFallbackFragment";
    }

    @Override // X.InterfaceC1303780jvJ
    public boolean isHomepageVisible() {
        return true;
    }

    private final void checkGrayscaleUpdate() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (appContextManager.isDouyinOS() || SettingsManager.getInstance().getIntValue("teen_mode_grayscale_update_version_code", 0) <= 0 || !(getActivity() instanceof InterfaceC1314980kDN)) {
            return;
        }
        AppDownloader.getInstance().setFileProviderAuthority(appContextManager.getApplicationContext().getPackageName());
        Task.call(new ACallableS415S0100000_28(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.teen.fallback.TeenMainFallbackFragment$checkGrayscaleUpdate$requestTagProvider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return TeenModeServiceProxy.INSTANCE.isRestartToTeenMode() ? 1 : 0;
            }
        }, 23), Task.BACKGROUND_EXECUTOR);
    }

    @Override // X.InterfaceC1303770jvI
    public boolean interruptBack(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1303660jv7 c1303660jv7LIZ = C23462091d.LIZ(activity);
        if (!c1303660jv7LIZ.isCurrentPager("teen_page_feed_fallback")) {
            c1303660jv7LIZ.a.LIZ(c1303660jv7LIZ.Yk1("teen_page_feed_fallback"));
            return true;
        }
        return false;
    }

    private final void initViewModel(FragmentActivity owner) {
        C1303660jv7 c1303660jv7LIZ = C23462091d.LIZ(owner);
        InterfaceC1303690jvA interfaceC1303690jvA = new InterfaceC1303690jvA() { // from class: X.0jvH
            @Override // X.InterfaceC1303690jvA
            public final int getValue() {
                ScrollableViewPagerFallback scrollableViewPagerFallback = this.LIZ.mViewPager;
                if (scrollableViewPagerFallback != null) {
                    return scrollableViewPagerFallback.getCurrentItem();
                }
                return 0;
            }

            @Override // X.InterfaceC1303690jvA
            public final void LIZ(int i) throws Resources.NotFoundException {
                ScrollableViewPagerFallback scrollableViewPagerFallback = this.LIZ.mViewPager;
                if (scrollableViewPagerFallback != null) {
                    scrollableViewPagerFallback.LJJJ(i, true);
                }
            }

            @Override // X.InterfaceC1303690jvA
            public final void setValue(int i) throws Resources.NotFoundException {
                ScrollableViewPagerFallback scrollableViewPagerFallback = this.LIZ.mViewPager;
                if (scrollableViewPagerFallback != null) {
                    scrollableViewPagerFallback.setCurrentItem(i);
                }
            }
        };
        c1303660jv7LIZ.getClass();
        C1303680jv9 c1303680jv9 = c1303660jv7LIZ.a;
        c1303680jv9.getClass();
        c1303680jv9.a = true;
        c1303680jv9.b = interfaceC1303690jvA;
        c1303660jv7LIZ.a.LIZIZ(c1303660jv7LIZ.Yk1("teen_page_feed_fallback"), true);
        AObjectS144S0100000_4 aObjectS144S0100000_4 = new AObjectS144S0100000_4(c1303660jv7LIZ, 266);
        Intrinsics.checkNotNullParameter(owner, "owner");
        c1303660jv7LIZ.i.observe(owner, aObjectS144S0100000_4);
        c1303660jv7LIZ.d.observe(owner, new AObjectS165S0100000_28(this, 170));
        c1303660jv7LIZ.c.observe(owner, new AObjectS165S0100000_28(this, 171));
    }

    private final void initUi(final FragmentActivity fragmentActivity) throws Resources.NotFoundException, NoSuchMethodException, SecurityException {
        int i;
        this.mViewPager = (ScrollableViewPagerFallback) fragmentActivity.findViewById(R.id._4ly_res_0x7f0ac689);
        C1303750jvG c1303750jvG = new C1303750jvG();
        int size = 0;
        if (CollectionUtils.isEmpty(c1303750jvG.LIZ)) {
            i = 0;
        } else {
            Collections.sort(c1303750jvG.LIZ, new AComparatorS81S0000000_28(8));
            i = 1;
            for (int i2 = 1; i2 < ((ArrayList) c1303750jvG.LIZ).size(); i2++) {
                if (((C1303730jvE) ((ArrayList) c1303750jvG.LIZ).get(i2 - 1)).LJ != ((C1303730jvE) ((ArrayList) c1303750jvG.LIZ).get(i2)).LJ) {
                    i++;
                }
            }
        }
        ((ArrayList) c1303750jvG.LIZ).add(new C1303730jvE(C1303600jv1.class, "teen_page_feed_fallback", i, 1.0f));
        ((ArrayList) c1303750jvG.LIZ).add(new C1303730jvE(TeenSlideSettingsFallbackFragment.class, "teen_page_setting_fallback", 1, UIUtils.dip2Px(fragmentActivity, 250.0f) / UIUtils.getScreenWidth(fragmentActivity)));
        c1303750jvG.LIZIZ = new InterfaceC1303740jvF() { // from class: X.0jvC
            @Override // X.InterfaceC1303740jvF
            public final void LIZ() {
            }

            @Override // X.InterfaceC1303740jvF
            public final void LIZJ(HashMap<Integer, AbsFragment> fragments) {
                Intrinsics.checkNotNullParameter(fragments, "fragments");
            }

            @Override // X.InterfaceC1303740jvF
            public final void LIZIZ(List<C1303730jvE> mainPages) {
                Intrinsics.checkNotNullParameter(mainPages, "mainPages");
                C1303660jv7 c1303660jv7LIZ = C23462091d.LIZ(fragmentActivity);
                c1303660jv7LIZ.getClass();
                c1303660jv7LIZ.b.setValue(mainPages);
            }
        };
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        List<C1303730jvE> list = c1303750jvG.LIZ;
        if (!CollectionUtils.isEmpty(list)) {
            HashSet hashSet = new HashSet();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C1303730jvE c1303730jvE = (C1303730jvE) it.next();
                if (c1303730jvE != null) {
                    hashSet.add(Integer.valueOf(c1303730jvE.LJ));
                }
            }
            size = hashSet.size();
        }
        C1303720jvD c1303720jvD = new C1303720jvD(supportFragmentManager, size);
        c1303720jvD.h = c1303750jvG.LIZIZ;
        List<C1303730jvE> list2 = c1303750jvG.LIZ;
        c1303720jvD.c = list2;
        if (list2 != null && !((ArrayList) list2).isEmpty()) {
            c1303720jvD.d = new HashMap<>(c1303720jvD.c.size());
            c1303720jvD.e = new ArrayList();
            for (C1303730jvE c1303730jvE2 : c1303720jvD.c) {
                if (c1303730jvE2 != null) {
                    c1303720jvD.d.put(c1303730jvE2.LIZIZ, c1303730jvE2);
                    int i3 = c1303730jvE2.LJ;
                    if (i3 >= ((ArrayList) c1303720jvD.e).size()) {
                        ((ArrayList) c1303720jvD.e).add(i3, c1303730jvE2);
                    }
                }
            }
            InterfaceC1303740jvF interfaceC1303740jvF = c1303720jvD.h;
            if (interfaceC1303740jvF != null) {
                interfaceC1303740jvF.LIZIZ(c1303720jvD.e);
            }
            ((ArrayList) c1303720jvD.e).size();
        }
        this.mAdapter = c1303720jvD;
        ScrollableViewPagerFallback scrollableViewPagerFallback = this.mViewPager;
        if (scrollableViewPagerFallback != null) {
            scrollableViewPagerFallback.setOffscreenPageLimit(3);
        }
        ScrollableViewPagerFallback scrollableViewPagerFallback2 = this.mViewPager;
        if (scrollableViewPagerFallback2 != null) {
            scrollableViewPagerFallback2.setDescendantFocusability(131072);
        }
        ScrollableViewPagerFallback scrollableViewPagerFallback3 = this.mViewPager;
        if (scrollableViewPagerFallback3 != null) {
            scrollableViewPagerFallback3.setFocusable(true);
        }
        ScrollableViewPagerFallback scrollableViewPagerFallback4 = this.mViewPager;
        if (scrollableViewPagerFallback4 != null) {
            scrollableViewPagerFallback4.setFocusableInTouchMode(true);
        }
        ScrollableViewPagerFallback scrollableViewPagerFallback5 = this.mViewPager;
        if (scrollableViewPagerFallback5 != null) {
            scrollableViewPagerFallback5.setAdapter(this.mAdapter);
        }
        C1303720jvD c1303720jvD2 = this.mAdapter;
        if (c1303720jvD2 != null) {
            c1303720jvD2.notifyDataSetChanged();
        }
        ScrollableViewPagerFallback scrollableViewPagerFallback6 = this.mViewPager;
        if (scrollableViewPagerFallback6 != null) {
            scrollableViewPagerFallback6.LIZJ(new ViewPager.OnPageChangeListener() { // from class: X.0jv8
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i4) {
                    C23462091d.LIZ(fragmentActivity).g.setValue(Integer.valueOf(i4));
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i4) {
                    C23462091d.LIZ(fragmentActivity).f.setValue(Integer.valueOf(i4));
                    if (C23462091d.LIZ(fragmentActivity).isCurrentPager("teen_page_setting_fallback")) {
                        ScrollableViewPagerFallback scrollableViewPagerFallback7 = this.mViewPager;
                        if (scrollableViewPagerFallback7 != null) {
                            scrollableViewPagerFallback7.canScrollMonitor(true, scrollableViewPagerFallback7);
                            return;
                        }
                        return;
                    }
                    C23462091d.LIZ(fragmentActivity).isCurrentPager("teen_page_feed_fallback");
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i4, float f, int i5) {
                    C1303660jv7 c1303660jv7LIZ = C23462091d.LIZ(fragmentActivity);
                    if (Intrinsics.areEqual(c1303660jv7LIZ.getPagerNameByIndex(1), "teen_page_setting_fallback")) {
                        c1303660jv7LIZ.e.setValue(new Triple<>(Integer.valueOf(i4), Float.valueOf(f), Integer.valueOf(i5)));
                    }
                }
            });
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException, NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        initUi(activity);
        initViewModel(activity);
        checkGrayscaleUpdate();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3687, viewGroup, false);
    }
}
