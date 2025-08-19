package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode;

import X.AbstractC21647719h2;
import X.AnonymousClass0857;
import X.C1659820tBZ;
import X.C1679660thZ;
import X.C1BS2;
import X.C565630M0g;
import X.InterfaceC1659530tB6;
import X.InterfaceC1660210tCC;
import X.InterfaceC2287261EXx;
import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class UniCleanModeComponent extends AbsFeedComponent {
    public final Lazy j;
    public IPinchViewModel k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C1659820tBZ f9967m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "UniCleanModeComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        LJJZ("resume");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        FlippableViewPager viewPager;
        super.onDestroyView();
        C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
        if (iMFViewPagerAbility != null && (viewPager = iMFViewPagerAbility.getViewPager()) != null) {
            viewPager.LJJIJLIJ(this.f9967m);
        }
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0tBZ] */
    public UniCleanModeComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(294));
        this.f9967m = new InterfaceC1660210tCC() { // from class: X.0tBZ
            @Override // X.InterfaceC1660210tCC
            public final String getListenerId() {
                return "UniCleanModeComponent#imfViewPagerChangeListener";
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i == 1) {
                    this.a.LJJZ("slide");
                }
            }
        };
    }

    @Subscribe(sticky = true)
    public final void onFeedFragmentLifeCycleEvent(C1679660thZ event) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(event, "event");
        IBaseListFragmentPanel iBaseListFragmentPanel = event.LIZJ;
        String eventType = null;
        if (iBaseListFragmentPanel != null) {
            fragment = iBaseListFragmentPanel.getFragment();
        } else {
            fragment = null;
        }
        if (Intrinsics.areEqual(fragment, getFragment())) {
            IBaseListFragmentPanel iBaseListFragmentPanel2 = event.LIZJ;
            if (iBaseListFragmentPanel2 != null) {
                eventType = iBaseListFragmentPanel2.getEventType();
            }
            if (Intrinsics.areEqual(eventType, getEventType()) && event.LIZ == 1) {
                LJJZ("resume");
            }
        }
    }

    public final void LJJZ(String str) {
        boolean zIsPinchingOrStableView;
        if (Intrinsics.areEqual(str, "zoom_in")) {
            zIsPinchingOrStableView = false;
        } else {
            zIsPinchingOrStableView = FeedPinchService.INSTANCE.getPinchService().isPinchingOrStableView(LJJLIIJ(), getEventType());
        }
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        boolean zIsCleanModeOn = ((ICleanModeService) value).isCleanModeOn(getFragment(), getEventType());
        if (!zIsPinchingOrStableView && zIsCleanModeOn) {
            ALog.i("UniCleanModeComponent", "exitCleanMode called");
            String str2 = UniCleanModeHelper.LIZIZ;
            UniCleanModeHelper.LIZ(LJJLIIJ(), getEventType(), str, getCurrentAweme());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void Hq(IFeedViewHolder feedViewHolder, int i) {
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        LJJZ("slide");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        FlippableViewPager viewPager;
        EventBusWrapper.register(this);
        this.k = FeedPinchService.INSTANCE.getPinchViewModel(LJJLIIJ(), getEventType());
        VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJIIIZ(new InterfaceC2287261EXx() { // from class: X.0tBY
                @Override // X.InterfaceC2287261EXx
                public final /* synthetic */ void RR() {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final /* synthetic */ void onPageSelected(int i) {
                }

                @Override // X.InterfaceC2287261EXx
                public final void onCurrentPageDataChanged() {
                    this.a.LJJZ("slide");
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    AwemeRawAd awemeRawAdLIZIZ;
                    Aweme currentAweme = this.a.getCurrentAweme();
                    if (currentAweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme)) != null && awemeRawAdLIZIZ.getAdSourceType() == 1) {
                        return;
                    }
                    Aweme currentAweme2 = this.a.getCurrentAweme();
                    if (currentAweme2 != null && currentAweme2.getAwemeType() == 135) {
                        return;
                    }
                    Aweme currentAweme3 = this.a.getCurrentAweme();
                    if ((currentAweme3 != null && currentAweme3.isLive()) || i != 1) {
                        return;
                    }
                    this.a.LJJZ("slide");
                }
            });
        }
        IPinchViewModel iPinchViewModel = this.k;
        if (iPinchViewModel != null) {
            iPinchViewModel.V30(getFragment(), new AObjectS170S0100000_33(this, 199));
        }
        IPinchViewModel iPinchViewModel2 = this.k;
        if (iPinchViewModel2 != null) {
            iPinchViewModel2.TI0(getFragment(), new AObjectS170S0100000_33(this, CameraPositionSearchWaitTime.DEFAULT));
        }
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        c565630M0g.getClass();
        C565630M0g.LIZ(fragmentActivityLJJLIIJ).rl1(AnonymousClass0857.LIZ(LJJLIIJ(), getFragment()), new AObserverS263S0100000_33(this, 112));
        C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
        if (iMFViewPagerAbility != null && (viewPager = iMFViewPagerAbility.getViewPager()) != null) {
            viewPager.LIZJ(this.f9967m);
        }
    }
}
