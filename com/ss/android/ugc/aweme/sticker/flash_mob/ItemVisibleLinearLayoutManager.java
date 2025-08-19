package com.ss.android.ugc.aweme.sticker.flash_mob;

import X.C776940USz;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ItemVisibleLinearLayoutManager extends LinearLayoutManager {
    public final C776940USz a;

    public ItemVisibleLinearLayoutManager(FragmentActivity context) {
        C776940USz c776940USz = new C776940USz(0);
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, 0, false);
        this.a = c776940USz;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewFindViewByPosition = findViewByPosition(i);
        if (viewFindViewByPosition == null) {
            super.scrollToPosition(i);
            return;
        }
        int i2 = 0;
        if (canScrollHorizontally()) {
            ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
            if ((layoutParams instanceof RecyclerView.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                int decoratedLeft = getDecoratedLeft(viewFindViewByPosition) - marginLayoutParams.leftMargin;
                int decoratedRight = getDecoratedRight(viewFindViewByPosition) + marginLayoutParams.rightMargin;
                int paddingStart = getPaddingStart() + this.a.LIZ;
                int width = (getWidth() - getPaddingRight()) - this.a.LIZIZ;
                int i3 = paddingStart - decoratedLeft;
                if (i3 <= 0) {
                    if (width - decoratedRight < 0) {
                        int i4 = (width - paddingStart) - (decoratedRight - decoratedLeft);
                        if (i4 > 0) {
                            i2 = i4;
                        }
                    } else {
                        i2 = -i3;
                    }
                }
            }
        }
        scrollToPositionWithOffset(i, i2);
    }
}
