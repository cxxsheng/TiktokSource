package com.ss.android.ugc.aweme.comment.ui.commentlist;

import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;

/* loaded from: classes23.dex */
public final class NoScrollWrapLinearLayoutManager extends WrapLinearLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return false;
    }
}
