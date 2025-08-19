package com.ss.android.ugc.aweme.favorites.ui.video.sub;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.o.c2feed.core.WrapStaggeredGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ScrollTopStaggerdLayoutManager extends WrapStaggeredGridLayoutManager {
    public final Context b;

    public ScrollTopStaggerdLayoutManager(Context context) {
        super(2, 1);
        this.b = context;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        final Context context = this.b;
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0lRC
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int getVerticalSnapPreference() {
                return -1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final PointF computeScrollVectorForPosition(int i2) {
                return this.LIZ.computeScrollVectorForPosition(i2);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 20.0f / displayMetrics.densityDpi;
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }
}
