package com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes7.dex */
public class AutoLineLayoutManager extends RecyclerView.LayoutManager {
    public Boolean a = Boolean.FALSE;

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        detachAndScrapAttachedViews(recycler);
        int width = getWidth();
        this.a = Boolean.FALSE;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int iMax = 0;
        for (int i4 = 0; i4 < getItemCount(); i4++) {
            View viewForPosition = recycler.getViewForPosition(i4);
            addView(viewForPosition);
            measureChildWithMargins(viewForPosition, 0, 0);
            int decoratedMeasuredWidth = getDecoratedMeasuredWidth(viewForPosition);
            int decoratedMeasuredHeight = getDecoratedMeasuredHeight(viewForPosition);
            i += decoratedMeasuredWidth;
            if (i <= width) {
                layoutDecorated(viewForPosition, i - decoratedMeasuredWidth, i3, i, i3 + decoratedMeasuredHeight);
                iMax = Math.max(iMax, decoratedMeasuredHeight);
            } else {
                i2++;
                if (i2 >= 2) {
                    this.a = Boolean.TRUE;
                    return;
                }
                if (iMax == 0) {
                    iMax = decoratedMeasuredHeight;
                }
                i3 += iMax;
                layoutDecorated(viewForPosition, 0, i3, decoratedMeasuredWidth, i3 + decoratedMeasuredHeight);
                i = decoratedMeasuredWidth;
                iMax = decoratedMeasuredHeight;
            }
        }
    }
}
