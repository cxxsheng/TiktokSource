package com.ss.android.ugc.aweme.flowfeed.ui;

import android.content.Context;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;

/* loaded from: classes15.dex */
public final class f extends WrapLinearLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return false;
    }

    public f(Context context) {
        super(context);
    }
}
