package com.ixigua.commonui.view.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.reflect.Reflect;

/* loaded from: classes46.dex */
public class ScrollBarFixedLinearLayoutManager extends LinearLayoutManager {
    public OrientationHelper a;
    public boolean b;
    public boolean c;

    public final void LJIILLIIL() {
        if (this.a != null) {
            return;
        }
        try {
            this.a = (OrientationHelper) Reflect.on(this).get("mOrientationHelper", new Class[0]);
        } catch (Throwable unused) {
            this.c = true;
        }
    }

    public ScrollBarFixedLinearLayoutManager(Context context) {
        super(context, 1, false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        if (this.b && !this.c) {
            if (this.a == null) {
                int iComputeHorizontalScrollExtent = super.computeHorizontalScrollExtent(state);
                LJIILLIIL();
                return iComputeHorizontalScrollExtent;
            }
            return computeScrollExtent(state);
        }
        return super.computeHorizontalScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        if (this.b && !this.c) {
            if (this.a == null) {
                int iComputeHorizontalScrollOffset = super.computeHorizontalScrollOffset(state);
                LJIILLIIL();
                return iComputeHorizontalScrollOffset;
            }
            return computeScrollOffset(state);
        }
        return super.computeHorizontalScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollRange(RecyclerView.State state) {
        if (this.b && !this.c) {
            if (this.a == null) {
                int iComputeHorizontalScrollRange = super.computeHorizontalScrollRange(state);
                LJIILLIIL();
                return iComputeHorizontalScrollRange;
            }
            return computeScrollRange(state);
        }
        return super.computeHorizontalScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        if (this.b && !this.c) {
            if (this.a == null) {
                int iComputeVerticalScrollExtent = super.computeVerticalScrollExtent(state);
                LJIILLIIL();
                return iComputeVerticalScrollExtent;
            }
            return computeScrollExtent(state);
        }
        return super.computeVerticalScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        if (this.b && !this.c) {
            if (this.a == null) {
                int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset(state);
                LJIILLIIL();
                return iComputeVerticalScrollOffset;
            }
            return computeScrollOffset(state);
        }
        return super.computeVerticalScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollRange(RecyclerView.State state) {
        if (this.b && !this.c) {
            if (this.a == null) {
                int iComputeVerticalScrollRange = super.computeVerticalScrollRange(state);
                LJIILLIIL();
                return iComputeVerticalScrollRange;
            }
            return computeScrollRange(state);
        }
        return super.computeVerticalScrollRange(state);
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        LJIILLIIL();
        OrientationHelper orientationHelper = this.a;
        View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
        View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
        boolean zIsSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
        if (getChildCount() == 0 || state.getItemCount() == 0 || viewFindFirstVisibleChildClosestToStart == null || viewFindFirstVisibleChildClosestToEnd == null) {
            return 0;
        }
        if (!zIsSmoothScrollbarEnabled) {
            return Math.abs(getPosition(viewFindFirstVisibleChildClosestToStart) - getPosition(viewFindFirstVisibleChildClosestToEnd)) + 1;
        }
        return Math.min(orientationHelper.getTotalSpace(), orientationHelper.getDecoratedEnd(viewFindFirstVisibleChildClosestToEnd) - orientationHelper.getDecoratedStart(viewFindFirstVisibleChildClosestToStart));
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        LJIILLIIL();
        OrientationHelper orientationHelper = this.a;
        View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
        View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
        boolean zIsSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
        if (getChildCount() == 0 || state.getItemCount() == 0 || viewFindFirstVisibleChildClosestToStart == null || viewFindFirstVisibleChildClosestToEnd == null) {
            return 0;
        }
        if (!zIsSmoothScrollbarEnabled) {
            return state.getItemCount();
        }
        return (int) (((orientationHelper.getDecoratedEnd(viewFindFirstVisibleChildClosestToEnd) - orientationHelper.getDecoratedStart(viewFindFirstVisibleChildClosestToStart)) / (Math.abs(getPosition(viewFindFirstVisibleChildClosestToStart) - getPosition(viewFindFirstVisibleChildClosestToEnd)) + 1)) * state.getItemCount());
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        int iMax;
        if (getChildCount() == 0) {
            return 0;
        }
        LJIILLIIL();
        OrientationHelper orientationHelper = this.a;
        View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
        View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
        boolean zIsSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
        boolean reverseLayout = getReverseLayout();
        if (getChildCount() == 0 || state.getItemCount() == 0 || viewFindFirstVisibleChildClosestToStart == null || viewFindFirstVisibleChildClosestToEnd == null) {
            return 0;
        }
        int iMin = Math.min(getPosition(viewFindFirstVisibleChildClosestToStart), getPosition(viewFindFirstVisibleChildClosestToEnd));
        int iMax2 = Math.max(getPosition(viewFindFirstVisibleChildClosestToStart), getPosition(viewFindFirstVisibleChildClosestToEnd));
        if (reverseLayout) {
            iMax = Math.max(0, (state.getItemCount() - iMax2) - 1);
        } else {
            iMax = Math.max(0, iMin);
        }
        if (zIsSmoothScrollbarEnabled) {
            return Math.round((iMax * (Math.abs(orientationHelper.getDecoratedEnd(viewFindFirstVisibleChildClosestToEnd) - orientationHelper.getDecoratedStart(viewFindFirstVisibleChildClosestToStart)) / (Math.abs(getPosition(viewFindFirstVisibleChildClosestToStart) - getPosition(viewFindFirstVisibleChildClosestToEnd)) + 1))) + (orientationHelper.getStartAfterPadding() - orientationHelper.getDecoratedStart(viewFindFirstVisibleChildClosestToStart)));
        }
        return iMax;
    }

    private View findFirstVisibleChildClosestToEnd(boolean z, boolean z2) {
        if (getReverseLayout()) {
            return findOneVisibleChild(0, getChildCount(), z, z2);
        }
        return findOneVisibleChild(getChildCount() - 1, -1, z, z2);
    }

    private View findFirstVisibleChildClosestToStart(boolean z, boolean z2) {
        if (getReverseLayout()) {
            return findOneVisibleChild(getChildCount() - 1, -1, z, z2);
        }
        return findOneVisibleChild(0, getChildCount(), z, z2);
    }

    public ScrollBarFixedLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    private View findOneVisibleChild(int i, int i2, boolean z, boolean z2) {
        int i3;
        LJIILLIIL();
        int startAfterPadding = this.a.getStartAfterPadding();
        int endAfterPadding = this.a.getEndAfterPadding();
        if (i2 > i) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        View view = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int decoratedStart = this.a.getDecoratedStart(childAt);
            int decoratedEnd = this.a.getDecoratedEnd(childAt);
            if (decoratedStart <= endAfterPadding && decoratedEnd >= startAfterPadding) {
                if (z) {
                    if (decoratedStart >= startAfterPadding && decoratedEnd <= endAfterPadding) {
                        return childAt;
                    }
                    if (z2 && view == null) {
                        view = childAt;
                    }
                } else {
                    return childAt;
                }
            }
            i += i3;
        }
        return view;
    }
}
