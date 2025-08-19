package com.ss.android.ugc.aweme.teen.homepage.ui.proxy;

import X.C1303840jvP;
import X.C1303860jvR;
import X.C1303870jvS;
import X.InterfaceC1303850jvQ;
import Y.AComparatorS81S0000000_28;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenMainPageFragment;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenSlideSettingsFragment;
import com.ss.android.ugc.aweme.teen.homepage.ui.proxy.TeenMainFragmentProxy;
import com.ss.android.ugc.aweme.teen.homepage.ui.widget.ScrollableViewPager;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.profile.account.TeenProfileServiceImpl;
import com.ss.android.ugc.aweme.teen.profile.api.mob.TeenAuthorMobHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes22.dex */
public final class TeenMainFragmentProxy {
    public ScrollableViewPager LIZ;
    public C1303840jvP LIZIZ;

    public final void LIZ(final FragmentActivity activity) {
        ScrollableViewPager scrollableViewPager;
        int i;
        int iCoerceAtMost;
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewFindViewById = activity.findViewById(R.id.zjv);
        if (viewFindViewById instanceof ScrollableViewPager) {
            scrollableViewPager = (ScrollableViewPager) viewFindViewById;
        } else {
            scrollableViewPager = null;
        }
        this.LIZ = scrollableViewPager;
        C1303870jvS c1303870jvS = new C1303870jvS();
        int size = 0;
        if (CollectionUtils.isEmpty(c1303870jvS.LIZ)) {
            i = 0;
        } else {
            Collections.sort(c1303870jvS.LIZ, new AComparatorS81S0000000_28(6));
            i = 1;
            for (int i2 = 1; i2 < ((ArrayList) c1303870jvS.LIZ).size(); i2++) {
                if (((C1303860jvR) ((ArrayList) c1303870jvS.LIZ).get(i2 - 1)).LJ != ((C1303860jvR) ((ArrayList) c1303870jvS.LIZ).get(i2)).LJ) {
                    i++;
                }
            }
        }
        ((ArrayList) c1303870jvS.LIZ).add(new C1303860jvR(TeenMainPageFragment.class, "teen_page_feed", i, 1.0f));
        Class<? extends TeenAmeBaseFragment> clsLJIIIIZZ = TeenProfileServiceImpl.LJIIJ().LJIIIIZZ();
        if (clsLJIIIIZZ != null) {
            ((ArrayList) c1303870jvS.LIZ).add(new C1303860jvR(clsLJIIIIZZ, "teen_page_profile", 1, 1.0f));
        }
        int i3 = activity.getResources().getConfiguration().orientation;
        int screenWidth = UIUtils.getScreenWidth(activity);
        int screenHeight = UIUtils.getScreenHeight(activity);
        if (i3 == 2) {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtLeast(screenWidth, screenHeight);
        } else {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(screenWidth, screenHeight);
        }
        ((ArrayList) c1303870jvS.LIZ).add(new C1303860jvR(TeenSlideSettingsFragment.class, "teen_page_setting", 1, UIUtils.dip2Px(activity, 250.0f) / iCoerceAtMost));
        c1303870jvS.LIZIZ = new InterfaceC1303850jvQ() { // from class: X.0jvT
            @Override // X.InterfaceC1303850jvQ
            public final void LIZ() {
            }

            @Override // X.InterfaceC1303850jvQ
            public final void LIZJ(HashMap<Integer, TeenAmeBaseFragment> fragments) {
                Intrinsics.checkNotNullParameter(fragments, "fragments");
            }

            @Override // X.InterfaceC1303850jvQ
            public final void LIZIZ(List<C1303860jvR> mainPages) {
                Intrinsics.checkNotNullParameter(mainPages, "mainPages");
                ScrollSwitchViewModel.Companion.get(activity).setMainPages(mainPages);
            }
        };
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        List<C1303860jvR> list = c1303870jvS.LIZ;
        if (!CollectionUtils.isEmpty(list)) {
            HashSet hashSet = new HashSet();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C1303860jvR c1303860jvR = (C1303860jvR) it.next();
                if (c1303860jvR != null) {
                    hashSet.add(Integer.valueOf(c1303860jvR.LJ));
                }
            }
            size = hashSet.size();
        }
        C1303840jvP c1303840jvP = new C1303840jvP(supportFragmentManager, size);
        c1303840jvP.h = c1303870jvS.LIZIZ;
        List<C1303860jvR> list2 = c1303870jvS.LIZ;
        c1303840jvP.c = list2;
        if (list2 != null && !((ArrayList) list2).isEmpty()) {
            c1303840jvP.d = new HashMap<>(c1303840jvP.c.size());
            c1303840jvP.e = new ArrayList();
            for (C1303860jvR c1303860jvR2 : c1303840jvP.c) {
                if (c1303860jvR2 != null) {
                    c1303840jvP.d.put(c1303860jvR2.LIZIZ, c1303860jvR2);
                    int i4 = c1303860jvR2.LJ;
                    if (i4 >= ((ArrayList) c1303840jvP.e).size()) {
                        ((ArrayList) c1303840jvP.e).add(i4, c1303860jvR2);
                    }
                }
            }
            InterfaceC1303850jvQ interfaceC1303850jvQ = c1303840jvP.h;
            if (interfaceC1303850jvQ != null) {
                interfaceC1303850jvQ.LIZIZ(c1303840jvP.e);
            }
            ((ArrayList) c1303840jvP.e).size();
        }
        this.LIZIZ = c1303840jvP;
        ScrollableViewPager scrollableViewPager2 = this.LIZ;
        if (scrollableViewPager2 != null) {
            scrollableViewPager2.setOffscreenPageLimit(3);
        }
        ScrollableViewPager scrollableViewPager3 = this.LIZ;
        if (scrollableViewPager3 != null) {
            scrollableViewPager3.setDescendantFocusability(131072);
        }
        ScrollableViewPager scrollableViewPager4 = this.LIZ;
        if (scrollableViewPager4 != null) {
            scrollableViewPager4.setFocusable(true);
        }
        ScrollableViewPager scrollableViewPager5 = this.LIZ;
        if (scrollableViewPager5 != null) {
            scrollableViewPager5.setFocusableInTouchMode(true);
        }
        ScrollableViewPager scrollableViewPager6 = this.LIZ;
        if (scrollableViewPager6 != null) {
            scrollableViewPager6.setAdapter(this.LIZIZ);
        }
        C1303840jvP c1303840jvP2 = this.LIZIZ;
        if (c1303840jvP2 != null) {
            c1303840jvP2.notifyDataSetChanged();
        }
        ScrollableViewPager scrollableViewPager7 = this.LIZ;
        if (scrollableViewPager7 != null) {
            scrollableViewPager7.LIZJ(new ViewPager.OnPageChangeListener(this) { // from class: X.0jvW
                public final /* synthetic */ TeenMainFragmentProxy b;

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i5) {
                    ScrollSwitchViewModel.Companion.get(activity).setPageScrollStateChanged(i5);
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i5) {
                    Aweme aweme;
                    TeenSlideSettingsFragment teenSlideSettingsFragment;
                    ScrollSwitchViewModel.Companion companion = ScrollSwitchViewModel.Companion;
                    companion.get(activity).setPageSelectedPosition(i5);
                    String str = "slide";
                    TeenAmeBaseFragment teenAmeBaseFragmentLJJIII = null;
                    if (companion.get(activity).isCurrentPager("teen_page_setting")) {
                        C1303840jvP c1303840jvP3 = this.b.LIZIZ;
                        if (c1303840jvP3 != null) {
                            teenAmeBaseFragmentLJJIII = c1303840jvP3.LJJIII("teen_page_setting");
                        }
                        if ((teenAmeBaseFragmentLJJIII instanceof TeenSlideSettingsFragment) && (teenSlideSettingsFragment = (TeenSlideSettingsFragment) teenAmeBaseFragmentLJJIII) != null) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                            if (Intrinsics.areEqual(companion.get(activity).getSettingPageEnterMethod(), "click")) {
                                str = "click";
                            }
                            eventMapBuilderNewBuilder.appendParam("enter_method", str);
                            eventMapBuilderNewBuilder.appendParam("is_teen_mode", 1);
                            eventMapBuilderNewBuilder.appendParam("is_wallet_show", teenSlideSettingsFragment.h ? 1 : 0);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_navigation", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.homepage.ui.proxy.TeenMainFragmentProxy", "com.ss.android.ugc.aweme.teen.homepage.ui.proxy.TeenMainFragmentProxy$initPagers$2", "onPageSelected", "(I)V", "0");
                        }
                        ScrollableViewPager scrollableViewPager8 = this.b.LIZ;
                        if (scrollableViewPager8 != null) {
                            scrollableViewPager8.canScrollMonitor(true, scrollableViewPager8);
                        }
                    } else if (companion.get(activity).isCurrentPager("teen_page_feed")) {
                        if (i5 == 0) {
                            C1298460jmj.LIZ.onEvent("teen_homepage_hot_page_show", new LinkedHashMap());
                            C1304050jvk.LIZIZ("others_homepage", "slide");
                        }
                    } else if (companion.get(activity).isCurrentPager("teen_page_profile") && i5 == 1 && C1304050jvk.LIZ()) {
                        Object awemeInfo = companion.get(activity).getAwemeInfo();
                        if (awemeInfo instanceof Aweme) {
                            aweme = (Aweme) awemeInfo;
                        } else {
                            aweme = null;
                        }
                        TeenAuthorMobHelper.LIZ.getClass();
                        TeenAuthorMobHelper.LIZ(null, aweme, "homepage_hot", "slide_left");
                    }
                    companion.get(activity).setSettingPageEnterMethod("");
                }

                {
                    this.b = this;
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i5, float f, int i6) {
                    ScrollSwitchViewModel scrollSwitchViewModel = ScrollSwitchViewModel.Companion.get(activity);
                    if (Intrinsics.areEqual(scrollSwitchViewModel.getPagerNameByIndex(1), "teen_page_setting")) {
                        scrollSwitchViewModel.setPageScrolledPosition(i5, f, i6);
                    }
                    if (i5 != 0 || f != 0.0f || i6 != 0) {
                        EventBusWrapper.post(new C1303940jvZ());
                    }
                }
            });
        }
        TeenLaunchTaskUtils.LIZ(new ALambdaS553S0200000_28(this, activity, 87), AFLambdaS326S0000000_28.get$arr$(599));
    }
}
