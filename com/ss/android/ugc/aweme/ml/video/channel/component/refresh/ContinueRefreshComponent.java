package com.ss.android.ugc.aweme.ml.video.channel.component.refresh;

import X.C1B3K;
import X.C1B5B;
import X.C1B5C;
import X.C1B5D;
import X.C1B5E;
import X.C1B5M;
import X.C1B6Z;
import X.C1B7M;
import X.C618680O8h;
import X.InterfaceC2203521B5v;
import X.InterfaceC2287851Ea4;
import X.InterfaceC618670O8g;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.ml.video.channel.component.refresh.ContinueRefreshComponent;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class ContinueRefreshComponent extends C1B6Z {
    public boolean b;
    public boolean c;
    public final Lazy d;
    public final C1B5D e;

    @Override // X.C1B6Z
    public final void onDestroy() {
        C618680O8h c618680O8h;
        SmartRefreshLayout smartRefreshLayout;
        EventBusWrapper.unregister(this);
        C2Feed c2FeedLIZLLL = LIZLLL();
        InterfaceC2287851Ea4 refreshFooter = null;
        if (c2FeedLIZLLL != null && (smartRefreshLayout = c2FeedLIZLLL.f) != null) {
            refreshFooter = smartRefreshLayout.getRefreshFooter();
        }
        if ((refreshFooter instanceof C618680O8h) && (c618680O8h = (C618680O8h) refreshFooter) != null) {
            c618680O8h.LJIJI(this.e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1B5D] */
    public ContinueRefreshComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 893));
        this.e = new InterfaceC618670O8g() { // from class: X.1B5D
            @Override // X.InterfaceC618670O8g
            public final void LIZ(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
                RefreshState refreshState;
                C2Feed c2FeedLIZLLL;
                SmartRefreshLayout smartRefreshLayout;
                SmartRefreshLayout smartRefreshLayout2;
                Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                Intrinsics.checkNotNullParameter(oldState, "oldState");
                Intrinsics.checkNotNullParameter(newState, "newState");
                if (oldState == RefreshState.RefreshFinish && newState == (refreshState = RefreshState.None)) {
                    ContinueRefreshComponent continueRefreshComponent = this.LIZ;
                    if (continueRefreshComponent.b) {
                        C2Feed c2FeedLIZLLL2 = continueRefreshComponent.LIZLLL();
                        if (c2FeedLIZLLL2 != null && (smartRefreshLayout2 = c2FeedLIZLLL2.f) != null && smartRefreshLayout2.C2 == refreshState && smartRefreshLayout2.LJIIZILJ(smartRefreshLayout2.B) && !smartRefreshLayout2.S) {
                            RunnableC2287711EZq runnableC2287711EZq = new RunnableC2287711EZq(smartRefreshLayout2);
                            smartRefreshLayout2.setViceState(RefreshState.Loading);
                            runnableC2287711EZq.run();
                        }
                    } else if (continueRefreshComponent.c && (c2FeedLIZLLL = continueRefreshComponent.LIZLLL()) != null && (smartRefreshLayout = c2FeedLIZLLL.f) != null) {
                        smartRefreshLayout.LJIIJJI(0.0f, 0, 300, true);
                    }
                }
                if (newState == RefreshState.None) {
                    ContinueRefreshComponent continueRefreshComponent2 = this.LIZ;
                    continueRefreshComponent2.b = false;
                    continueRefreshComponent2.c = false;
                }
            }
        };
    }

    @Subscribe
    public final void onRefreshByTopNav(C1B5M event) {
        Intrinsics.checkNotNullParameter(event, "event");
        View view = LJ().getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.ss.android.ugc.aweme.ml.video.channel.component.refresh.ContinueRefreshComponent.onRefreshByTopNav.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1B5B.LIZIZ(ContinueRefreshComponent.this.LJIIIIZZ(), new ALambdaS930S0100000_46(ContinueRefreshComponent.this, 601));
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0O8i, X.1Ea4] */
    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        C618680O8h c618680O8h;
        SmartRefreshLayout smartRefreshLayout;
        final C2FeedConfig c2FeedConfig;
        C2Feed c2FeedLIZLLL;
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B3K.class), new ALambdaS930S0100000_46(this, 600));
        C2Feed c2FeedLIZLLL2 = LIZLLL();
        if (c2FeedLIZLLL2 != null && (c2FeedConfig = c2FeedLIZLLL2.b) != null && (c2FeedLIZLLL = LIZLLL()) != 0) {
            final Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ?? r2 = new C618680O8h(context, c2FeedConfig) { // from class: X.0O8i
                public RefreshState h;
                public boolean i;
                public InterfaceC618700O8j j;

                public final void setFooterDragListener(InterfaceC618700O8j listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    this.j = listener;
                }

                @Override // X.C618680O8h, X.AbstractC2287641EZj, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ui.LoadMoreFooter", "com_ss_android_ugc_aweme_ml_video_channel_ui_LoadMoreFooter_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, c2FeedConfig);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(c2FeedConfig, "config");
                }

                @Override // X.C618680O8h, X.AbstractC2287641EZj, X.InterfaceC2287841Ea3
                public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
                    Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                    Intrinsics.checkNotNullParameter(oldState, "oldState");
                    Intrinsics.checkNotNullParameter(newState, "newState");
                    super.LJIILLIIL(refreshLayout, oldState, newState);
                    this.h = newState;
                    if (newState == RefreshState.Refreshing || newState == RefreshState.RefreshReleased) {
                        this.i = false;
                    }
                }

                @Override // X.C618680O8h, X.AbstractC2287641EZj, X.InterfaceC2287771EZw
                public final void LIZ(float f, int i, int i2, boolean z, int i3) {
                    if (i > 0 && !this.i) {
                        RefreshState refreshState = this.h;
                        if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.RefreshReleased) {
                            this.i = true;
                            InterfaceC618700O8j interfaceC618700O8j = this.j;
                            if (interfaceC618700O8j != null) {
                                interfaceC618700O8j.LIZ();
                            }
                        }
                    }
                }
            };
            r2.setFooterDragListener((C1B5C) this.d.getValue());
            c2FeedLIZLLL.LJJII(r2);
        }
        LJIIIIZZ().Ej0(C1B5E.LIZ, true);
        C2Feed c2FeedLIZLLL3 = LIZLLL();
        InterfaceC2287851Ea4 refreshFooter = null;
        if (c2FeedLIZLLL3 != null && (smartRefreshLayout = c2FeedLIZLLL3.f) != null) {
            refreshFooter = smartRefreshLayout.getRefreshFooter();
        }
        if ((refreshFooter instanceof C618680O8h) && (c618680O8h = (C618680O8h) refreshFooter) != null) {
            c618680O8h.LJIIZILJ(this.e);
        }
    }
}
