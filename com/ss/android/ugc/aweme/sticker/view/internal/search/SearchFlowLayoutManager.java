package com.ss.android.ugc.aweme.sticker.view.internal.search;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SearchFlowLayoutManager extends RecyclerView.LayoutManager {
    public final SparseArray<View> a = new SparseArray<>();
    public final SparseArray<Rect> b = new SparseArray<>();
    public int c;
    public int d;
    public int e;
    public int f;

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean supportsPredictiveItemAnimations() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter<?> adapter, RecyclerView.Adapter<?> adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            View view = this.a.get(i);
            Intrinsics.checkNotNullExpressionValue(view, "get(...)");
            Rect rect = this.b.get(i);
            Intrinsics.checkNotNullExpressionValue(rect, "get(...)");
            Rect rect2 = rect;
            layoutDecorated(view, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            int i2 = this.e - this.d;
            if (i2 <= 0) {
                return 0;
            }
            int i3 = this.f;
            int i4 = i + i3;
            if (i4 < 0) {
                i2 = 0;
            } else if (i4 <= i2) {
                i2 = i4;
            }
            int i5 = i2 - i3;
            offsetChildrenVertical(-i5);
            this.f = i2;
            return i5;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.v.in.sea.SearchFlowLayoutManager", "com_ss_android_ugc_aweme_sticker_view_internal_search_SearchFlowLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onMeasure(recycler, state, i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int iDip2Px = (int) UIUtils.dip2Px(12.0f);
        removeAndRecycleAllViews(recycler);
        recycler.clear();
        this.a.clear();
        this.e = 0;
        this.c = (size - getPaddingRight()) - getPaddingLeft();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int itemCount = getItemCount();
        for (int i3 = 0; i3 < itemCount; i3++) {
            View viewForPosition = recycler.getViewForPosition(i3);
            Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
            addView(viewForPosition);
            measureChildWithMargins(viewForPosition, 0, 0);
            this.a.put(i3, viewForPosition);
        }
        int itemCount2 = getItemCount();
        int i4 = paddingTop;
        for (int i5 = 0; i5 < itemCount2; i5++) {
            View view = this.a.get(i5);
            Intrinsics.checkNotNullExpressionValue(view, "get(...)");
            View view2 = view;
            int decoratedMeasuredWidth = getDecoratedMeasuredWidth(view2);
            int decoratedMeasuredHeight = getDecoratedMeasuredHeight(view2);
            if (decoratedMeasuredWidth > this.c - paddingLeft) {
                paddingLeft = getPaddingLeft();
                i4 = paddingTop;
            }
            int i6 = decoratedMeasuredHeight + i4;
            this.b.put(i5, new Rect(paddingLeft, i4, paddingLeft + decoratedMeasuredWidth, i6));
            paddingLeft += decoratedMeasuredWidth + iDip2Px;
            if (i6 >= paddingTop) {
                paddingTop = i6 + iDip2Px;
            }
        }
        int paddingTop2 = paddingTop - getPaddingTop();
        this.e = paddingTop2;
        int paddingTop3 = paddingTop2 + getPaddingTop() + getPaddingBottom();
        if (mode == Integer.MIN_VALUE ? paddingTop3 <= size2 : mode != 1073741824) {
            size2 = paddingTop3;
        }
        this.d = (size2 - getPaddingTop()) - getPaddingBottom();
        setMeasuredDimension(size, size2);
    }
}
