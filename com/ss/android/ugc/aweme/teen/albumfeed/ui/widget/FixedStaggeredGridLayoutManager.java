package com.ss.android.ugc.aweme.teen.albumfeed.ui.widget;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* loaded from: classes22.dex */
public final class FixedStaggeredGridLayoutManager extends StaggeredGridLayoutManager {
    public boolean a;

    public FixedStaggeredGridLayoutManager() {
        super(2, 1);
        this.a = true;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        if (this.a) {
            return super.canScrollHorizontally();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        if (this.a) {
            return super.canScrollVertically();
        }
        return false;
    }
}
