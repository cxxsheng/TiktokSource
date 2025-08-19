package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex;

import X.C2289631Ecw;
import X.InterfaceC1002990c6A;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class DopFlexboxLayoutManager extends FlexboxLayoutManager implements InterfaceC1002990c6A {
    public RecyclerView.State A;
    public final int[] B;
    public boolean C;

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        if (this.C && super.canScrollHorizontally()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        if (this.C && super.canScrollVertically()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager, X.InterfaceC2289701Ed3
    public final int getFlexItemCount() {
        Integer numValueOf;
        RecyclerView.State state = this.A;
        if (state != null) {
            numValueOf = Integer.valueOf(state.getItemCount());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            numValueOf = 0;
        }
        return numValueOf.intValue();
    }

    @Override // X.InterfaceC1002990c6A
    public final void setCanScroll(boolean z) {
        this.C = z;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager, X.InterfaceC2289701Ed3
    public final void LJIIL(C2289631Ecw flexLine) {
        Intrinsics.checkNotNullParameter(flexLine, "flexLine");
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.onLayoutCompleted(state);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DopFlexboxLayoutManager(Context context) {
        super(context, 0, 1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.B = new int[2];
        this.C = true;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        this.A = state;
        super.onLayoutChildren(recycler, state);
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager, X.InterfaceC2289701Ed3
    public final int getChildHeightMeasureSpec(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager, X.InterfaceC2289701Ed3
    public final int getChildWidthMeasureSpec(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager, X.InterfaceC2289701Ed3
    public final void LJFF(View view, int i, int i2, C2289631Ecw flexLine) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(flexLine, "flexLine");
        super.LJFF(view, i, i2, flexLine);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        try {
            LJJIJIL(recycler, state, i, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.fle3.dop", "omea", "java/lang/Exception", ProfileManager.VERSION);
            super.onMeasure(recycler, state, i, i2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recycler measure error: ");
            sb.append(e);
            SharkMobHelper.LIZJ("layout_failed", "flex_layout", StringBuilderCache.release(sb), null);
        }
    }

    public final void LJJIJIL(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        int flexItemCount = getFlexItemCount();
        if (flexItemCount == 0) {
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
        for (int i6 = 0; i6 < flexItemCount; i6++) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, i3);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i6, i3);
            int[] iArr = this.B;
            View viewForPosition = recycler.getViewForPosition(i6);
            Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
            ViewGroup.LayoutParams layoutParams = viewForPosition.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            viewForPosition.measure(ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, getPaddingLeft() + getPaddingRight(), marginLayoutParams.width), ViewGroup.getChildMeasureSpec(iMakeMeasureSpec2, getPaddingTop() + getPaddingBottom(), marginLayoutParams.height));
            Rect rect = new Rect();
            calculateItemDecorationsForChild(viewForPosition, rect);
            iArr[0] = viewForPosition.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            iArr[1] = viewForPosition.getMeasuredHeight() + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
            if (isMainAxisDirectionHorizontal()) {
                iArr[0] = iArr[0] + rect.left + rect.right;
            } else {
                iArr[1] = iArr[1] + rect.top + rect.bottom;
            }
            if (viewForPosition.getParent() == null) {
                recycler.recycleView(viewForPosition);
            }
            if (this.a == 0) {
                int[] iArr2 = this.B;
                i3 = 0;
                i5 += iArr2[0];
                if (i6 == 0) {
                    i4 = iArr2[1];
                }
            } else {
                i3 = 0;
                int[] iArr3 = this.B;
                i4 += iArr3[1];
                if (i6 == 0) {
                    i5 = iArr3[0];
                }
            }
        }
        if (mode != 1073741824) {
            size = i5;
        }
        if (mode2 != 1073741824) {
            size2 = i4;
        }
        setMeasuredDimension(size, size2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DopFlexboxLayoutManager onMeasure width ");
        sb.append(View.MeasureSpec.getSize(i));
        sb.append(" mode ");
        sb.append(View.MeasureSpec.getMode(i));
        StringBuilderCache.release(sb);
    }
}
