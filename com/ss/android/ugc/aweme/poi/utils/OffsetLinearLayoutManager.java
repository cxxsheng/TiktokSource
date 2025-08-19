package com.ss.android.ugc.aweme.poi.utils;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;

/* loaded from: classes23.dex */
public final class OffsetLinearLayoutManager extends WrapLinearLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt != null) {
                childAt.getHeight();
            }
            throw null;
        }
    }
}
