package com.ss.android.ugc.tools.view.widget;

import X.C1367270lZi;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.tools.utils.UIUtils;

/* loaded from: classes24.dex */
public class ScrollCenterLayoutManager extends LinearLayoutManager {
    public C1367270lZi a;
    public final Context b;

    public ScrollCenterLayoutManager(Context context) {
        super(context, 0, false);
        this.b = context;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        scrollToPositionWithOffset(i, (int) ((getWidth() / 2) - UIUtils.dip2Px(this.b, 45.0f)));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0lZi] */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        final Context context = recyclerView.getContext();
        if (this.a == null) {
            this.a = new LinearSmoothScroller(context) { // from class: X.0lZi
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    return 200.0f / displayMetrics.densityDpi;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                    return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
                }
            };
        }
        C1367270lZi c1367270lZi = this.a;
        c1367270lZi.setTargetPosition(i);
        startSmoothScroll(c1367270lZi);
    }

    public ScrollCenterLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.b = context;
    }
}
