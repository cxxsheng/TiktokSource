package com.bytedance.android.shopping.new_cart.widgets;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes34.dex */
public final class CenterLayoutManager extends LinearLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        super.scrollToPositionWithOffset(i, 300);
    }
}
