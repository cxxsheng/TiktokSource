package com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache;

import X.C984690bce;
import X.C986330bfI;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedScrollForPrerenderListener;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS115S0201000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyC2FeedScrollForPrerenderListener extends RecyclerView.OnScrollListener {
    public final C984690bce a;
    public final NearbyC2FeedPrerenderManager b;
    public int c = -1;
    public final NearbyC2FeedPreRenderExp.Strategy d;

    public NearbyC2FeedScrollForPrerenderListener(C984690bce c984690bce, NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager) {
        this.a = c984690bce;
        this.b = nearbyC2FeedPrerenderManager;
        Lazy lazy = NearbyC2FeedPreRenderExp.LIZ;
        this.d = (NearbyC2FeedPreRenderExp.Strategy) NearbyC2FeedPreRenderExp.LJIIL.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        final Direction value;
        C986330bfI c986330bfI;
        MutableLiveData<Direction> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.b == null) {
            return;
        }
        C984690bce c984690bce = this.a;
        if (c984690bce == null || (mutableLiveData = c984690bce.d) == null || (value = mutableLiveData.getValue()) == null) {
            value = Direction.DOWN;
        }
        new ALambdaS115S0201000_23(this, value, i, 0);
        if (i != 0) {
            if (i == 1) {
                if (this.d != NearbyC2FeedPreRenderExp.Strategy.SCROLL_HIT) {
                    this.b.LJI = true;
                }
                NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager = this.b;
                nearbyC2FeedPrerenderManager.LJIIIIZZ = true;
                if (nearbyC2FeedPrerenderManager.LJ()) {
                    RecyclerView recyclerView2 = nearbyC2FeedPrerenderManager.LIZ;
                    RecyclerView.RecycledViewPool recycledViewPool = null;
                    if (recyclerView2 != null) {
                        recycledViewPool = recyclerView2.getRecycledViewPool();
                    }
                    if ((recycledViewPool instanceof C986330bfI) && (c986330bfI = (C986330bfI) recycledViewPool) != null) {
                        c986330bfI.LJFF = true;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        Lazy lazy = NearbyC2FeedPreRenderExp.LIZ;
        if (!NearbyC2FeedPreRenderExp.LJIIIZ || !this.b.LIZLLL) {
            return;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0bem
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.LIZLLL(Scene.FEEDS_SCROLL_IDLE, value);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.b != null && this.d == NearbyC2FeedPreRenderExp.Strategy.SCROLL_HIT && recyclerView.getScrollState() != 2 && this.c != (i3 = UtilsKt.LIZLLL(recyclerView)[0])) {
            this.c = i3;
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0bel
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Direction value;
                    MutableLiveData<Direction> mutableLiveData;
                    NearbyC2FeedScrollForPrerenderListener nearbyC2FeedScrollForPrerenderListener = this.a;
                    NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager = nearbyC2FeedScrollForPrerenderListener.b;
                    Scene scene = Scene.FEEDS_SCROLL_ING;
                    C984690bce c984690bce = nearbyC2FeedScrollForPrerenderListener.a;
                    if (c984690bce == null || (mutableLiveData = c984690bce.d) == null || (value = mutableLiveData.getValue()) == null) {
                        value = Direction.DOWN;
                    }
                    nearbyC2FeedPrerenderManager.LIZLLL(scene, value);
                }
            });
        }
    }
}
