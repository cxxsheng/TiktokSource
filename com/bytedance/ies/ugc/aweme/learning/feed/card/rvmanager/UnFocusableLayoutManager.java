package com.bytedance.ies.ugc.aweme.learning.feed.card.rvmanager;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.profile.ui.WrapStaggeredGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class UnFocusableLayoutManager extends WrapStaggeredGridLayoutManager {
    public UnFocusableLayoutManager() {
        super(2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean requestChildRectangleOnScreen(RecyclerView parent, View child, Rect rect, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (parent.getChildCount() > 0 && Intrinsics.areEqual("LearningTopVideoCardHolder", parent.getChildAt(0).getTag())) {
            return false;
        }
        return super.requestChildRectangleOnScreen(parent, child, rect, z, z2);
    }
}
