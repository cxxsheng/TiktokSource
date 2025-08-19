package com.ixigua.commonui.view.recyclerview;

import X.InterfaceC20288014Jv;
import X.InterfaceC2289161EcB;
import X.InterfaceC621070OHm;
import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.CollectionUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes46.dex */
public class ExtendLinearLayoutManager extends ScrollBarFixedLinearLayoutManager implements InterfaceC20288014Jv {
    public final boolean d;
    public CopyOnWriteArrayList<InterfaceC2289161EcB> e;
    public boolean f;
    public ExtendRecyclerView g;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean supportsPredictiveItemAnimations() {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        if (!this.d) {
            return false;
        }
        return super.canScrollHorizontally();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        if (!this.d) {
            return false;
        }
        return super.canScrollVertically();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
    }

    public ExtendLinearLayoutManager(Context context) {
        super(context);
        this.d = true;
    }

    @Override // X.InterfaceC20288014Jv
    public final void LJIIIIZZ(InterfaceC2289161EcB interfaceC2289161EcB) {
        if (interfaceC2289161EcB == null) {
            return;
        }
        CopyOnWriteArrayList<InterfaceC2289161EcB> copyOnWriteArrayList = this.e;
        if (copyOnWriteArrayList == null) {
            this.e = new CopyOnWriteArrayList<>();
        } else if (copyOnWriteArrayList.contains(interfaceC2289161EcB)) {
            return;
        }
        this.e.add(interfaceC2289161EcB);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        if (this.g == null && (recyclerView instanceof ExtendRecyclerView)) {
            this.g = (ExtendRecyclerView) recyclerView;
        }
        super.onAttachedToWindow(recyclerView);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        this.g = null;
        super.onDetachedFromWindow(recyclerView, recycler);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        final int iMax = Math.max(Math.min(i, getItemCount() - 1), 0);
        final Context context = recyclerView.getContext();
        final InterfaceC621070OHm interfaceC621070OHm = null;
        startSmoothScroll(new LinearSmoothScroller(context, iMax, interfaceC621070OHm) { // from class: X.0OHl
            public final float LIZ;

            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final void onStart() {
                super.onStart();
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final void onStop() {
                super.onStop();
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return 80.0f / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final PointF computeScrollVectorForPosition(int i2) {
                return this.LIZIZ.computeScrollVectorForPosition(i2);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateTimeForScrolling(int i2) {
                return (int) Math.ceil(Math.abs(i2) * this.LIZ);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final void onTargetFound(View view, RecyclerView.State state2, RecyclerView.SmoothScroller.Action action) {
                int iCalculateDxToMakeVisible = calculateDxToMakeVisible(view, getHorizontalSnapPreference());
                int iCalculateDyToMakeVisible = calculateDyToMakeVisible(view, getVerticalSnapPreference());
                int iCalculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((iCalculateDxToMakeVisible * iCalculateDxToMakeVisible) + (iCalculateDyToMakeVisible * iCalculateDyToMakeVisible)));
                if (iCalculateTimeForDeceleration > 0) {
                    action.update(-iCalculateDxToMakeVisible, -iCalculateDyToMakeVisible, iCalculateTimeForDeceleration, this.mLinearInterpolator);
                }
            }

            {
                super(context);
                setTargetPosition(iMax);
                this.LIZ = calculateSpeedPerPixel(context.getResources().getDisplayMetrics());
            }
        });
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            int iScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
            if (!CollectionUtils.isEmpty(this.e) && i - iScrollHorizontallyBy != 0) {
                Iterator<InterfaceC2289161EcB> it = this.e.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ();
                }
                return iScrollHorizontallyBy;
            }
            return iScrollHorizontallyBy;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2;
        try {
            int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
            if (!CollectionUtils.isEmpty(this.e) && (i2 = i - iScrollVerticallyBy) != 0) {
                Iterator<InterfaceC2289161EcB> it = this.e.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(i2);
                }
                return iScrollVerticallyBy;
            }
            return iScrollVerticallyBy;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    public ExtendLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.d = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean onRequestChildFocus(RecyclerView recyclerView, RecyclerView.State state, View view, View view2) {
        if (!this.f && !super.onRequestChildFocus(recyclerView, state, view, view2)) {
            return false;
        }
        return true;
    }
}
