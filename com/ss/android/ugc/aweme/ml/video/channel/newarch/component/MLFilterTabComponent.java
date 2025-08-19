package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C08OB;
import X.C0M82;
import X.C0ME3;
import X.C1268960j19;
import X.C1B63;
import X.C1B64;
import X.C1B65;
import X.C1B8J;
import X.C1BN0;
import X.C2203131B4i;
import X.C2203401B5j;
import X.InterfaceC1234520i7b;
import X.InterfaceC2187461AcX;
import X.InterfaceC2202461B1t;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MLFilterTabComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.filter.MLFilterTabManager;
import com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class MLFilterTabComponent extends C1B8J {
    public DoubleBallSwipeRefreshLayout b;
    public AppBarLayout c;
    public RecyclerView d;
    public boolean e = true;
    public final C1B64 f = new InterfaceC1234520i7b() { // from class: X.1B64
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (!Intrinsics.areEqual(tabId, "homepage_home") && !Intrinsics.areEqual(MLFilterTabManager.LIZIZ, "all")) {
                this.a.LJJIIJZLJL("all");
            }
        }
    };
    public final C1B65 g = new InterfaceC1234520i7b() { // from class: X.1B65
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (!Intrinsics.areEqual(tabId, "homepage_mediumvideo") && !Intrinsics.areEqual(MLFilterTabManager.LIZIZ, "all")) {
                this.a.LJJIIJZLJL("all");
            }
        }
    };

    @Override // X.C1B8J
    public final void onDestroy() {
        ((HashMap) MLFilterTabManager.LIZJ.getValue()).clear();
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.zM0(this.g, "homepage_home");
        }
        C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility2 != null) {
            mPFTabChangeAbility2.zM0(this.f, "root");
        }
    }

    @Override // X.C1B8J
    public final void LJJIIJ(boolean z) {
        if (z && this.e) {
            C2203401B5j.LJIILJJIL();
        }
    }

    public final void LJJIIJZLJL(String filterId) {
        RecyclerView.Adapter adapter;
        String str = MLFilterTabManager.LIZIZ;
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        MLFilterTabManager.LIZIZ = filterId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        IMLVideoChannelService.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("sub_tab_name", C1268960j19.LIZ().LJIIIZ());
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("vertical_filter_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobVerticalFilterClick", "()V", ProfileManager.VERSION);
        LJIILIIL().M70(new C2203131B4i(str, filterId), IDispatcher.EventType.NONE);
        RecyclerView recyclerView = this.d;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.1B66] */
    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        AppBarLayout appBarLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.czu);
        this.b = doubleBallSwipeRefreshLayout;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.h = true;
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.io8);
        Intrinsics.checkNotNull(recyclerView);
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams != null) {
            AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
            layoutParams2.setScrollFlags(21);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams2);
            this.d = recyclerView;
            AppBarLayout appBarLayout2 = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a0y);
            this.c = appBarLayout2;
            if (appBarLayout2 != null) {
                appBarLayout2.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.1B67
                    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                    public final void onOffsetChanged(AppBarLayout appBarLayout3, int i) {
                        float totalScrollRange = (-i) / appBarLayout3.getTotalScrollRange();
                        boolean z = true;
                        if (totalScrollRange == 0.0f) {
                            MLFilterTabComponent mLFilterTabComponent = this.a;
                            if (!mLFilterTabComponent.e) {
                                mLFilterTabComponent.e = true;
                                C2203401B5j.LJIILJJIL();
                            }
                        } else if (totalScrollRange == 1.0f) {
                            MLFilterTabComponent mLFilterTabComponent2 = this.a;
                            if (mLFilterTabComponent2.e) {
                                mLFilterTabComponent2.e = false;
                            }
                        }
                        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.a.b;
                        if (doubleBallSwipeRefreshLayout2 != null) {
                            if (i < 0) {
                                z = false;
                            }
                            doubleBallSwipeRefreshLayout2.g = z;
                        }
                    }
                });
            }
            final RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cyz);
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.b;
            if (doubleBallSwipeRefreshLayout2 != null) {
                doubleBallSwipeRefreshLayout2.setOnChildScrollUpCallback(new InterfaceC2187461AcX() { // from class: X.1B68
                    @Override // X.InterfaceC2187461AcX
                    public final boolean LIZ(View view2) {
                        return recyclerView2.canScrollVertically(-1);
                    }
                });
            }
            RecyclerView recyclerView3 = this.d;
            Intrinsics.checkNotNull(recyclerView3);
            C08OB c08ob = new C08OB((List) MLFilterTabManager.LIZ.getValue(), new ALambdaS930S0100000_46(this, 630));
            C0ME3 c0me3LJIILIIL = LJIILIIL();
            c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C2203131B4i.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS518S0200000_46(c08ob, this, 138));
            recyclerView3.setAdapter(c08ob);
            recyclerView3.setLayoutManager(new LinearLayoutManager(recyclerView3.getContext(), 0, false));
            LJIILIIL().y31().LJIIIZ(new ALambdaS518S0200000_46(recyclerView3, this, 139));
            C2FeedState c2FeedStateLJIIIIZZ = null;
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV(this.g, "homepage_home");
            }
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.yV(this.f, "root");
            }
            C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
            if (c1b63 != 0) {
                c1b63.LIZLLL(new InterfaceC2202461B1t() { // from class: X.1B66
                    @Override // X.InterfaceC2202461B1t
                    public final void LIZ(C2FeedState pre, C2FeedState c2FeedState) {
                        Intrinsics.checkNotNullParameter(pre, "pre");
                        Intrinsics.checkNotNullParameter(c2FeedState, "new");
                        if (c2FeedState != C2FeedState.EMPTY && c2FeedState != C2FeedState.ERROR) {
                            AppBarLayout appBarLayout3 = this.LIZ.c;
                            if (appBarLayout3 != null) {
                                appBarLayout3.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        AppBarLayout appBarLayout4 = this.LIZ.c;
                        if (appBarLayout4 == null) {
                            return;
                        }
                        appBarLayout4.setVisibility(8);
                    }
                });
            }
            C0ME3 c0me3LJIILIIL2 = LJIILIIL();
            c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C0M82.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 631));
            C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
            if (c1b632 != null) {
                c2FeedStateLJIIIIZZ = c1b632.LJIIIIZZ();
            }
            if (c2FeedStateLJIIIIZZ == C2FeedState.ERROR && (appBarLayout = this.c) != null) {
                appBarLayout.setVisibility(8);
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
    }
}
