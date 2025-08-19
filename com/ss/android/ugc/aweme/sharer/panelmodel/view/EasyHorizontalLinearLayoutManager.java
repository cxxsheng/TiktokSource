package com.ss.android.ugc.aweme.sharer.panelmodel.view;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes34.dex */
public final class EasyHorizontalLinearLayoutManager extends LinearLayoutManager {
    public boolean a;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        if (!super.canScrollHorizontally() && !this.a) {
            return false;
        }
        return true;
    }
}
