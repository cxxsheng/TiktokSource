package com.ss.android.ugc.aweme.o.c2feed.view;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class C2PaddingDecoration extends RecyclerView.ItemDecoration {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;

    public C2PaddingDecoration(int i, boolean z, boolean z2, int i2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        if (this.b) {
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(parent, 697));
            if (childAdapterPosition == 0 || (childAdapterPosition < this.d && !((Boolean) lazy.getValue()).booleanValue())) {
                int i = this.a;
                outRect.set(new Rect(i, i * 2, i, i * 2));
                return;
            }
        }
        if (this.c) {
            int i2 = this.a;
            outRect.set(new Rect(i2, 0, i2, i2 * 2));
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) && layoutParams != null) {
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            if (layoutParams2.getSpanIndex() % this.d == 0) {
                int i3 = this.a;
                outRect.set(new Rect(0, 0, i3, i3 * 2));
            } else {
                int spanIndex = layoutParams2.getSpanIndex();
                int i4 = this.d;
                if (spanIndex % i4 == i4 - 1) {
                    int i5 = this.a;
                    outRect.set(new Rect(i5, 0, 0, i5 * 2));
                } else {
                    int i6 = this.a;
                    outRect.set(new Rect(i6, 0, i6, i6 * 2));
                }
            }
        }
        if (!(layoutParams instanceof GridLayoutManager.LayoutParams) || layoutParams == null) {
            return;
        }
        GridLayoutManager.LayoutParams layoutParams3 = (GridLayoutManager.LayoutParams) layoutParams;
        if (layoutParams3.getSpanIndex() % this.d == 0) {
            int i7 = this.a;
            outRect.set(new Rect(0, 0, i7, i7 * 2));
            return;
        }
        int spanIndex2 = layoutParams3.getSpanIndex();
        int i8 = this.d;
        if (spanIndex2 % i8 == i8 - 1) {
            int i9 = this.a;
            outRect.set(new Rect(i9, 0, 0, i9 * 2));
        } else {
            int i10 = this.a;
            outRect.set(new Rect(i10, 0, i10, i10 * 2));
        }
    }
}
