package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.grid;

import X.C0M4D;
import X.C1002890c60;
import X.InterfaceC1002990c6A;
import X.InterfaceC1094790eUE;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class DopGridLayoutManager extends GridLayoutManager implements C0M4D, InterfaceC1094790eUE, InterfaceC1002990c6A {
    public static final Rect d = new Rect();
    public List<Integer> a;
    public List<Integer> b;
    public final int[] c;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // X.InterfaceC1002990c6A
    public final void setCanScroll(boolean z) {
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new C1002890c60(-2, -2);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof C1002890c60;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        super.onLayoutChildren(recycler, state);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(Context c, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(c, "c");
        return new GridLayoutManager.LayoutParams(c, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DopGridLayoutManager(Context context, int i, int i2) {
        super(context, i, i2, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = InterfaceC1094790eUE.N2;
        this.b = InterfaceC1094790eUE.O2;
        Intrinsics.checkNotNullExpressionValue(OrientationHelper.createHorizontalHelper(this), "createHorizontalHelper(...)");
        new SparseArray();
        this.c = new int[2];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        try {
            LJIILLIIL(recycler, state, i, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.gri.dop1", "omea", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recycler measure error: ");
            sb.append(e);
            SharkMobHelper.LIZJ("layout_failed", "grid_layout", StringBuilderCache.release(sb), null);
        }
    }

    public final void LJIILLIIL(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        int itemCount = state.getItemCount();
        if (itemCount == 0) {
            super.onMeasure(recycler, state, i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < itemCount) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, i3);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, i3);
            int[] iArr = this.c;
            View viewForPosition = recycler.getViewForPosition(i4);
            Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
            ViewGroup.LayoutParams layoutParams = viewForPosition.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            viewForPosition.measure(ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, getPaddingLeft() + getPaddingRight(), marginLayoutParams.width), ViewGroup.getChildMeasureSpec(iMakeMeasureSpec2, getPaddingTop() + getPaddingBottom(), marginLayoutParams.height));
            Rect rect = d;
            rect.set(0, 0, 0, 0);
            calculateItemDecorationsForChild(viewForPosition, rect);
            iArr[0] = viewForPosition.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + rect.left + rect.right;
            iArr[1] = viewForPosition.getMeasuredHeight() + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin + rect.top + rect.bottom;
            if (viewForPosition.getParent() == null) {
                recycler.recycleView(viewForPosition);
            }
            if (getOrientation() == 0) {
                int[] iArr2 = this.c;
                i6 += iArr2[0];
                if (i4 == 0) {
                    i5 = iArr2[1];
                }
            } else {
                int[] iArr3 = this.c;
                i5 += iArr3[1];
                if (i4 == 0) {
                    i6 = iArr3[0];
                }
            }
            i4++;
            i3 = 0;
        }
        if (mode != 1073741824) {
            size = i6;
        }
        if (mode2 != 1073741824) {
            size2 = i5;
        }
        setMeasuredDimension(size, size2);
    }
}
