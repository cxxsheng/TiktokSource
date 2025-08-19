package com.lynx.tasm.behavior.ui.list;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* loaded from: classes46.dex */
public class GapItemDecoration extends RecyclerView.ItemDecoration {
    public int mColumnCount;
    public int mCrossAxisGap;
    public boolean mIsRTL;
    public boolean mIsVertical = true;
    public int mMainAxisGap;

    public void setColumnCount(int i) {
        this.mColumnCount = i;
    }

    public void setCrossAxisGap(int i) {
        this.mCrossAxisGap = i;
    }

    public void setIsRTL(boolean z) {
        this.mIsRTL = z;
    }

    public void setIsVertical(boolean z) {
        this.mIsVertical = z;
    }

    public void setMainAxisGap(int i) {
        this.mMainAxisGap = i;
    }

    private void UpdateMainAxisOutRect(Rect rect, boolean z) {
        int i = 0;
        if (this.mIsVertical) {
            if (!z) {
                i = this.mMainAxisGap;
            }
            rect.top = i;
        } else if (this.mIsRTL) {
            if (!z) {
                i = this.mMainAxisGap;
            }
            rect.right = i;
        } else {
            if (!z) {
                i = this.mMainAxisGap;
            }
            rect.left = i;
        }
    }

    private void UpdateCrossAxisOutRect(Rect rect, boolean z, int i) {
        if (z) {
            return;
        }
        int i2 = this.mCrossAxisGap;
        int i3 = this.mColumnCount;
        int i4 = (i2 * (i3 - 1)) / i3;
        if (i == 0) {
            if (this.mIsVertical) {
                rect.right = i4;
                return;
            } else {
                rect.bottom = i4;
                return;
            }
        }
        if (i == i3 - 1) {
            if (this.mIsVertical) {
                rect.left = i4;
                return;
            } else {
                rect.top = i4;
                return;
            }
        }
        if (this.mIsVertical) {
            int i5 = i4 / 2;
            rect.left = i5;
            rect.right = i5;
        } else {
            int i6 = i4 / 2;
            rect.top = i6;
            rect.bottom = i6;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        boolean z;
        View view2;
        super.getItemOffsets(rect, view, recyclerView, state);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
        if ((adapter instanceof UIListAdapter) && (childViewHolder instanceof ListViewHolder)) {
            UIListAdapter uIListAdapter = (UIListAdapter) adapter;
            int adapterPosition = childViewHolder.getAdapterPosition();
            boolean z2 = false;
            if (adapterPosition == 0 || (adapterPosition < this.mColumnCount && uIListAdapter.getSectionHeaderForPosition(adapterPosition) == -1)) {
                z = true;
            } else {
                z = false;
            }
            UpdateMainAxisOutRect(rect, z);
            if (this.mColumnCount > 1 && (view2 = childViewHolder.itemView) != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof GridLayoutManager.LayoutParams) {
                    GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) layoutParams;
                    if (layoutParams2.getSpanSize() == this.mColumnCount) {
                        z2 = true;
                    }
                    UpdateCrossAxisOutRect(rect, z2, layoutParams2.getSpanIndex());
                    return;
                }
                if (!(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
                    return;
                }
                StaggeredGridLayoutManager.LayoutParams layoutParams3 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
                UpdateCrossAxisOutRect(rect, layoutParams3.isFullSpan(), layoutParams3.getSpanIndex());
            }
        }
    }
}
