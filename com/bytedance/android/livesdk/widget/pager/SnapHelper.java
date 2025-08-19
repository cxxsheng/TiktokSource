package com.bytedance.android.livesdk.widget.pager;

import Y.ASListenerS5S0110000_49;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.widget.pager.SnapHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes46.dex */
public abstract class SnapHelper extends RecyclerView.OnFlingListener {
    public RecyclerView LIZ;
    public Scroller LIZIZ;
    public final ASListenerS5S0110000_49 LIZJ = new ASListenerS5S0110000_49(this, 3);

    public abstract int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view);

    public abstract View findSnapView(RecyclerView.LayoutManager layoutManager);

    public abstract int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2);

    public void snapToTargetExistingView() {
        RecyclerView.LayoutManager layoutManager;
        View viewFindSnapView;
        RecyclerView recyclerView = this.LIZ;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewFindSnapView = findSnapView(layoutManager)) == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = calculateDistanceToFinalSnap(layoutManager, viewFindSnapView);
        int i = iArrCalculateDistanceToFinalSnap[0];
        if (i != 0 || iArrCalculateDistanceToFinalSnap[1] != 0) {
            this.LIZ.smoothScrollBy(i, iArrCalculateDistanceToFinalSnap[1]);
        }
    }

    public LinearSmoothScroller createSnapScroller(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider)) {
            return null;
        }
        final Context context = this.LIZ.getContext();
        return new LinearSmoothScroller(context) { // from class: X.1EYt
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return 100.0f / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                SnapHelper snapHelper = this.LIZ;
                int[] iArrCalculateDistanceToFinalSnap = snapHelper.calculateDistanceToFinalSnap(snapHelper.LIZ.getLayoutManager(), view);
                int i = iArrCalculateDistanceToFinalSnap[0];
                int i2 = iArrCalculateDistanceToFinalSnap[1];
                int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
                if (iCalculateTimeForDeceleration > 0) {
                    action.update(i, i2, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
                }
            }
        };
    }

    public void attachToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.LIZ;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(this.LIZJ);
            this.LIZ.setOnFlingListener(null);
        }
        this.LIZ = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() == null) {
                this.LIZ.addOnScrollListener(this.LIZJ);
                this.LIZ.setOnFlingListener(this);
                this.LIZIZ = new Scroller(this.LIZ.getContext(), new DecelerateInterpolator());
                snapToTargetExistingView();
                return;
            }
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
    }

    public int[] calculateScrollDistance(int i, int i2) {
        this.LIZIZ.fling(0, 0, i, i2, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
        return new int[]{this.LIZIZ.getFinalX(), this.LIZIZ.getFinalY()};
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
    public boolean onFling(int i, int i2) {
        LinearSmoothScroller linearSmoothScrollerCreateSnapScroller;
        int iFindTargetSnapPosition;
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if (layoutManager == null || this.LIZ.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.LIZ.getMinFlingVelocity();
        if ((Math.abs(i2) <= minFlingVelocity && Math.abs(i) <= minFlingVelocity) || !(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (linearSmoothScrollerCreateSnapScroller = createSnapScroller(layoutManager)) == null || (iFindTargetSnapPosition = findTargetSnapPosition(layoutManager, i, i2)) == -1) {
            return false;
        }
        linearSmoothScrollerCreateSnapScroller.setTargetPosition(iFindTargetSnapPosition);
        layoutManager.startSmoothScroll(linearSmoothScrollerCreateSnapScroller);
        return true;
    }
}
