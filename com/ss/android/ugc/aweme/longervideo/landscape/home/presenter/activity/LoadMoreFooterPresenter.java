package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C097Y;
import X.C09A0;
import X.C09CO;
import X.C2386209Gn;
import X.C616740O0v;
import X.C617970O5o;
import Y.AObjectS144S0100000_4;
import Y.AObjectS66S0200000_4;
import android.view.View;
import android.widget.Toast;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewpager.QViewPager2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;

/* loaded from: classes45.dex */
public final class LoadMoreFooterPresenter extends LandscapeActivityBasePresenter {
    public C616740O0v g;
    public final C09CO h = new C2386209Gn() { // from class: X.09CO
        @Override // X.C2386209Gn, X.InterfaceC2287841Ea3
        public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
            String aid;
            Long lValueOf;
            MixStatisStruct mixStatisStruct;
            Aweme aweme;
            String authorUid;
            String aid2;
            Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
            Intrinsics.checkNotNullParameter(oldState, "oldState");
            Intrinsics.checkNotNullParameter(newState, "newState");
            int i = C09CP.LIZ[oldState.ordinal()];
            String aid3 = null;
            if (i != 1) {
                if (i == 2) {
                    Aweme currentAweme = this.a.V().getCurrentAweme();
                    if (this.a.V().xl1()) {
                        LandscapeActivityVM landscapeActivityVMV = this.a.V();
                        if (currentAweme != null) {
                            aid2 = currentAweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (landscapeActivityVMV.ul1(aid2)) {
                            C2373009Bl c2373009Bl = this.a.V().n;
                            c2373009Bl.getClass();
                            if (currentAweme != null) {
                                if (c2373009Bl.LIZIZ(C23691099y.LIZ(currentAweme), 0L, currentAweme.getMixId())) {
                                    Toast toast = DuxToast.lastShownToast.get();
                                    if (toast != null) {
                                        toast.cancel();
                                    }
                                    DuxToast.showText(this.a.getQContext().context(), "横屏暂不支持图文作品浏览");
                                }
                            }
                        }
                    }
                }
            } else {
                Aweme currentAweme2 = this.a.V().getCurrentAweme();
                if (this.a.V().xl1()) {
                    LandscapeActivityVM landscapeActivityVMV2 = this.a.V();
                    if (currentAweme2 != null) {
                        aid = currentAweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (landscapeActivityVMV2.wl1(aid)) {
                        C2373009Bl c2373009Bl2 = this.a.V().n;
                        c2373009Bl2.getClass();
                        if (currentAweme2 != null) {
                            String mixId = currentAweme2.getMixId();
                            Long lLIZ = C23691099y.LIZ(currentAweme2);
                            MixStruct mixInfo = currentAweme2.getMixInfo();
                            if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
                                lValueOf = Long.valueOf(mixStatisStruct.updatedToEpisode);
                            } else {
                                lValueOf = null;
                            }
                            if (c2373009Bl2.LIZIZ(lLIZ, lValueOf, mixId)) {
                                Toast toast2 = DuxToast.lastShownToast.get();
                                if (toast2 != null) {
                                    toast2.cancel();
                                }
                                DuxToast.showText(this.a.getQContext().context(), "横屏暂不支持图文作品浏览");
                            }
                        }
                    }
                }
            }
            if (newState == RefreshState.PullUpToLoad) {
                LandscapeFeedItem landscapeFeedItem = this.a.V().A;
                if (landscapeFeedItem != null) {
                    aweme = landscapeFeedItem.getAweme();
                } else {
                    aweme = null;
                }
                String str = this.a.V().g1;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                if (aweme != null) {
                    aid3 = aweme.getAid();
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid3);
                eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_loading_view_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logLoadingViewShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        View view;
        super.onUnBind();
        C616740O0v c616740O0v = this.g;
        if (c616740O0v != null && (view = c616740O0v.d) != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        ViewPager2 viewPager2;
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.scwang.smartrefresh.layout.SmartRefreshLayout");
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view;
        QViewPager2 qViewPager2 = (QViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(smartRefreshLayout, R.id.p7_);
        if (qViewPager2 != null) {
            viewPager2 = qViewPager2.getViewPager2();
        } else {
            viewPager2 = null;
        }
        if (!V().C3) {
            smartRefreshLayout.f8325J = false;
            smartRefreshLayout.LIZIZ(false);
            smartRefreshLayout.setEnableRefresh(false);
            V().r.observe(getQContext().lifecycleOwner(), new C09A0(new ALambdaS888S0100000_4(viewPager2, 476)));
            return;
        }
        C097Y.LIZ(QPresenterKt.LIZ(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), CoroutineStart.DEFAULT, new LoadMoreFooterPresenter$onBind$2(this, smartRefreshLayout, null));
        smartRefreshLayout.LIZ(new C617970O5o(getQContext().context()));
        smartRefreshLayout.P0 = this.h;
        smartRefreshLayout.G = true;
        smartRefreshLayout.LJJIFFI(new OnLoadMoreListener() { // from class: X.09CQ
            @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshlayout) {
                Intrinsics.checkNotNullParameter(refreshlayout, "refreshlayout");
                this.a.V().q.observe(this.a.getQContext().lifecycleOwner(), new AObjectS144S0100000_4(refreshlayout, 135));
                this.a.V().loadMore();
            }
        });
        V().T.observe(getQContext().lifecycleOwner(), new C09A0(new ALambdaS477S0200000_4(smartRefreshLayout, this, 72)));
        V().V0.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 136), true);
        U().s.observe(getQContext().lifecycleOwner(), new AObjectS66S0200000_4(viewPager2, smartRefreshLayout, 14));
    }
}
