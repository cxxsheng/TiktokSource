package com.ss.android.ugc.aweme.ml.video.channel.component.refresh;

import X.C1701930uHU;
import X.C1B32;
import X.C1B3M;
import X.C1B3V;
import X.C1B56;
import X.C1B59;
import X.C1B5B;
import X.C1B5E;
import X.C1B6Z;
import X.C1B7M;
import X.C20222813xn;
import X.C374230Ef4;
import X.C618660O8f;
import X.C618680O8h;
import X.InterfaceC2203521B5v;
import X.InterfaceC2287851Ea4;
import X.InterfaceC618670O8g;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.component.refresh.EnhanceRefreshComponent;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLScrollPreloadAllCardVideoExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public final class EnhanceRefreshComponent extends C1B6Z {
    public C1B56 b;
    public final C1B59 c;

    public final void LJJ() {
        C618680O8h c618680O8h;
        SmartRefreshLayout smartRefreshLayout;
        C2Feed c2FeedLIZLLL = LIZLLL();
        InterfaceC2287851Ea4 refreshFooter = null;
        if (c2FeedLIZLLL != null && (smartRefreshLayout = c2FeedLIZLLL.f) != null) {
            refreshFooter = smartRefreshLayout.getRefreshFooter();
        }
        if ((refreshFooter instanceof C618680O8h) && (c618680O8h = (C618680O8h) refreshFooter) != null) {
            c618680O8h.LJIIZILJ(this.c);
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
            c618680O8h.LJIJI(this.c);
        }
    }

    @Override // X.C1B6Z
    public final void onResume() {
        if (!((C1701930uHU) C1B5B.LIZ(LJIIIIZZ())).LIZ) {
            EventBusWrapper.post(new C20222813xn());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1B59] */
    public EnhanceRefreshComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new InterfaceC618670O8g() { // from class: X.1B59
            @Override // X.InterfaceC618670O8g
            public final void LIZ(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
                RecyclerView recyclerView;
                RecyclerView.LayoutManager layoutManager;
                RecyclerView recyclerView2;
                SmartRefreshLayout smartRefreshLayout;
                Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                Intrinsics.checkNotNullParameter(oldState, "oldState");
                Intrinsics.checkNotNullParameter(newState, "newState");
                if ((oldState == RefreshState.LoadFinish || oldState == RefreshState.RefreshFinish) && newState == RefreshState.None) {
                    C2VariableStore.INSTANCE.getClass();
                    if (C2VariableStore.LJIIIZ("homepage_mediumvideo").LIZ) {
                        C2Feed c2FeedLIZLLL = this.LIZ.LIZLLL();
                        if (c2FeedLIZLLL != null && (smartRefreshLayout = c2FeedLIZLLL.f) != null) {
                            smartRefreshLayout.LJIIJJI(0.0f, 0, 300, false);
                        }
                        C2Feed c2FeedLIZLLL2 = this.LIZ.LIZLLL();
                        if (c2FeedLIZLLL2 != null && (recyclerView2 = c2FeedLIZLLL2.getRecyclerView()) != null) {
                            recyclerView2.stopScroll();
                        }
                        C2Feed c2FeedLIZLLL3 = this.LIZ.LIZLLL();
                        if (c2FeedLIZLLL3 != null && (recyclerView = c2FeedLIZLLL3.getRecyclerView()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                            layoutManager.scrollToPosition(0);
                        }
                    }
                }
                if (newState == RefreshState.None) {
                    C2VariableStore.INSTANCE.getClass();
                    C2VariableStore.LJIJI("homepage_mediumvideo", false);
                }
            }
        };
    }

    @Override // X.C1B6Z
    public final boolean nf(boolean z) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        C1B5B.LIZIZ(LJIIIIZZ(), new ALambdaS518S0200000_46(this, booleanRef, 133));
        return booleanRef.element;
    }

    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        C2FeedConfig c2FeedConfig;
        C2Feed c2FeedLIZLLL;
        Intrinsics.checkNotNullParameter(view, "view");
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73);
        if (doubleBallSwipeRefreshLayout != null) {
            MLVideoChannelType mLVideoChannelTypeBl1 = LJIIIIZZ().bl1();
            MLVideoChannelType mLVideoChannelType = MLVideoChannelType.PAD_HISTORY_SECOND_PAGE;
            if (mLVideoChannelTypeBl1 == mLVideoChannelType) {
                doubleBallSwipeRefreshLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06011f));
            }
            if (LJIIIIZZ().bl1() != MLVideoChannelType.PAD_LONG_VIDEO_FEED_DRAWER_PAGE && LJIIIIZZ().bl1() != mLVideoChannelType) {
                doubleBallSwipeRefreshLayout.setEnabled(false);
                C2Feed c2FeedLIZLLL2 = LIZLLL();
                if (c2FeedLIZLLL2 != null) {
                    c2FeedLIZLLL2.LJJI(new ILoadListener() { // from class: X.1B57
                        @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
                        public final void onLoadMoreFooterShow() {
                            C789390Ur8.LIZJ.LIZIZ();
                            this.LIZ.LJIIIIZZ().dl1(false);
                        }

                        @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
                        public final void onLoadMore() {
                            C2Feed c2FeedLIZLLL3;
                            if (MLScrollPreloadAllCardVideoExperiments.LIZ() && (c2FeedLIZLLL3 = this.LIZ.LIZLLL()) != null) {
                                c2FeedLIZLLL3.LIZLLL();
                            }
                            this.LIZ.LJIIIIZZ().dl1(true);
                        }

                        @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
                        public final void onRefresh() {
                            PullType pullType;
                            boolean z;
                            C2Feed c2FeedLIZLLL3;
                            String str = "slide";
                            C2203401B5j.LJIIL(4, "slide", null, this.LIZ.LJIIIIZZ().cl1());
                            if (MLScrollPreloadAllCardVideoExperiments.LIZ() && (c2FeedLIZLLL3 = this.LIZ.LIZLLL()) != null) {
                                c2FeedLIZLLL3.LIZLLL();
                            }
                            C789390Ur8.LIZJ.LIZIZ = 1;
                            EnhanceRefreshComponent enhanceRefreshComponent = this.LIZ;
                            C1B56 c1b56 = enhanceRefreshComponent.b;
                            if (c1b56 == null || (pullType = c1b56.LIZJ) == null) {
                                pullType = PullType.REFRESH;
                            }
                            C1B52 c1b52LJIIIIZZ = enhanceRefreshComponent.LJIIIIZZ();
                            C1B56 c1b562 = this.LIZ.b;
                            if (c1b562 != null) {
                                z = c1b562.LIZ;
                                String str2 = c1b562.LIZIZ;
                                if (str2 != null) {
                                    str = str2;
                                }
                            } else {
                                z = false;
                            }
                            c1b52LJIIIIZZ.el1(pullType, str, z, true);
                            if (pullType == PullType.REFRESH) {
                                C803602yF.LIZ();
                            }
                            this.LIZ.b = null;
                        }
                    }, C2Feed.LoadMoreOrRefresh.Refresh, false, true);
                }
                C2Feed c2FeedLIZLLL3 = LIZLLL();
                if (c2FeedLIZLLL3 != null && (c2FeedConfig = c2FeedLIZLLL3.b) != null && (c2FeedLIZLLL = LIZLLL()) != null) {
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C618660O8f c618660O8f = new C618660O8f(context, c2FeedConfig);
                    SmartRefreshLayout smartRefreshLayout = c2FeedLIZLLL.f;
                    if (smartRefreshLayout != null) {
                        smartRefreshLayout.LIZ(c618660O8f);
                    }
                }
            } else {
                ViewExtensionsKt.setEnable(doubleBallSwipeRefreshLayout, false);
            }
            C374230Ef4.LIZ(LJIIIIZZ(), LJI(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.ml.video.channel.component.refresh.EnhanceRefreshComponent$initRefreshView$1$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C1701930uHU) obj).LIZ);
                }
            }, new EnhanceRefreshComponent$initRefreshView$1$4(this, doubleBallSwipeRefreshLayout, null));
        }
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B3M.class), new ALambdaS930S0100000_46(this, 602));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B3V.class), new ALambdaS930S0100000_46(this, 603));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B56.class), new ALambdaS930S0100000_46(this, 604));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B32.class), new ALambdaS930S0100000_46(this, 605));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B5E.class), new ALambdaS930S0100000_46(this, 606));
        LJJ();
    }
}
