package com.tt.miniapp.page.beforeunload;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class GridSpaceItemDecoration extends RecyclerView.ItemDecoration {
    public final boolean centerOneRow;
    public final int columnSpacing;
    public final int rowSpacing;
    public final int spanCount;

    public GridSpaceItemDecoration(int i, int i2, int i3, boolean z) {
        this.spanCount = i;
        this.rowSpacing = i2;
        this.columnSpacing = i3;
        this.centerOneRow = z;
    }

    private final void setCenterOneRow(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int itemCount;
        int i = this.columnSpacing;
        rect.left = i / 2;
        rect.right = i / 2;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        int width = recyclerView.getWidth();
        int i2 = this.spanCount;
        int i3 = this.columnSpacing;
        int i4 = width - (((width - ((i2 - 1) * i3)) / i2) * itemCount);
        int i5 = itemCount - 1;
        int i6 = (i4 - (i3 * i5)) / 2;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            rect.left = i6;
        }
        if (childAdapterPosition == i5) {
            rect.right = i6;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int itemCount;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (this.spanCount <= 1) {
            return;
        }
        if (this.centerOneRow) {
            RecyclerView.Adapter adapter = parent.getAdapter();
            if (adapter != null) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = 0;
            }
            if (itemCount < this.spanCount) {
                setCenterOneRow(outRect, view, parent, state);
                return;
            }
        }
        int i = this.spanCount;
        int i2 = childAdapterPosition % i;
        int i3 = this.columnSpacing;
        outRect.left = (i2 * i3) / i;
        outRect.right = i3 - (((i2 + 1) * i3) / i);
        if (childAdapterPosition >= i) {
            outRect.top = this.rowSpacing;
        }
    }
}
