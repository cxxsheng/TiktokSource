package com.ss.android.ugc.aweme.widget;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LinearSpacingItemDecoration extends RecyclerView.ItemDecoration {
    public int a;
    public final int b = -1;
    public final Point c = new Point(0, 0);
    public final Function2<? super RecyclerView, ? super Point, Unit> d = AFLambdaS420S0000000_7.get$arr$(39);
    public final Rect e = new Rect();

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        boolean z;
        int itemCount;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (!(parent.getLayoutManager() instanceof LinearLayoutManager)) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (((LinearLayoutManager) layoutManager).getOrientation() == 1) {
            z = true;
        } else {
            z = false;
        }
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        this.d.invoke(parent, this.c);
        Point point = this.c;
        int i = point.x;
        int i2 = point.y;
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        if (childAdapterPosition == 0) {
            this.e.top = 0;
        } else if (childAdapterPosition == itemCount - 1) {
            this.e.bottom = 0;
        }
        int i3 = this.b;
        Rect rect = this.e;
        rect.top = 0;
        if (childAdapterPosition >= i && childAdapterPosition < i2 - 1) {
            rect.bottom = this.a;
        }
        if (z) {
            outRect.set(rect);
        } else {
            outRect.left = 0;
            outRect.right = rect.bottom;
        }
    }
}
