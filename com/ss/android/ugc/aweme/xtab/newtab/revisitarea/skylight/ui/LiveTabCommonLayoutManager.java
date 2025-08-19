package com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.ui;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes16.dex */
public final class LiveTabCommonLayoutManager extends LinearLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean supportsPredictiveItemAnimations() {
        return false;
    }

    public LiveTabCommonLayoutManager(Context context) {
        super(context, 0, false);
    }
}
