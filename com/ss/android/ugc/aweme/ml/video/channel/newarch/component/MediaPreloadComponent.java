package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C0ME3;
import X.C13S7;
import X.C13U1;
import X.C1686100trx;
import X.C1686110try;
import X.C1687660tuT;
import X.C1B4Y;
import X.C1B63;
import X.C1B6K;
import X.C1B8J;
import X.C1B9D;
import X.C2203901B7h;
import X.C547260LRp;
import X.InterfaceC1231840i3H;
import Y.ASListenerS32S0100000_46;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.PreloadAction;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedPerfOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLScrollPreloadAllCardVideoConfigExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLScrollPreloadAllCardVideoExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.ItemImgDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.PreloadTriggerType;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MediaPreloadComponent;
import com.ss.android.ugc.aweme.ml.video.channel.utils.ScrollStateTracker;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter;
import com.ss.android.ugc.aweme.o.oplayer.experiment.MLChannelVideoPreloadParallelNumExp;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.video.opt.VideoPlayOptKt;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MediaPreloadComponent extends C1B8J implements InterfaceC1231840i3H {
    public final ASListenerS32S0100000_46 b = new ASListenerS32S0100000_46(this, 12);
    public RecyclerView.OnFlingListener c;
    public C1B6K d;
    public boolean e;

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    public final void LJJIIZI() {
        RecyclerView recyclerView;
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.1B6Q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (ItemImgDisplayManager.LIZJ(true)) {
                        this.a.LJIILIIL().M70(new PreloadAction(PreloadAction.ActionType.PRELOAD_COVER_AND_VIDEO), IDispatcher.EventType.NONE);
                    }
                }
            }, 50L);
        }
    }

    @Override // X.C1B8J
    public final void onResume() {
        if (MLChannelFeedPerfOpt.LIZ().LJIIJ()) {
            Lazy lazy = ItemImgDisplayManager.LIZ;
            ItemImgDisplayManager.LJII(LJIILIIL().getViewContext().LIZ, new ALambdaS877S0100000_46(this, 914));
        }
        Lazy lazy2 = MLChannelVideoPreloadParallelNumExp.LIZ;
        if (((Number) lazy2.getValue()).intValue() > 1) {
            C13S7.LJIILL(((Number) lazy2.getValue()).intValue());
        }
    }

    @Override // X.C1B8J
    public final void LJJ() {
        IVideoPreloadManager iVideoPreloadManagerLIZ;
        if (MLChannelFeedPerfOpt.LIZ().LJIIJ()) {
            Lazy lazy = ItemImgDisplayManager.LIZ;
            C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
            if (ItemImgDisplayManager.LIZ()) {
                ItemImgDisplayManager.LIZLLL.clear();
                ItemImgDisplayManager.LJ = null;
                ItemImgDisplayManager.LJFF = true;
                ItemImgDisplayManager.LJI = null;
                ItemImgDisplayManager.LJII = null;
                if (c1b63 != null) {
                    c1b63.LIZIZ(ItemImgDisplayManager.LJIILIIL);
                }
            }
        }
        if (((Number) MLChannelVideoPreloadParallelNumExp.LIZ.getValue()).intValue() > 1 && (iVideoPreloadManagerLIZ = C13U1.LIZ()) != null) {
            iVideoPreloadManagerLIZ.LJJJJI();
            Lazy lazy2 = VideoPlayOptKt.LIZ;
        }
    }

    public final void LJJIIJZLJL() {
        RecyclerView recyclerView;
        C2Adapter c2Adapter;
        if (!MLScrollPreloadAllCardVideoConfigExperiments.LIZ().LIZ() || NetworkStateManager.getInstance().LIZJ()) {
            LJIILIIL().M70(new PreloadAction(PreloadAction.ActionType.PRELOAD_COVER_AND_VIDEO), IDispatcher.EventType.NONE);
        }
        C1B4Y c1b4yLJ = IPadUIService.LIZ.getInstance().LJ();
        if (c1b4yLJ.LJIIL() > 0 && !this.e) {
            this.e = true;
            C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if ((adapter instanceof C2Adapter) && (c2Adapter = (C2Adapter) adapter) != null) {
                    C2203901B7h c2203901B7h = c2Adapter.b;
                    C1B9D c1b9d = new C1B9D();
                    c1b9d.b = new Aweme();
                    BuildersKt__Builders_commonKt.launch$default(LJIILIIL().LLJIJIL(), null, null, new MediaPreloadComponent$preloadHolder$1$1(c1b4yLJ, c2Adapter, recyclerView, c2203901B7h.LIZJ(c1b9d), null), 3, null);
                }
            }
        }
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        C1B63 c1b63;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
        if (c1b632 != null) {
            c1b632.LJIIJ(this.b);
        }
        C1B63 c1b633 = LJIILIIL().getViewContext().LIZ;
        if (c1b633 != null && (recyclerView2 = c1b633.getRecyclerView()) != null) {
            ScrollStateTracker scrollStateTracker = ScrollStateTracker.a;
            recyclerView2.removeOnScrollListener(scrollStateTracker);
            if (IPadUIService.LIZ.getInstance().LJI().LIZJ()) {
                MediaPreloadComponent$unregisterScrollListener$1$1 mediaPreloadComponent$unregisterScrollListener$1$1 = new MediaPreloadComponent$unregisterScrollListener$1$1(null);
                scrollStateTracker.getClass();
                ScrollStateTracker.c = mediaPreloadComponent$unregisterScrollListener$1$1;
            }
        }
        if (MLChannelFeedPerfOpt.LIZ().LJII() && (c1b63 = LJIILIIL().getViewContext().LIZ) != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            recyclerView.setOnFlingListener(this.c);
        }
        if (!MLChannelFeedPerfOpt.LIZ().LJIIJ()) {
            Lazy lazy = ItemImgDisplayManager.LIZ;
            C1B63 c1b634 = LJIILIIL().getViewContext().LIZ;
            if (ItemImgDisplayManager.LIZ()) {
                ItemImgDisplayManager.LIZLLL.clear();
                ItemImgDisplayManager.LJ = null;
                ItemImgDisplayManager.LJFF = true;
                ItemImgDisplayManager.LJI = null;
                ItemImgDisplayManager.LJII = null;
                if (c1b634 != null) {
                    c1b634.LIZIZ(ItemImgDisplayManager.LJIILIIL);
                }
            }
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        if (MLScrollPreloadAllCardVideoExperiments.LIZ()) {
            LJIILIIL().M70(new PreloadAction(PreloadAction.ActionType.CANCEL_PRELOAD), IDispatcher.EventType.NONE);
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
        if (MLScrollPreloadAllCardVideoConfigExperiments.LIZ().LIZLLL()) {
            if (ItemImgDisplayManager.LIZ()) {
                ItemImgDisplayManager.LJIIIZ(PreloadTriggerType.Resume);
            } else {
                LJJIIJZLJL();
            }
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
        if (MLScrollPreloadAllCardVideoExperiments.LIZ()) {
            LJIILIIL().M70(new PreloadAction(PreloadAction.ActionType.CANCEL_PRELOAD), IDispatcher.EventType.NONE);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        C1B63 c1b63;
        RecyclerView recyclerView;
        C2Adapter c2Adapter;
        final RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        Intrinsics.checkNotNullParameter(view, "view");
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1686100trx.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 632));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C547260LRp.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), AFLambdaS405S0000000_46.get$arr$(223));
        C0ME3 c0me3LJIILIIL3 = LJIILIIL();
        c0me3LJIILIIL3.WE0(Reflection.getOrCreateKotlinClass(C1687660tuT.class), c0me3LJIILIIL3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 633));
        LJIILIIL().y31().LJIIIZ(new ALambdaS930S0100000_46(this, 634));
        LJIILIIL().y31().LJII(new ALambdaS930S0100000_46(this, 635));
        C0ME3 c0me3LJIILIIL4 = LJIILIIL();
        c0me3LJIILIIL4.WE0(Reflection.getOrCreateKotlinClass(C1686110try.class), c0me3LJIILIIL4.getFragment(), Dispatchers.getMain().getImmediate(), AFLambdaS405S0000000_46.get$arr$(224));
        C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
        if (c1b632 != null) {
            c1b632.addOnScrollListener(this.b);
        }
        C1B63 c1b633 = LJIILIIL().getViewContext().LIZ;
        RecyclerView.OnFlingListener onFlingListener = null;
        if (c1b633 != null && (recyclerView3 = c1b633.getRecyclerView()) != null) {
            ScrollStateTracker scrollStateTracker = ScrollStateTracker.a;
            recyclerView3.addOnScrollListener(scrollStateTracker);
            if (IPadUIService.LIZ.getInstance().LJI().LIZJ()) {
                MediaPreloadComponent$registerScrollListener$1$1 mediaPreloadComponent$registerScrollListener$1$1 = new MediaPreloadComponent$registerScrollListener$1$1(this, null);
                scrollStateTracker.getClass();
                ScrollStateTracker.c = mediaPreloadComponent$registerScrollListener$1$1;
            }
        }
        if (MLChannelFeedPerfOpt.LIZ().LJII()) {
            C1B63 c1b634 = LJIILIIL().getViewContext().LIZ;
            if (c1b634 != null) {
                recyclerView2 = c1b634.getRecyclerView();
                if (recyclerView2 != null) {
                    onFlingListener = recyclerView2.getOnFlingListener();
                }
            } else {
                recyclerView2 = null;
            }
            this.c = onFlingListener;
            if (recyclerView2 != null) {
                recyclerView2.setOnFlingListener(new RecyclerView.OnFlingListener() { // from class: X.1B6N
                    /* JADX WARN: Type inference failed for: r3v2, types: [X.1B6K, java.lang.Runnable] */
                    @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
                    public final boolean onFling(int i, int i2) {
                        RecyclerView recyclerView4;
                        MediaPreloadComponent mediaPreloadComponent = this.LIZ;
                        RecyclerView recyclerView5 = recyclerView2;
                        C1B6K c1b6k = mediaPreloadComponent.d;
                        if (c1b6k != null) {
                            ItemImgDisplayManager.LJ(false);
                            if (recyclerView5 != null) {
                                TimonTransmit.android_view_View_removeCallbacks(recyclerView5, c1b6k);
                            }
                            mediaPreloadComponent.d = null;
                        }
                        if (i2 > 0) {
                            long jLIZ = C19723711zU.LIZ(i2) - MLChannelFeedPerfOpt.LIZ().LJIIIIZZ();
                            if (jLIZ > 0 && (recyclerView4 = recyclerView2) != null) {
                                final MediaPreloadComponent mediaPreloadComponent2 = this.LIZ;
                                ?? r3 = new Runnable() { // from class: X.1B6K
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (ItemImgDisplayManager.LIZ()) {
                                            ItemImgDisplayManager.LJ(true);
                                        } else {
                                            mediaPreloadComponent2.LJIILIIL().M70(new PreloadAction(PreloadAction.ActionType.PRELOAD_COVER), IDispatcher.EventType.NONE);
                                        }
                                    }
                                };
                                mediaPreloadComponent2.d = r3;
                                TimonTransmit.android_view_View_postDelayed(recyclerView4, r3, jLIZ);
                            }
                        }
                        RecyclerView.OnFlingListener onFlingListener2 = this.LIZ.c;
                        if (onFlingListener2 == null) {
                            return false;
                        }
                        return onFlingListener2.onFling(i, i2);
                    }
                });
            }
        }
        if (!MLChannelFeedPerfOpt.LIZ().LJIIJ()) {
            Lazy lazy = ItemImgDisplayManager.LIZ;
            ItemImgDisplayManager.LJII(LJIILIIL().getViewContext().LIZ, new ALambdaS877S0100000_46(this, 915));
        }
        C1B4Y c1b4yLJ = IPadUIService.LIZ.getInstance().LJ();
        if ((c1b4yLJ.LJI() <= 5 && c1b4yLJ.LJIIJ() <= 0 && c1b4yLJ.LJIIL() <= 0) || (c1b63 = LJIILIIL().getViewContext().LIZ) == null || (recyclerView = c1b63.getRecyclerView()) == null) {
            return;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (!(adapter instanceof C2Adapter) || (c2Adapter = (C2Adapter) adapter) == null) {
            return;
        }
        C2203901B7h c2203901B7h = c2Adapter.b;
        C1B9D c1b9d = new C1B9D();
        c1b9d.b = new Aweme();
        int iLIZJ = c2203901B7h.LIZJ(c1b9d);
        if (c1b4yLJ.LJI() > 5) {
            recyclerView.getRecycledViewPool().setMaxRecycledViews(iLIZJ, c1b4yLJ.LJI());
        }
        if (c1b4yLJ.LJIIJ() <= 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LJIILIIL().LLJIJIL(), null, null, new MediaPreloadComponent$preCreateHolder$1$1(c1b4yLJ, c2Adapter, recyclerView, iLIZJ, null), 3, null);
    }
}
