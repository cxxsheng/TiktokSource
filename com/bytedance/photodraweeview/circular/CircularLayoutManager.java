package com.bytedance.photodraweeview.circular;

import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CircularLayoutManager extends RecyclerView.LayoutManager {
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (getItemCount() > 0 && !state.isPreLayout()) {
            detachAndScrapAttachedViews(recycler);
            int itemCount = getItemCount();
            int i = 0;
            int i2 = 0;
            while (i < itemCount) {
                View viewForPosition = recycler.getViewForPosition(i);
                Intrinsics.checkNotNullExpressionValue(viewForPosition, "recycler.getViewForPosition(i)");
                addView(viewForPosition);
                measureChildWithMargins(viewForPosition, 0, 0);
                int decoratedMeasuredWidth = i2 + getDecoratedMeasuredWidth(viewForPosition);
                layoutDecorated(viewForPosition, i2, 0, decoratedMeasuredWidth, getDecoratedMeasuredHeight(viewForPosition));
                if (decoratedMeasuredWidth <= getWidth()) {
                    i++;
                    i2 = decoratedMeasuredWidth;
                } else {
                    return;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIILLIIL(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.pho1.circular.CircularLayoutManager", "com_bytedance_photodraweeview_circular_CircularLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIILLIIL(int r11, androidx.recyclerview.widget.RecyclerView.Recycler r12, androidx.recyclerview.widget.RecyclerView.State r13) {
        /*
            r10 = this;
            java.lang.String r0 = "recycler"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r7 = 0
            r4 = r10
            if (r11 <= 0) goto L80
            int r0 = r4.getChildCount()
            int r0 = r0 + (-1)
            android.view.View r3 = r4.getChildAt(r0)
            if (r3 == 0) goto Lb6
            int r2 = r4.getPosition(r3)
            int r1 = r3.getRight()
            int r0 = r4.getWidth()
            if (r1 >= r0) goto L52
            int r0 = r4.getItemCount()
            int r0 = r0 + (-1)
            if (r2 == r0) goto Lb6
            int r0 = r2 + 1
            android.view.View r5 = r12.getViewForPosition(r0)
            if (r5 == 0) goto L52
            r4.addView(r5)
            r4.measureChildWithMargins(r5, r7, r7)
            int r0 = r4.getDecoratedMeasuredWidth(r5)
            int r9 = r4.getDecoratedMeasuredHeight(r5)
            int r6 = r3.getRight()
            int r8 = r3.getRight()
            int r8 = r8 + r0
            r4.layoutDecorated(r5, r6, r7, r8, r9)
        L52:
            if (r11 == 0) goto Lb6
            int r0 = -r11
            r4.offsetChildrenHorizontal(r0)
            int r3 = r4.getChildCount()
        L5c:
            if (r7 >= r3) goto Lb5
            android.view.View r2 = r4.getChildAt(r7)
            if (r2 == 0) goto L6f
            if (r11 <= 0) goto L72
            int r0 = r2.getRight()
            if (r0 >= 0) goto L6f
            r4.removeAndRecycleView(r2, r12)
        L6f:
            int r7 = r7 + 1
            goto L5c
        L72:
            int r1 = r2.getLeft()
            int r0 = r4.getWidth()
            if (r1 <= r0) goto L6f
            r4.removeAndRecycleView(r2, r12)
            goto L6f
        L80:
            android.view.View r2 = r4.getChildAt(r7)
            if (r2 == 0) goto Lb6
            int r1 = r4.getPosition(r2)
            int r0 = r2.getLeft()
            if (r0 < 0) goto L52
            if (r1 == 0) goto Lb6
            int r0 = r1 + (-1)
            android.view.View r5 = r12.getViewForPosition(r0)
            if (r5 == 0) goto Lb6
            r4.addView(r5, r7)
            r4.measureChildWithMargins(r5, r7, r7)
            int r0 = r4.getDecoratedMeasuredWidth(r5)
            int r9 = r4.getDecoratedMeasuredHeight(r5)
            int r6 = r2.getLeft()
            int r6 = r6 - r0
            int r8 = r2.getLeft()
            r4.layoutDecorated(r5, r6, r7, r8, r9)
            goto L52
        Lb5:
            return r11
        Lb6:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.photodraweeview.circular.CircularLayoutManager.LJIILLIIL(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }
}
