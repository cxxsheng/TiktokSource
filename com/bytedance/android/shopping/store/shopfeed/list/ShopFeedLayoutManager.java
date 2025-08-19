package com.bytedance.android.shopping.store.shopfeed.list;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopFeedLayoutManager extends LinearLayoutManager {
    public final int a;
    public final float b;

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int getExtraLayoutSpace(RecyclerView.State state) {
        return this.a * 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopFeedLayoutManager(Context context) {
        super(context, 1, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = ScreenUtils.getScreenHeight(context);
        this.b = 100.0f;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNull(recyclerView);
        final Context context = recyclerView.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0Nyj
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return this.LIZ.b / displayMetrics.densityDpi;
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }
}
