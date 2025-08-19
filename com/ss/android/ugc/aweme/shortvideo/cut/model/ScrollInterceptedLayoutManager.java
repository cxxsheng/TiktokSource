package com.ss.android.ugc.aweme.shortvideo.cut.model;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes52.dex */
public final class ScrollInterceptedLayoutManager extends LinearLayoutManager {
    public boolean a;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        if (super.canScrollHorizontally() && this.a) {
            return true;
        }
        return false;
    }

    public ScrollInterceptedLayoutManager(Context context) {
        super(context, 0, false);
        this.a = true;
    }

    public ScrollInterceptedLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = true;
    }
}
