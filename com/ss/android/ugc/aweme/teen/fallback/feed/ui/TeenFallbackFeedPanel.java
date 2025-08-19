package com.ss.android.ugc.aweme.teen.fallback.feed.ui;

import X.C1300330jpk;
import X.C1300400jpr;
import X.C1303560jux;
import X.C1308360k2h;
import X.C1308390k2k;
import X.C2073607xb;
import X.InterfaceC1303590jv0;
import X.InterfaceC1978907iK;
import Y.AObjectS165S0100000_28;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.teen.fallback.feed.TeenFallbackPlayerImpl;
import com.ss.android.ugc.aweme.teen.fallback.feed.ui.FallbackVerticalViewPager;
import com.ss.android.ugc.aweme.teen.fallback.feed.ui.TeenFallbackFeedPanel;
import com.ss.android.ugc.aweme.teen.fallback.feed.ui.TeenFallbackFeedViewHolder;
import com.ss.android.ugc.aweme.teen.fallback.fragments.TeenRecommendFallbackFragment;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes22.dex */
public final class TeenFallbackFeedPanel implements InterfaceC1303590jv0 {
    public static final /* synthetic */ int p = 0;
    public final TeenRecommendFallbackFragment a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public FeedSwipeRefreshLayout e;
    public FallbackLoadMoreFrameLayout f;
    public FallbackVerticalViewPager g;
    public View h;
    public View i;
    public C1308360k2h j;
    public TeenFallbackFeedViewHolder k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C1308390k2k f12973m;
    public final C2073607xb n;
    public boolean o;

    public final C1300330jpk LIZJ() {
        return (C1300330jpk) this.b.getValue();
    }

    public final C1300400jpr LIZLLL() {
        return (C1300400jpr) this.c.getValue();
    }

