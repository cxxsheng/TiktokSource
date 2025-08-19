package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.C1EKQ;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes17.dex */
public final class SmoothToCenterLinearLayoutManager extends LinearLayoutManager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmoothToCenterLinearLayoutManager(Context context) {
        super(context, 1, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(final RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        final Ref.IntRef intRef = new Ref.IntRef();
        if (recyclerView.getAdapter() instanceof C1EKQ) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.widget.baseadapter.HeaderAndFooterWrapper");
            intRef.element = ((C1EKQ) adapter).a.size();
        }
        final Context context = recyclerView.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0cV2
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 100.0f / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                int i7 = 0;
                if (intRef.element > 0) {
                    RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
                    Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.widget.baseadapter.HeaderAndFooterWrapper");
                    View view = ((C1EKQ) adapter2).a.get(intRef.element - 1);
                    if (view != null) {
                        RecyclerView.LayoutManager layoutManager = getLayoutManager();
                        Intrinsics.checkNotNull(layoutManager);
                        int decoratedBottom = layoutManager.getDecoratedBottom(view);
                        if (decoratedBottom > 0) {
                            i7 = decoratedBottom / 2;
                        }
                    }
                }
                return ((i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2))) - i7;
            }
        };
        linearSmoothScroller.setTargetPosition(i + intRef.element);
        startSmoothScroll(linearSmoothScroller);
    }
}
