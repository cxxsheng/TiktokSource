package com.ss.android.ugc.aweme.im.utils;

import X.C1739270vFi;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public final class AutoLineLayoutManager extends RecyclerView.LayoutManager {
    public final int a = 2;
    public boolean b;

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        detachAndScrapAttachedViews(recycler);
        int width = getWidth();
        int itemCount = getItemCount();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int iCoerceAtLeast = 0;
        while (i3 < itemCount) {
            View viewForPosition = recycler.getViewForPosition(i3);
            Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
            addView(viewForPosition);
            measureChildWithMargins(viewForPosition, i, i);
            int decoratedMeasuredWidth = getDecoratedMeasuredWidth(viewForPosition);
            int decoratedMeasuredHeight = getDecoratedMeasuredHeight(viewForPosition);
            i2 += decoratedMeasuredWidth;
            if (i2 <= width) {
                layoutDecorated(viewForPosition, i2 - decoratedMeasuredWidth, i5, i2, i5 + decoratedMeasuredHeight);
                iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, decoratedMeasuredHeight);
            } else {
                i4++;
                if (i4 >= this.a) {
                    if (!this.b) {
                        this.b = true;
                        EmojiServiceProxy.get().LJIILJJIL();
                        C1739270vFi.LIZ.LIZJ();
                        return;
                    }
                    return;
                }
                if (iCoerceAtLeast == 0) {
                    iCoerceAtLeast = decoratedMeasuredHeight;
                }
                i5 += iCoerceAtLeast;
                layoutDecorated(viewForPosition, 0, i5, decoratedMeasuredWidth, i5 + decoratedMeasuredHeight);
                iCoerceAtLeast = decoratedMeasuredHeight;
                i2 = decoratedMeasuredWidth;
            }
            i3++;
            i = 0;
        }
    }
}
