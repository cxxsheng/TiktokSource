package com.ss.android.ugc.aweme.hubble.feed;

import com.ss.android.ugc.aweme.o.c2feed.core.WrapStaggeredGridLayoutManager;

/* loaded from: classes20.dex */
public final class fixWrapStaggeredGridLayoutManager extends WrapStaggeredGridLayoutManager {
    public boolean b;

    public fixWrapStaggeredGridLayoutManager() {
        super(2, 1);
        this.b = true;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        if (this.b) {
            return super.canScrollVertically();
        }
        return false;
    }
}
