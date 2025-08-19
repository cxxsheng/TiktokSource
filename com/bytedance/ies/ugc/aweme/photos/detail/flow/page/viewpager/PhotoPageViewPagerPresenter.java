package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.viewpager;

import X.AbstractC1071370dsS;
import X.C1071360dsR;
import X.C1071660dsv;
import X.C1076210e0G;
import X.C1229190hz0;
import X.C1229290hzA;
import X.C1231530i2m;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.related_recommend.RelatedRecExitEvent;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.viewpager.PhotoPageViewPagerPresenter;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.PhotoPageScrollContainerBehavior;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public final class PhotoPageViewPagerPresenter extends AbstractC1071370dsS {
    public AppBarLayout i;
    public TabLayout j;
    public ViewPager k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public C1231530i2m f7788m;
    public C1071360dsR n;
    public boolean o;
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS857S0100000_26(this, 11), null);
    public final Lazy p = CommonUtilsKt.LJJIIZ(new ALambdaS857S0100000_26(this, 10));
    public boolean q = true;

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        ViewPager viewPager = this.k;
        AppBarLayout appBarLayout = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.clearOnPageChangeListeners();
        AppBarLayout appBarLayout2 = this.i;
        if (appBarLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
        } else {
            appBarLayout = appBarLayout2;
        }
        appBarLayout.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.p.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43, types: [X.0dsR, androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks] */
    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() throws Resources.NotFoundException {
        CoordinatorLayout.Behavior behavior;
        Object objCreateFailure;
        Object objCreateFailure2;
        PhotoPageScrollContainerBehavior photoPageScrollContainerBehavior;
        CoordinatorLayout.LayoutParams layoutParams;
        this.i = (AppBarLayout) LJJII(R.id.a06);
        this.l = LJJII(R.id.syk);
        this.j = (TabLayout) LJJII(R.id.s_9_res_0x7f0a7f26);
        this.k = (ViewPager) LJJII(R.id.s___res_0x7f0a7f28);
        Context context = getContext();
        TabLayout tabLayout = this.j;
        Object obj = null;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        ViewUtilsKt.LJIIJ(LargeFontStyleHelper.Attr.LJJIII(context), tabLayout);
        ViewExKt.LIZJ(LargeFontStyleHelper.Attr.LJJIIJ(context), tabLayout);
        C1229190hz0 c1229190hz0 = C1229290hzA.LIZ;
        ((ConcurrentHashMap) c1229190hz0.LIZ).clear();
        ((ConcurrentHashMap) c1229190hz0.LIZIZ).clear();
        c1229190hz0.LIZJ = false;
        c1229190hz0.LIZLLL = false;
        ThreadUtils.LIZ(c1229190hz0.LJ);
        ViewPager viewPager = this.k;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        ViewExtensionsKt.LJIIIIZZ(viewPager);
        LifecycleOwner lifecycleOwnerLIZIZ = C1076210e0G.LIZIZ(getOwner());
        Intrinsics.checkNotNull(lifecycleOwnerLIZIZ, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        FragmentManager childFragmentManager = ((Fragment) lifecycleOwnerLIZIZ).getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        C1231530i2m c1231530i2m = new C1231530i2m(childFragmentManager, LJJIJIL(), (C1071660dsv) this.h.getValue());
        this.f7788m = c1231530i2m;
        viewPager.setAdapter(c1231530i2m);
        viewPager.setNestedScrollingEnabled(true);
        viewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0i2j
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                boolean z;
                ((C1071660dsv) this.a.h.getValue()).B.setValue(Integer.valueOf(i));
                PhotoPageViewPagerPresenter photoPageViewPagerPresenter = this.a;
                C1231530i2m c1231530i2m2 = null;
                if (i != 0) {
                    if (i != 1) {
                        photoPageViewPagerPresenter.getClass();
                    } else {
                        View view = photoPageViewPagerPresenter.l;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bottomCommentBar");
                            view = null;
                        }
                        ViewExtensionsKt.makeGone(view);
                    }
                } else {
                    View view2 = photoPageViewPagerPresenter.l;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomCommentBar");
                        view2 = null;
                    }
                    ViewExtensionsKt.LJIIIIZZ(view2);
                }
                PhotoPageViewPagerPresenter photoPageViewPagerPresenter2 = this.a;
                photoPageViewPagerPresenter2.getClass();
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (!photoPageViewPagerPresenter2.q) {
                        C1231530i2m c1231530i2m3 = photoPageViewPagerPresenter2.f7788m;
                        if (c1231530i2m3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewPagerAdapter");
                            c1231530i2m3 = null;
                        }
                        InterfaceC1231300i2P interfaceC1231300i2P = c1231530i2m3.c;
                        if (interfaceC1231300i2P != null) {
                            interfaceC1231300i2P.M70(new C1229730hzs(new C1BCP((String) null, (String) null, (String) null, 15)), IDispatcher.EventType.STICKY_CONSUMED_REPEAT);
                        }
                    }
                    photoPageViewPagerPresenter2.q = false;
                } else {
                    C1231530i2m c1231530i2m4 = photoPageViewPagerPresenter2.f7788m;
                    if (c1231530i2m4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPagerAdapter");
                    } else {
                        c1231530i2m2 = c1231530i2m4;
                    }
                    InterfaceC1231300i2P interfaceC1231300i2P2 = c1231530i2m2.c;
                    if (interfaceC1231300i2P2 != null) {
                        interfaceC1231300i2P2.M70(new C1229680hzn(new C1230080i0R(RelatedRecExitEvent.ExitMethod.CHANGE_TAB.getValue(), 1)), IDispatcher.EventType.NONE);
                    }
                }
                PhotoPageViewPagerPresenter.LJJIZ(i, this.a.LJJIJIL().LIZIZ, this.a.LJJIJIL().LIZ.getEventType(), true);
            }
        });
        ViewGroup.LayoutParams layoutParams2 = viewPager.getLayoutParams();
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            behavior = layoutParams.getBehavior();
        } else {
            behavior = null;
        }
        if ((behavior instanceof PhotoPageScrollContainerBehavior) && (photoPageScrollContainerBehavior = (PhotoPageScrollContainerBehavior) behavior) != null) {
            photoPageScrollContainerBehavior.setViewPagerIndexLiveData(((C1071660dsv) this.h.getValue()).B);
        }
        TabLayout tabLayout2 = this.j;
        if (tabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout2 = null;
        }
        ViewExtensionsKt.LJIIIIZZ(tabLayout2);
        try {
            ViewPager viewPager2 = this.k;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            tabLayout2.setupWithViewPager(viewPager2);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.pag.vie4.PhotoPageViewPagerPresenter", "obi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LogLevel logLevel = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "PhotoPageViewPagerPresenter: photo detail page TabLayout setupWithViewPager failed");
        }
        tabLayout2.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.0i2Y
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabSelected(TabLayout.Tab tab) {
                C1229190hz0 c1229190hz02 = C1229290hzA.LIZ;
                PhotoPageViewPagerPresenter photoPageViewPagerPresenter = this.a;
                c1229190hz02.LIZIZ("sc_first_video_show_total");
                c1229190hz02.LIZIZ("sc_click_to_api");
                c1229190hz02.LIZ("rec_from_group_aweme_type", Integer.valueOf(photoPageViewPagerPresenter.LJJIJIL().LIZIZ.getAwemeType()));
                c1229190hz02.LIZ("previous_page", photoPageViewPagerPresenter.LJJIJIL().LIZ.getEventType());
                c1229190hz02.LIZ("enter_method", C1231410i2a.LIZ(photoPageViewPagerPresenter.LJJIJIL().LIZ.getEnterMethod()));
                c1229190hz02.LIZ("is_double_column", 1);
            }
        });
        AppBarLayout appBarLayout = this.i;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.p.getValue());
        View viewLJJIII = LJJIII(R.id.sxi);
        if (viewLJJIII != null) {
            ViewExtensionsKt.makeGone(viewLJJIII);
        }
        LifecycleOwner lifecycleOwnerLIZIZ2 = C1076210e0G.LIZIZ(getOwner());
        Intrinsics.checkNotNull(lifecycleOwnerLIZIZ2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        try {
            objCreateFailure2 = ((Fragment) lifecycleOwnerLIZIZ2).getChildFragmentManager();
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.ph.de.flo.pag.vie4.PhotoPageViewPagerPresenter", "obi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        final FragmentManager fragmentManager = (FragmentManager) obj;
        if (fragmentManager == 0) {
            return;
        }
        ?? r0 = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0dsR
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                if (f instanceof C1071270dsI) {
                    ((C1071660dsv) this.a.h.getValue()).A.setValue(Unit.INSTANCE);
                    PhotoPageViewPagerPresenter photoPageViewPagerPresenter = this.a;
                    C1071360dsR c1071360dsR = photoPageViewPagerPresenter.n;
                    if (c1071360dsR != null) {
                        fragmentManager.unregisterFragmentLifecycleCallbacks(c1071360dsR);
                        photoPageViewPagerPresenter.n = null;
                    }
                }
            }
        };
        this.n = r0;
        fragmentManager.registerFragmentLifecycleCallbacks(r0, false);
    }

    public static void LJJIZ(int i, Aweme aweme, String str, boolean z) {
        String str2;
        String aid;
        String uid;
        String str3;
        User author;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (z) {
            str2 = "click";
        } else {
            str2 = "landing";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        if (i == 0) {
            str3 = UGCMonitor.EVENT_COMMENT;
        } else {
            str3 = "recommend";
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", str3);
        eventMapBuilderNewBuilder.appendParam("recommend_switch_on", Boolean.valueOf(ComplianceServiceProvider.businessService().isPersonalRecommendOn()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_title_toast_tab", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.viewpager.PhotoPageViewPagerPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.viewpager.PhotoPageViewPagerPresenter", "mobEnterTab", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ZI)V", "0");
    }
}
