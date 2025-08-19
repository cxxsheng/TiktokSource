package com.bytedance.android.xr.business.effect.navigationview.view.common;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.xr.business.effect.navigationview.view.common.XrLinearLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class XrLinearLayoutManager extends LinearLayoutManager {
    public static final /* synthetic */ int a = 0;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        super.scrollToPosition(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrLinearLayoutManager(Context context) {
        super(context, 0, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, final int i) {
        final Context context;
        if (recyclerView != null && (context = recyclerView.getContext()) != null) {
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(this, i, context) { // from class: X.0OHn
                public final float LIZ;
                public final /* synthetic */ XrLinearLayoutManager LIZIZ;

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int getHorizontalSnapPreference() {
                    return super.getHorizontalSnapPreference();
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int calculateTimeForScrolling(int i2) {
                    return Math.min((int) Math.ceil(Math.abs(i2) * this.LIZ), 100);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.LIZIZ = this;
                    this.LIZ = 250.0f / context.getResources().getDisplayMetrics().densityDpi;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                    int i7 = (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
                    this.LIZIZ.getClass();
                    return i7;
                }
            };
            linearSmoothScroller.setTargetPosition(i);
            startSmoothScroll(linearSmoothScroller);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrLinearLayoutManager(Context context, AttributeSet attrs, int i, int i2) {
        super(context, attrs, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }
}
