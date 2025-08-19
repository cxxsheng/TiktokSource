package com.ss.android.ugc.aweme.sticker.slideslip.rv;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes24.dex */
public class BaseCenterLayoutManager extends LinearLayoutManager {
    public final boolean a;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        if (this.a && super.canScrollHorizontally()) {
            return true;
        }
        return false;
    }

    public BaseCenterLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
        this.a = true;
    }
}