    public final TeenFallbackFeedViewHolder LIZIZ() {
        TeenFallbackFeedViewHolder teenFallbackFeedViewHolder;
        FallbackVerticalViewPager fallbackVerticalViewPager = this.g;
        if (fallbackVerticalViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            fallbackVerticalViewPager = null;
        }
        if (LIZ(fallbackVerticalViewPager.getCurrentItem(), this.k)) {
            return this.k;
        }
        FallbackVerticalViewPager fallbackVerticalViewPager2 = this.g;
        if (fallbackVerticalViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            fallbackVerticalViewPager2 = null;
        }
        for (int childCount = fallbackVerticalViewPager2.getChildCount() - 1; -1 < childCount; childCount--) {
            FallbackVerticalViewPager fallbackVerticalViewPager3 = this.g;
            if (fallbackVerticalViewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                fallbackVerticalViewPager3 = null;
            }
            Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(fallbackVerticalViewPager3, childCount).getTag(R.id.z70);
            if (tag instanceof TeenFallbackFeedViewHolder) {
                teenFallbackFeedViewHolder = (TeenFallbackFeedViewHolder) tag;
            } else {
                teenFallbackFeedViewHolder = null;
            }
            FallbackVerticalViewPager fallbackVerticalViewPager4 = this.g;
            if (fallbackVerticalViewPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                fallbackVerticalViewPager4 = null;
            }
            if (LIZ(fallbackVerticalViewPager4.getCurrentItem(), teenFallbackFeedViewHolder)) {
                return teenFallbackFeedViewHolder;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.07xb] */
    public TeenFallbackFeedPanel(TeenRecommendFallbackFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 798));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 799));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 797));
        this.l = true;
        this.f12973m = new C1308390k2k();
        this.n = new InterfaceC1978907iK() { // from class: X.07xb
            @Override // X.InterfaceC1978907iK
            public final void onAdapterFinish() {
                TeenFallbackFeedViewHolder teenFallbackFeedViewHolder;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                FallbackVerticalViewPager fallbackVerticalViewPager = this.a.g;
                if (fallbackVerticalViewPager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    fallbackVerticalViewPager = null;
                }
                for (int childCount = fallbackVerticalViewPager.getChildCount() - 1; -1 < childCount; childCount--) {
                    FallbackVerticalViewPager fallbackVerticalViewPager2 = this.a.g;
                    if (fallbackVerticalViewPager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                        fallbackVerticalViewPager2 = null;
                    }
                    Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(fallbackVerticalViewPager2, childCount).getTag(R.id.z70);
                    if ((tag instanceof TeenFallbackFeedViewHolder) && (teenFallbackFeedViewHolder = (TeenFallbackFeedViewHolder) tag) != null) {
                        int i = C14HE.LJIJ;
                        Iterator it = CollectionsKt__CollectionsKt.emptyList().iterator();
                        while (it.hasNext()) {
                            ViewGroup.LayoutParams layoutParams = ((View) it.next()).getLayoutParams();
                            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                C14HE c14he = C920003bv.LIZ;
                                FragmentActivity activity = teenFallbackFeedViewHolder.b.getActivity();
                                c14he.getClass();
                                int iDp2px = UnitUtils.dp2px(C14HE.LJIIIZ(activity));
                                if (i == 0) {
                                    int i2 = marginLayoutParams.bottomMargin;
                                    if (i2 < iDp2px) {
                                        marginLayoutParams.bottomMargin = i2 + iDp2px;
                                    }
                                } else {
                                    int i3 = marginLayoutParams.bottomMargin;
                                    if (i3 >= iDp2px) {
                                        marginLayoutParams.bottomMargin = i3 - iDp2px;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1303590jv0
    public final void K3(String str, String str2) {
        if (Intrinsics.areEqual(str, "TEEN_TAB_HOME") && this.a.f) {
            TeenFallbackPlayerImpl teenFallbackPlayerImpl = LIZLLL().a;
            if (teenFallbackPlayerImpl != null) {
                teenFallbackPlayerImpl.b.resume();
                return;
            }
            return;
        }
        TeenFallbackPlayerImpl teenFallbackPlayerImpl2 = LIZLLL().a;
        if (teenFallbackPlayerImpl2 == null) {
            return;
        }
        teenFallbackPlayerImpl2.b.pause();
    }

    public final boolean LIZ(int i, TeenFallbackFeedViewHolder teenFallbackFeedViewHolder) {
        Aweme item;
        Aweme aweme;
        C1308360k2h c1308360k2h = this.j;
        String aid = null;
        if (c1308360k2h != null) {
            item = c1308360k2h.getItem(i);
        } else {
            item = null;
        }
        if (teenFallbackFeedViewHolder != null && (aweme = teenFallbackFeedViewHolder.r) != null) {
            String aid2 = aweme.getAid();
            if (item != null) {
                aid = item.getAid();
            }
            if (Intrinsics.areEqual(aid2, aid)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJ(View view, Bundle bundle) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        C1308360k2h c1308360k2h;
        OnBackPressedDispatcher onBackPressedDispatcher;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        if (view == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = (FeedSwipeRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(feedSwipeRefreshLayout, "<set-?>");
        this.e = feedSwipeRefreshLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie__res_0x7f0a3a5a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (FallbackLoadMoreFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ifb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (FallbackVerticalViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ifa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iez);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        FragmentActivity activity = this.a.getActivity();
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = null;
        if (activity != null) {
            c1308360k2h = new C1308360k2h(activity, this.a, this.f12973m);
        } else {
            c1308360k2h = null;
        }
        this.j = c1308360k2h;
        FallbackVerticalViewPager fallbackVerticalViewPager = this.g;
        if (fallbackVerticalViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            fallbackVerticalViewPager = null;
        }
        fallbackVerticalViewPager.setAdapter(this.j);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        FallbackVerticalViewPager fallbackVerticalViewPager2 = this.g;
        if (fallbackVerticalViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            fallbackVerticalViewPager2 = null;
        }
        fallbackVerticalViewPager2.LJFF(new ViewPager.OnPageChangeListener() { // from class: X.0jyb
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            booleanRef.element = true;
                            return;
                        }
                        return;
                    }
                    intRef.element = 1;
                    return;
                }
                intRef.element = 0;
                booleanRef.element = false;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                Aweme item;
                TeenRecommendFallbackFragment teenRecommendFallbackFragment;
                Aweme item2;
                String aid;
                String aid2;
                Integer numValueOf;
                C1300330jpk c1300330jpkLIZJ;
                MutableLiveData<Boolean> mutableLiveData4;
                String aid3;
                Aweme aweme;
                FragmentActivity activity2;
                int i2;
                C1308360k2h c1308360k2h2 = this.j;
                String aid4 = null;
                if (c1308360k2h2 != null) {
                    item = c1308360k2h2.getItem(i);
                } else {
                    item = null;
                }
                Ref.IntRef intRef2 = intRef;
                if (intRef2.element == 0) {
                    if (booleanRef.element) {
                        i2 = 2;
                    } else {
                        i2 = 3;
                    }
                    intRef2.element = i2;
                }
                TeenRecommendFallbackFragment teenRecommendFallbackFragment2 = this.a;
                if (teenRecommendFallbackFragment2 instanceof TeenRecommendFallbackFragment) {
                    teenRecommendFallbackFragment = teenRecommendFallbackFragment2;
                } else {
                    teenRecommendFallbackFragment = null;
                }
                if (teenRecommendFallbackFragment != null && teenRecommendFallbackFragment.f && (activity2 = teenRecommendFallbackFragment2.getActivity()) != null) {
                    C23462091d.LIZ(activity2).h.setValue(item);
                }
                TeenFallbackFeedPanel teenFallbackFeedPanel = this;
                TeenFallbackFeedViewHolder teenFallbackFeedViewHolderLIZIZ = teenFallbackFeedPanel.LIZIZ();
                Aweme value = teenFallbackFeedPanel.LIZLLL().c.getValue();
                C1308360k2h c1308360k2h3 = teenFallbackFeedPanel.j;
                if (c1308360k2h3 != null) {
                    item2 = c1308360k2h3.getItem(i);
                } else {
                    item2 = null;
                }
                if (value != null) {
                    aid = value.getAid();
                } else {
                    aid = null;
                }
                if (item2 != null) {
                    aid2 = item2.getAid();
                } else {
                    aid2 = null;
                }
                if (!TextUtils.equals(aid, aid2)) {
                    if (teenFallbackFeedViewHolderLIZIZ != null && (aweme = teenFallbackFeedViewHolderLIZIZ.r) != null) {
                        aid3 = aweme.getAid();
                    } else {
                        aid3 = null;
                    }
                    if (item2 != null) {
                        aid4 = item2.getAid();
                    }
                    if (Intrinsics.areEqual(aid3, aid4)) {
                        teenFallbackFeedPanel.LIZLLL().getClass();
                        teenFallbackFeedPanel.LIZLLL().b = i;
                        teenFallbackFeedPanel.LIZLLL().c.setValue(item2);
                        TeenFallbackFeedViewHolder teenFallbackFeedViewHolder = teenFallbackFeedPanel.k;
                        if (teenFallbackFeedViewHolderLIZIZ != teenFallbackFeedViewHolder) {
                            if (teenFallbackFeedViewHolder != null) {
                                C1311620k7x c1311620k7x = teenFallbackFeedViewHolder.q;
                                C1311580k7t c1311580k7t = teenFallbackFeedViewHolder.w;
                                if (c1311580k7t == null) {
                                    c1311620k7x.getClass();
                                } else {
                                    int iIndexOf = c1311620k7x.d.indexOf(c1311580k7t);
                                    if (iIndexOf >= 0) {
                                        c1311620k7x.d.remove(iIndexOf);
                                    }
                                }
                                teenFallbackFeedViewHolder.q.f = false;
                                teenFallbackFeedViewHolder.e.setVisibility(0);
                            }
                            teenFallbackFeedPanel.k = teenFallbackFeedViewHolderLIZIZ;
                        }
                        if (teenFallbackFeedViewHolderLIZIZ != null) {
                            TeenFallbackFeedViewHolder.LIZIZ(teenFallbackFeedViewHolderLIZIZ, teenFallbackFeedViewHolderLIZIZ.u);
                        }
                    }
                }
                C1308360k2h c1308360k2h4 = teenFallbackFeedPanel.j;
                if (c1308360k2h4 != null && (numValueOf = Integer.valueOf(c1308360k2h4.getCount())) != null) {
                    if ((i == numValueOf.intValue() - 3 || (i == numValueOf.intValue() - 1 && numValueOf.intValue() <= 3)) && (c1300330jpkLIZJ = teenFallbackFeedPanel.LIZJ()) != null && (mutableLiveData4 = c1300330jpkLIZJ.e) != null) {
                        mutableLiveData4.setValue(Boolean.TRUE);
                    }
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                if (this.l && f == 0.0f && i2 == 0) {
                    onPageSelected(i);
                    this.l = false;
                }
            }
        });
        FallbackVerticalViewPager fallbackVerticalViewPager3 = this.g;
        if (fallbackVerticalViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            fallbackVerticalViewPager3 = null;
        }
        fallbackVerticalViewPager3.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0jyc
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (i == i5 && i2 == i6 && i4 == i8 && i3 == i7) {
                    return;
                }
                FallbackVerticalViewPager fallbackVerticalViewPager4 = this.a.g;
                View view3 = null;
                if (fallbackVerticalViewPager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    fallbackVerticalViewPager4 = null;
                }
                View view4 = this.a.h;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topSpace");
                    view4 = null;
                }
                View view5 = this.a.i;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomSpace");
                } else {
                    view3 = view5;
                }
                C14HE.LIZ(fallbackVerticalViewPager4, view4, view3, this.a.a.getActivity(), this.a.n);
            }
        });
        FeedSwipeRefreshLayout feedSwipeRefreshLayout3 = this.e;
        if (feedSwipeRefreshLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            feedSwipeRefreshLayout3 = null;
        }
        FallbackVerticalViewPager fallbackVerticalViewPager4 = this.g;
        if (fallbackVerticalViewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            fallbackVerticalViewPager4 = null;
        }
        feedSwipeRefreshLayout3.setViewPager(fallbackVerticalViewPager4);
        FallbackLoadMoreFrameLayout fallbackLoadMoreFrameLayout = this.f;
        if (fallbackLoadMoreFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadMoreLayout");
            fallbackLoadMoreFrameLayout = null;
        }
        fallbackLoadMoreFrameLayout.LIZJ();
        FallbackLoadMoreFrameLayout fallbackLoadMoreFrameLayout2 = this.f;
        if (fallbackLoadMoreFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadMoreLayout");
            fallbackLoadMoreFrameLayout2 = null;
        }
        FallbackVerticalViewPager fallbackVerticalViewPager5 = this.g;
        if (fallbackVerticalViewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            fallbackVerticalViewPager5 = null;
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout4 = this.e;
        if (feedSwipeRefreshLayout4 != null) {
            feedSwipeRefreshLayout2 = feedSwipeRefreshLayout4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        }
        fallbackLoadMoreFrameLayout2.b = fallbackVerticalViewPager5;
        fallbackLoadMoreFrameLayout2.c = feedSwipeRefreshLayout2;
        C1300330jpk c1300330jpkLIZJ = LIZJ();
        if (c1300330jpkLIZJ != null && (mutableLiveData3 = c1300330jpkLIZJ.b) != null) {
            mutableLiveData3.observe(this.a.getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 172));
        }
        C1300330jpk c1300330jpkLIZJ2 = LIZJ();
        if (c1300330jpkLIZJ2 != null && (mutableLiveData2 = c1300330jpkLIZJ2.c) != null) {
            mutableLiveData2.observe(this.a.getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 173));
        }
        C1300330jpk c1300330jpkLIZJ3 = LIZJ();
        if (c1300330jpkLIZJ3 != null && (mutableLiveData = c1300330jpkLIZJ3.d) != null) {
            mutableLiveData.observe(this.a.getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 174));
        }
        ((C1303560jux) this.d.getValue()).Zk1(this);
        final TeenRecommendFallbackFragment teenRecommendFallbackFragment = this.a;
        final ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(this, 796);
        Intrinsics.checkNotNullParameter(teenRecommendFallbackFragment, "<this>");
        OnBackPressedCallback onBackPressedCallback = new OnBackPressedCallback() { // from class: X.0FT9
            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackPressed() {
                if (!aLambdaS859S0100000_28.invoke().booleanValue()) {
                    setEnabled(false);
                    teenRecommendFallbackFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
                    setEnabled(true);
                }
                try {
                    C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.f.ui.TeenFallbackFeedPanel$addOnBackPressed$callback$1", "com_ss_android_ugc_aweme_teen_fallback_feed_ui_TeenFallbackFeedPanel$addOnBackPressed$callback$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true);
            }
        };
        FragmentActivity activity2 = teenRecommendFallbackFragment.getActivity();
        if (activity2 != null && (onBackPressedDispatcher = activity2.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.addCallback(teenRecommendFallbackFragment, onBackPressedCallback);
        }
    }
}
