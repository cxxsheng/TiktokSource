package com.ss.android.ugc.aweme.ml.video.channel.component.refresh;

import X.C1701930uHU;
import X.C1B32;
import X.C1B3V;
import X.C1B5A;
import X.C1B5B;
import X.C1B5E;
import X.C1B6Z;
import X.C1B7M;
import X.C20222813xn;
import X.C374230Ef4;
import X.C618680O8h;
import X.InterfaceC202449143g;
import X.InterfaceC2203521B5v;
import X.InterfaceC2287851Ea4;
import X.InterfaceC618670O8g;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.component.refresh.RefreshComponent;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLScrollPreloadAllCardVideoExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public final class RefreshComponent extends C1B6Z {
    public InterfaceC202449143g b;
    public boolean c;
    public final C1B5A d;

    public final void LJJ() {
        C618680O8h c618680O8h;
        SmartRefreshLayout smartRefreshLayout;
        C2Feed c2FeedLIZLLL = LIZLLL();
        InterfaceC2287851Ea4 refreshFooter = null;
        if (c2FeedLIZLLL != null && (smartRefreshLayout = c2FeedLIZLLL.f) != null) {
            refreshFooter = smartRefreshLayout.getRefreshFooter();
        }
        if ((refreshFooter instanceof C618680O8h) && (c618680O8h = (C618680O8h) refreshFooter) != null) {
            c618680O8h.LJIIZILJ(this.d);
        }
    }

    @Override // X.C1B6Z
    public final void onDestroy() {
        C618680O8h c618680O8h;
        SmartRefreshLayout smartRefreshLayout;
        C2Feed c2FeedLIZLLL = LIZLLL();
        InterfaceC2287851Ea4 refreshFooter = null;
        if (c2FeedLIZLLL != null && (smartRefreshLayout = c2FeedLIZLLL.f) != null) {
            refreshFooter = smartRefreshLayout.getRefreshFooter();
        }
        if ((refreshFooter instanceof C618680O8h) && (c618680O8h = (C618680O8h) refreshFooter) != null) {
            c618680O8h.LJIJI(this.d);
        }
    }

    @Override // X.C1B6Z
    public final void onResume() {
        if (!((C1701930uHU) C1B5B.LIZ(LJIIIIZZ())).LIZ) {
            EventBusWrapper.post(new C20222813xn());
        }
    }

    @Override // X.C1B6Z
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.b = interfaceC202449143g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1B5A] */
    public RefreshComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new InterfaceC618670O8g() { // from class: X.1B5A
            @Override // X.InterfaceC618670O8g
            public final void LIZ(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
                C2Feed c2FeedLIZLLL;
                RecyclerView recyclerView;
                Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                Intrinsics.checkNotNullParameter(oldState, "oldState");
                Intrinsics.checkNotNullParameter(newState, "newState");
                if (oldState == RefreshState.LoadFinish && newState == RefreshState.None) {
                    RefreshComponent refreshComponent = this.LIZ;
                    if (refreshComponent.c && (c2FeedLIZLLL = refreshComponent.LIZLLL()) != null && (recyclerView = c2FeedLIZLLL.getRecyclerView()) != null) {
                        recyclerView.scrollToPosition(0);
                    }
                }
                if (newState == RefreshState.None) {
                    this.LIZ.c = false;
                }
            }
        };
    }

    @Override // X.C1B6Z
    public final boolean nf(boolean z) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        C1B5B.LIZIZ(LJIIIIZZ(), new ALambdaS518S0200000_46(this, booleanRef, 134));
        return booleanRef.element;
    }

    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        SmartRefreshLayout smartRefreshLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        C2Feed c2FeedLIZLLL = LIZLLL();
        if (c2FeedLIZLLL != null && (smartRefreshLayout = c2FeedLIZLLL.f) != null) {
            smartRefreshLayout.setEnableRefresh(false);
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73);
        if (doubleBallSwipeRefreshLayout != null) {
            MLVideoChannelType mLVideoChannelTypeBl1 = LJIIIIZZ().bl1();
            MLVideoChannelType mLVideoChannelType = MLVideoChannelType.PAD_HISTORY_SECOND_PAGE;
            if (mLVideoChannelTypeBl1 == mLVideoChannelType) {
                doubleBallSwipeRefreshLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06011f));
            }
            if (LJIIIIZZ().bl1() != MLVideoChannelType.PAD_LONG_VIDEO_FEED_DRAWER_PAGE && LJIIIIZZ().bl1() != mLVideoChannelType) {
                doubleBallSwipeRefreshLayout.setOnSwipeChangeListener(this.b);
                doubleBallSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.1B58
                    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                    public final void onRefresh() {
                        C2Feed c2FeedLIZLLL2;
                        C2203401B5j.LJIIL(4, "slide", null, this.a.LJIIIIZZ().cl1());
                        if (MLScrollPreloadAllCardVideoExperiments.LIZ() && (c2FeedLIZLLL2 = this.a.LIZLLL()) != null) {
                            c2FeedLIZLLL2.LIZLLL();
                        }
                        C789390Ur8.LIZJ.LIZIZ = 1;
                        this.a.LJIIIIZZ().el1(PullType.REFRESH, "slide", false, false);
                    }
                });
            } else {
                ViewExtensionsKt.setEnable(doubleBallSwipeRefreshLayout, false);
            }
            C374230Ef4.LIZ(LJIIIIZZ(), LJI(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.ml.video.channel.component.refresh.RefreshComponent$initRefreshView$1$2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C1701930uHU) obj).LIZ);
                }
            }, new RefreshComponent$initRefreshView$1$3(this, doubleBallSwipeRefreshLayout, null));
        }
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B3V.class), AFLambdaS405S0000000_46.get$arr$(218));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B32.class), new ALambdaS930S0100000_46(this, 607));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B5E.class), new ALambdaS930S0100000_46(this, 608));
        LJJ();
    }
}
