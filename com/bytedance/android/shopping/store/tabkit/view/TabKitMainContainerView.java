package com.bytedance.android.shopping.store.tabkit.view;

import X.AbstractC603220NeX;
import X.C048J;
import X.C0XNL;
import X.C598070NRa;
import X.C603250Nea;
import X.C603310Neg;
import X.C603390Neo;
import X.C610960Nr1;
import X.InterfaceC603960Nfj;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.android.shopping.store.tabkit.TabKitAbilityConfig;
import com.bytedance.android.shopping.store.tabkit.TabKitHybridTabFragment;
import com.bytedance.android.shopping.store.tabkit.TabKitTabFragment;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class TabKitMainContainerView extends FrameLayout {
    public final ArrayList<C603390Neo> a;
    public AbstractC603220NeX b;
    public final HashMap<C603390Neo, Boolean> c;
    public final ArrayList<Fragment> d;
    public InterfaceC603960Nfj e;
    public boolean f;
    public WeakReference<TabKitHybridTabFragment> g;

    public final InterfaceC603960Nfj getOnPageChangeListener() {
        return this.e;
    }

    private final C603250Nea getViewModel() {
        AbstractC603220NeX abstractC603220NeX = this.b;
        if (abstractC603220NeX != null) {
            return abstractC603220NeX.c;
        }
        return null;
    }

    private final View getLandingWebView() {
        TabKitHybridTabFragment tabKitHybridTabFragment;
        IECLiveHybridComponent iECLiveHybridComponent;
        WeakReference<TabKitHybridTabFragment> weakReference = this.g;
        if (weakReference == null || (tabKitHybridTabFragment = weakReference.get()) == null || (iECLiveHybridComponent = tabKitHybridTabFragment.g) == null) {
            return null;
        }
        return iECLiveHybridComponent.getHybridView();
    }

    public final void setOnPageChangeListener(InterfaceC603960Nfj interfaceC603960Nfj) {
        this.e = interfaceC603960Nfj;
    }

    public final ScrollableViewPager LIZ(int i) {
        View childAt = getChildAt(i);
        if (childAt instanceof ScrollableViewPager) {
            return (ScrollableViewPager) childAt;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.v.TabKitMainContainerView", "com_bytedance_android_shopping_store_tabkit_view_TabKitMainContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.viewpager.widget.ViewPager, com.bytedance.android.shopping.store.tabkit.view.ScrollableViewPager] */
    public final void LIZIZ(List<C603390Neo> list) {
        TabKitTabFragment tabKitTabFragmentKl1;
        boolean z;
        MutableLiveData<C598070NRa> mutableLiveData;
        C598070NRa value;
        C603390Neo c603390Neo;
        TabKitAbilityConfig tabKitAbilityConfigCl1;
        MutableLiveData<Boolean> mutableLiveData2;
        C603390Neo c603390Neo2;
        TabKitHybridTabFragment tabKitHybridTabFragment;
        C603250Nea viewModel;
        MutableLiveData<Boolean> mutableLiveData3;
        final ?? frameLayout;
        FragmentManager childFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        for (View view : ViewKt.getChildren(this)) {
            if (!Intrinsics.areEqual(view, getLandingWebView())) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
            }
        }
        this.a.clear();
        this.c.clear();
        if (list != null) {
            this.a.addAll(list);
        }
        AbstractC603220NeX abstractC603220NeX = this.b;
        if (abstractC603220NeX != null && (childFragmentManager = abstractC603220NeX.getChildFragmentManager()) != null && (fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction()) != null) {
            Iterator<Fragment> it = this.d.iterator();
            while (it.hasNext()) {
                fragmentTransactionBeginTransaction.remove(it.next());
            }
            fragmentTransactionBeginTransaction.commitNow();
        }
        this.d.clear();
        Iterator<C603390Neo> it2 = this.a.iterator();
        while (true) {
            tabKitTabFragmentKl1 = null;
            z = false;
            if (!it2.hasNext()) {
                break;
            }
            C603390Neo next = it2.next();
            this.c.put(next, Boolean.FALSE);
            if (next.LJI()) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                frameLayout = new ScrollableViewPager(context, null);
                frameLayout.setOffscreenPageLimit(4);
                frameLayout.setScrollable(false);
                frameLayout.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0Nff
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                        InterfaceC603960Nfj onPageChangeListener = this.a.getOnPageChangeListener();
                        if (onPageChangeListener != null) {
                            onPageChangeListener.LJLIIIL(frameLayout);
                        }
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                        InterfaceC603960Nfj onPageChangeListener = this.a.getOnPageChangeListener();
                        if (onPageChangeListener != null) {
                            onPageChangeListener.LJJIIZI(frameLayout, i);
                        }
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                        InterfaceC603960Nfj onPageChangeListener = this.a.getOnPageChangeListener();
                        if (onPageChangeListener != null) {
                            onPageChangeListener.LJJIIJ(frameLayout, i, i2);
                        }
                    }
                });
            } else {
                frameLayout = new FrameLayout(getContext());
            }
            frameLayout.setId(ViewCompat.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.android.shopping.store.tabkit.view.TabKitMainContainerView.updateHomeTabs()");
            C048J.LIZ(this, frameLayout);
        }
        C603250Nea viewModel2 = getViewModel();
        if (viewModel2 != null && (tabKitAbilityConfigCl1 = viewModel2.cl1()) != null && tabKitAbilityConfigCl1.LIZ("web_landing_opt") == 2) {
            View landingWebView = getLandingWebView();
            if (landingWebView != null) {
                landingWebView.bringToFront();
            }
            if (!this.f) {
                ArrayList<C603390Neo> arrayList = this.a;
                if (arrayList.size() == 1 && (c603390Neo2 = arrayList.get(0)) != null) {
                    if (c603390Neo2.LJIJJ && ExtensionsKt.LJIIL(c603390Neo2) && (viewModel = getViewModel()) != null && (mutableLiveData3 = viewModel.A) != null && Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.FALSE)) {
                        z = true;
                    }
                    this.f = z;
                    if (z) {
                        C603250Nea viewModel3 = getViewModel();
                        if (viewModel3 != null) {
                            tabKitTabFragmentKl1 = viewModel3.kl1(c603390Neo2, true);
                        }
                        if ((tabKitTabFragmentKl1 instanceof TabKitHybridTabFragment) && (tabKitHybridTabFragment = (TabKitHybridTabFragment) tabKitTabFragmentKl1) != null) {
                            this.g = new WeakReference<>(tabKitHybridTabFragment);
                            tabKitHybridTabFragment.f7277m = this;
                        }
                    }
                }
            } else {
                C603250Nea viewModel4 = getViewModel();
                if (viewModel4 != null && (mutableLiveData2 = viewModel4.A) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                    this.f = false;
                    TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0NfA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TabKitHybridTabFragment tabKitHybridTabFragment2;
                            C599060NUv c599060NUv;
                            View hybridView;
                            View hybridView2;
                            WeakReference<TabKitHybridTabFragment> weakReference = this.a.g;
                            if (weakReference != null && (tabKitHybridTabFragment2 = weakReference.get()) != null && (c599060NUv = tabKitHybridTabFragment2.f) != null) {
                                List<View> children = ViewKt.getChildren(c599060NUv);
                                IECLiveHybridComponent iECLiveHybridComponent = tabKitHybridTabFragment2.g;
                                View hybridView3 = null;
                                if (iECLiveHybridComponent != null) {
                                    hybridView = iECLiveHybridComponent.getHybridView();
                                } else {
                                    hybridView = null;
                                }
                                if (!CollectionsKt___CollectionsKt.contains(children, hybridView)) {
                                    IECLiveHybridComponent iECLiveHybridComponent2 = tabKitHybridTabFragment2.g;
                                    if (iECLiveHybridComponent2 != null && (hybridView2 = iECLiveHybridComponent2.getHybridView()) != null) {
                                        ExtensionsKt.LJIILJJIL(hybridView2);
                                    }
                                    IECLiveHybridComponent iECLiveHybridComponent3 = tabKitHybridTabFragment2.g;
                                    if (iECLiveHybridComponent3 != null) {
                                        hybridView3 = iECLiveHybridComponent3.getHybridView();
                                    }
                                    c599060NUv.addView(hybridView3);
                                }
                            }
                        }
                    });
                }
            }
        }
        C603250Nea viewModel5 = getViewModel();
        if (viewModel5 != null && (mutableLiveData = viewModel5.k) != null && (value = mutableLiveData.getValue()) != null && (c603390Neo = value.LIZ) != null) {
            setCurrentTab(c603390Neo);
        }
    }

    public final void setCurrentTab(C603390Neo tab) throws Resources.NotFoundException {
        ScrollableViewPager scrollableViewPagerLIZ;
        C603310Neg c603310NegLJFF;
        Integer numLIZJ;
        TabKitAbilityConfig tabKitAbilityConfigCl1;
        FragmentManager childFragmentManager;
        TabKitTabFragment tabKitTabFragmentKl1;
        TabKitTabFragment tabKitTabFragmentKl12;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Pair<Integer, Integer> pair = tab.LJIIZILJ;
        int iIntValue = pair.getFirst().intValue();
        Integer second = pair.getSecond();
        for (View view : ViewKt.getChildren(this)) {
            if (!Intrinsics.areEqual(view, getLandingWebView())) {
                view.setVisibility(4);
            }
        }
        View childAt = getChildAt(iIntValue);
        if (childAt != null) {
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(childAt);
        }
        C603390Neo c603390Neo = tab.LJIILLIIL;
        if (c603390Neo == null) {
            c603390Neo = tab;
        }
        AbstractC603220NeX abstractC603220NeX = this.b;
        boolean z = true;
        if (abstractC603220NeX != null && (childFragmentManager = abstractC603220NeX.getChildFragmentManager()) != null && Intrinsics.areEqual(this.c.get(c603390Neo), Boolean.FALSE)) {
            int iIntValue2 = c603390Neo.LJIIZILJ.getFirst().intValue();
            View childAt2 = getChildAt(iIntValue2);
            if (c603390Neo.LJI()) {
                ScrollableViewPager scrollableViewPagerLIZ2 = LIZ(iIntValue2);
                if (scrollableViewPagerLIZ2 != null) {
                    C610960Nr1 c610960Nr1 = new C610960Nr1(childFragmentManager);
                    List<C603390Neo> listLJIIL = c603390Neo.LJIIL();
                    if (listLJIIL != null) {
                        for (C603390Neo c603390Neo2 : listLJIIL) {
                            C603250Nea viewModel = getViewModel();
                            if (viewModel != null && (tabKitTabFragmentKl12 = viewModel.kl1(c603390Neo2, true)) != null) {
                                c610960Nr1.a.add(tabKitTabFragmentKl12);
                            }
                        }
                    }
                    this.d.addAll(c610960Nr1.a);
                    scrollableViewPagerLIZ2.setAdapter(c610960Nr1);
                    PagerAdapter adapter = scrollableViewPagerLIZ2.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                }
            } else {
                C603250Nea viewModel2 = getViewModel();
                if (viewModel2 != null && (tabKitTabFragmentKl1 = viewModel2.kl1(c603390Neo, true)) != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.add(childAt2.getId(), tabKitTabFragmentKl1);
                    fragmentTransactionBeginTransaction.commitNow();
                    this.d.add(tabKitTabFragmentKl1);
                }
            }
            this.c.put(c603390Neo, Boolean.TRUE);
        }
        if (second != null && (scrollableViewPagerLIZ = LIZ(iIntValue)) != null) {
            C603250Nea viewModel3 = getViewModel();
            if (viewModel3 != null && (tabKitAbilityConfigCl1 = viewModel3.cl1()) != null && tabKitAbilityConfigCl1.LIZIZ("web_nested_scroll")) {
                scrollableViewPagerLIZ.setScrollable(true);
            } else {
                if (!ExtensionsKt.LJIIJ(tab) && ((c603310NegLJFF = tab.LJFF()) == null || (numLIZJ = c603310NegLJFF.LIZJ()) == null || numLIZJ.intValue() != 4)) {
                    z = false;
                }
                scrollableViewPagerLIZ.setScrollable(z);
            }
            scrollableViewPagerLIZ.setCurrentItem(second.intValue(), false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabKitMainContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.c = new HashMap<>();
        this.d = new ArrayList<>();
    }
}
