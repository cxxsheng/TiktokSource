package com.ss.android.ugc.aweme.interest.quick.tab;

import X.AbstractC2269041Dkp;
import X.C1228740hyH;
import X.C1229770hzw;
import X.C1229800hzz;
import X.C1CUX;
import X.C2268951Dkg;
import X.C2269051Dkq;
import X.InterfaceC1229990i0I;
import Y.ACallableS16S1100000_26;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.interest.model.InterestPageParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class InterestPageTabPresenter extends AbstractC2269041Dkp {
    public C1228740hyH b;
    public final C2269051Dkq c = new C2269051Dkq(this);

    public final C2268951Dkg T() {
        InterestPageParam interestPageParam = this.a;
        if (interestPageParam != null) {
            return interestPageParam.getTabManager();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        C2268951Dkg c2268951DkgT = T();
        if (c2268951DkgT != null) {
            c2268951DkgT.onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        FragmentActivity fragmentActivity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        ViewPager2 viewPager2;
        C2268951Dkg tabManager;
        ViewPager2 viewPager22;
        C1228740hyH c1228740hyH;
        ViewPager2 viewPager23;
        Context context = getView().getContext();
        DuxTabLayout duxTabLayout = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            View view = getView();
            if (!(view instanceof ViewGroup) || view == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kpz)) == null || (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.kpx)) == null) {
                return;
            }
            View view2 = getView();
            if ((view2 instanceof ViewGroup) && view2 != null) {
                duxTabLayout = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kpv);
            }
            InterestPageParam interestPageParam = this.a;
            if (interestPageParam != null && interestPageParam.isMulti()) {
                if (duxTabLayout != null) {
                    C1229770hzw.LIZ(duxTabLayout, false, true, 1);
                    duxTabLayout.setTabTextSize(TypedValue.applyDimension(2, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else if (duxTabLayout != null) {
                ViewExtensionsKt.makeGone(duxTabLayout);
            }
            C2268951Dkg c2268951DkgT = T();
            if (c2268951DkgT != null) {
                C1228740hyH c1228740hyH2 = new C1228740hyH(new ALambdaS933S0100000_49(c2268951DkgT, 165));
                this.b = c1228740hyH2;
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                Lifecycle lifecycle = fragmentActivity.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                c1228740hyH2.LIZ(viewGroup, supportFragmentManager, lifecycle);
            }
            if (duxTabLayout != null && (c1228740hyH = this.b) != null && (viewPager23 = c1228740hyH.LIZJ) != null) {
                new C1CUX(duxTabLayout, viewPager23, new C1229800hzz(TiktokSkinHelper.isNightMode(), c1228740hyH)).LIZ();
            }
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.1Dkk
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:37:0x00c6  */
                /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>>] */
                /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r11 = this;
                        com.ss.android.ugc.aweme.interest.quick.tab.InterestPageTabPresenter r0 = r11.a
                        X.0hyH r4 = r0.b
                        r10 = 1
                        r3 = 0
                        if (r4 == 0) goto L81
                        X.1Dkg r5 = r0.T()
                        if (r5 == 0) goto L69
                        java.util.ArrayList r2 = new java.util.ArrayList
                        r2.<init>()
                        java.util.List<R extends X.0i2x> r0 = r5.LIZ
                        java.util.ArrayList r0 = (java.util.ArrayList) r0
                        java.util.Iterator r9 = r0.iterator()
                        r8 = 0
                    L1c:
                        boolean r0 = r9.hasNext()
                        if (r0 == 0) goto L6d
                        java.lang.Object r1 = r9.next()
                        int r7 = r8 + 1
                        if (r8 >= 0) goto L2d
                        kotlin.collections.CollectionsKt.throwIndexOverflow()
                    L2d:
                        r0 = 4
                        kotlin.Pair[] r6 = new kotlin.Pair[r0]
                        java.lang.String r0 = "tab_param"
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                        r6[r3] = r0
                        java.lang.String r1 = "position"
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        r6[r10] = r0
                        X.1Dkj r0 = r5.LIZLLL(r8)
                        java.lang.String r1 = r0.title()
                        java.lang.String r0 = "tab_title"
                        kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                        r0 = 2
                        r6[r0] = r1
                        java.lang.String r1 = "show_icon"
                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                        kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
                        r0 = 3
                        r6[r0] = r1
                        java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r6)
                        r2.add(r0)
                        r8 = r7
                        goto L1c
                    L69:
                        java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
                    L6d:
                        java.lang.String r0 = "pageInfo"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        r4.LIZIZ = r2
                        androidx.viewpager2.widget.ViewPager2 r0 = r4.LIZJ
                        if (r0 == 0) goto L81
                        androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
                        if (r0 == 0) goto L81
                        r0.notifyDataSetChanged()
                    L81:
                        com.ss.android.ugc.aweme.interest.quick.tab.InterestPageTabPresenter r0 = r11.a
                        com.ss.android.ugc.aweme.interest.model.InterestPageParam r0 = r0.a
                        if (r0 == 0) goto Lc6
                        int r0 = r0.getDefaultLandingTab()
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                        com.ss.android.ugc.aweme.interest.quick.tab.InterestPageTabPresenter r0 = r11.a
                        int r1 = r2.intValue()
                        if (r1 < 0) goto Lc6
                        X.1Dkg r0 = r0.T()
                        if (r0 == 0) goto Lc6
                        com.ss.android.ugc.aweme.interest.model.InterestPageParam r0 = r0.LIZLLL
                        java.util.List r0 = r0.getInterestLabelList()
                        int r0 = r0.size()
                        if (r1 >= r0) goto Lc6
                        int r1 = r2.intValue()
                    Lad:
                        com.ss.android.ugc.aweme.interest.quick.tab.InterestPageTabPresenter r0 = r11.a
                        X.0hyH r0 = r0.b
                        if (r0 == 0) goto Lba
                        androidx.viewpager2.widget.ViewPager2 r0 = r0.LIZJ
                        if (r0 == 0) goto Lba
                        r0.setCurrentItem(r1, r3)
                    Lba:
                        com.ss.android.ugc.aweme.interest.quick.tab.InterestPageTabPresenter r0 = r11.a
                        X.1Dkg r0 = r0.T()
                        if (r0 == 0) goto Lc5
                        r0.onCreate()
                    Lc5:
                        return
                    Lc6:
                        r1 = 0
                        goto Lad
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2268991Dkk.run():void");
                }
            });
            if (duxTabLayout != null) {
                duxTabLayout.setOnTabClickListener(new InterfaceC1229990i0I() { // from class: X.1Dkn
                    @Override // X.InterfaceC1229990i0I
                    public final void LIZ(DuxTabLayout.Tab tab) {
                        C1231630i2w c1231630i2wLJ;
                        ViewPager2 viewPager24;
                        C2268951Dkg c2268951DkgT2 = this.LIZ.T();
                        if (c2268951DkgT2 != null && (c1231630i2wLJ = c2268951DkgT2.LJ(tab.getPosition())) != null) {
                            C2268951Dkg c2268951DkgT3 = this.LIZ.T();
                            if (c2268951DkgT3 == null || tab.getPosition() != c2268951DkgT3.LIZJ) {
                                Task.callInBackground(new ACallableS16S1100000_26(c1231630i2wLJ, "click", 7));
                            }
                            C1228740hyH c1228740hyH3 = this.LIZ.b;
                            if (c1228740hyH3 != null && (viewPager24 = c1228740hyH3.LIZJ) != null) {
                                viewPager24.setCurrentItem(tab.getPosition(), false);
                            }
                        }
                    }
                });
            }
            InterestPageParam interestPageParam2 = this.a;
            if (interestPageParam2 != null && (tabManager = interestPageParam2.getTabManager()) != null) {
                int size = tabManager.LIZLLL.getInterestLabelList().size();
                C1228740hyH c1228740hyH3 = this.b;
                if (c1228740hyH3 != null && (viewPager22 = c1228740hyH3.LIZJ) != null) {
                    viewPager22.setOffscreenPageLimit(size);
                }
            }
            fragmentActivity.getLifecycle().addObserver(this.c);
            C1228740hyH c1228740hyH4 = this.b;
            if (c1228740hyH4 != null && (viewPager2 = c1228740hyH4.LIZJ) != null) {
                viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.1Dkl
                    public boolean a;

                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    public final void onPageScrollStateChanged(int i) {
                        super.onPageScrollStateChanged(i);
                        if (i == 1) {
                            this.a = true;
                        }
                    }

                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    public final void onPageSelected(int i) {
                        int currentItem;
                        ViewPager2 viewPager24;
                        super.onPageSelected(i);
                        if (this.a) {
                            this.a = false;
                            C2268951Dkg c2268951DkgT2 = this.b.T();
                            if (c2268951DkgT2 != null) {
                                C1228740hyH c1228740hyH5 = this.b.b;
                                if (c1228740hyH5 != null && (viewPager24 = c1228740hyH5.LIZJ) != null) {
                                    currentItem = viewPager24.getCurrentItem();
                                } else {
                                    currentItem = 0;
                                }
                                C1231630i2w c1231630i2wLJ = c2268951DkgT2.LJ(currentItem);
                                if (c1231630i2wLJ != null) {
                                    C2268951Dkg c2268951DkgT3 = this.b.T();
                                    if (c2268951DkgT3 == null || i != c2268951DkgT3.LIZJ) {
                                        Task.callInBackground(new ACallableS16S1100000_26(c1231630i2wLJ, "slide", 7));
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        C2268951Dkg c2268951DkgT4 = this.b.T();
                        if (c2268951DkgT4 != null && i != c2268951DkgT4.LIZJ && i >= 0 && i < ((ArrayList) c2268951DkgT4.LIZIZ).size()) {
                            ((InterfaceC2268971Dki) ((ArrayList) c2268951DkgT4.LIZIZ).get(i)).LIZ();
                            int size2 = ((ArrayList) c2268951DkgT4.LIZIZ).size();
                            int i2 = c2268951DkgT4.LIZJ;
                            if (i2 >= 0 && i2 < size2) {
                                ((InterfaceC2268971Dki) ((ArrayList) c2268951DkgT4.LIZIZ).get(i2)).LJJLIIIJL();
                            }
                            c2268951DkgT4.LIZJ = i;
                        }
                        InterestPageParam interestPageParam3 = this.b.a;
                        if (interestPageParam3 != null) {
                            interestPageParam3.setSelectTabPosition(i);
                        }
                    }
                });
            }
        }
    }
}
