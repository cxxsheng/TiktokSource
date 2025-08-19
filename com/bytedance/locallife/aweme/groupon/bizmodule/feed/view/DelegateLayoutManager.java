package com.bytedance.locallife.aweme.groupon.bizmodule.feed.view;

import X.C1013200cMd;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.LifemallStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedRefreshOptExp;
import com.ss.android.ugc.aweme.o.c2feed.core.WrapStaggeredGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DelegateLayoutManager extends WrapStaggeredGridLayoutManager {
    public final WrapStaggeredGridLayoutManager b;

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return this.b.canScrollVertically();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getHeight() {
        WrapStaggeredGridLayoutManager wrapStaggeredGridLayoutManager = this.b;
        if (wrapStaggeredGridLayoutManager instanceof LifemallStaggeredGridLayoutManager) {
            return wrapStaggeredGridLayoutManager.getHeight();
        }
        return super.getHeight();
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean supportsPredictiveItemAnimations() {
        if (NearbyC2FeedRefreshOptExp.LIZ()) {
            return false;
        }
        return super.supportsPredictiveItemAnimations();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        WrapStaggeredGridLayoutManager wrapStaggeredGridLayoutManager = this.b;
        if (wrapStaggeredGridLayoutManager instanceof LifemallStaggeredGridLayoutManager) {
            wrapStaggeredGridLayoutManager.onAttachedToWindow(recyclerView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DelegateLayoutManager(WrapStaggeredGridLayoutManager base) {
        super(base.getSpanCount(), base.getOrientation());
        Intrinsics.checkNotNullParameter(base, "base");
        this.b = base;
    }

    public final void LJIJ(RecyclerView recyclerView, int i, int i2) {
        Context context;
        if (recyclerView != null) {
            context = recyclerView.getContext();
        } else {
            context = null;
        }
        C1013200cMd c1013200cMd = new C1013200cMd(context);
        c1013200cMd.setTargetPosition(i);
        c1013200cMd.LIZ = i2;
        startSmoothScroll(c1013200cMd);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Context context;
        if (recyclerView != null) {
            context = recyclerView.getContext();
        } else {
            context = null;
        }
        C1013200cMd c1013200cMd = new C1013200cMd(context);
        c1013200cMd.setTargetPosition(i);
        startSmoothScroll(c1013200cMd);
    }
}
