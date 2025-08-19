package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.partshow.behavior;

import X.C1227360hw3;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiNestedBottomSheetBehavior<V extends View> extends AiBottomSheetBehavior<V> {
    public View K;
    public boolean L;
    public Function0<? extends View> M;
    public View N;

    public final View LJIIL() {
        View viewInvoke;
        if (this.N == null) {
            Function0<? extends View> function0 = this.M;
            if (function0 != null) {
                viewInvoke = function0.invoke();
            } else {
                viewInvoke = null;
            }
            this.N = viewInvoke;
        }
        return this.N;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior
    public final View findScrollingChild(View view) {
        return LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior
    public final C1227360hw3 LJIIJ(View releasedChild) {
        Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
        int top = releasedChild.getTop();
        if (top < Math.abs(top - this.j)) {
            return new C1227360hw3(0, 3);
        }
        return new C1227360hw3(this.j, 4);
    }

    public AiNestedBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = true;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior
    public final int LJII(int i, int i2, View child) {
        int i3;
        Intrinsics.checkNotNullParameter(child, "child");
        int i4 = this.j;
        if (this.k) {
            i3 = this.u;
        } else {
            i3 = i4;
        }
        return MathUtils.clamp(i, i4, i3);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.K == null) {
            return super.onInterceptTouchEvent(parent, child, event);
        }
        if (event.getAction() == 0) {
            Rect rect = new Rect();
            View view = this.K;
            Intrinsics.checkNotNull(view);
            view.getGlobalVisibleRect(rect);
            this.L = rect.contains((int) event.getRawX(), (int) event.getRawY());
        }
        if (this.L) {
            return super.onInterceptTouchEvent(parent, child, event);
        }
        if (LJIIJJI(event, child)) {
            return super.onInterceptTouchEvent(parent, child, event);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        super.onStopNestedScroll(coordinatorLayout, child, target, i);
        this.L = false;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior
    public final C1227360hw3 LJIIIZ(CoordinatorLayout coordinatorLayout, V child, View target, int i) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (Intrinsics.areEqual(LJIIL(), target)) {
            return new C1227360hw3(this.j, 4);
        }
        C1227360hw3 c1227360hw3LJIIIZ = super.LJIIIZ(coordinatorLayout, child, target, i);
        Intrinsics.checkNotNull(c1227360hw3LJIIIZ);
        return c1227360hw3LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (Intrinsics.areEqual(target, LJIIL())) {
            if (LJFF() == 0.0f) {
                return false;
            }
            return super.onNestedPreFling(coordinatorLayout, child, target, f, f2);
        }
        return super.onNestedPreFling(coordinatorLayout, child, target, f, f2);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        if (i2 == 1) {
            return false;
        }
        return super.onStartNestedScroll(coordinatorLayout, child, directTargetChild, target, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int[] consumed, int i3) {
        RecyclerView.LayoutManager layoutManager;
        int top;
        View childAt;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (Intrinsics.areEqual(target, LJIIL())) {
            View viewLJIIL = LJIIL();
            if (viewLJIIL != null) {
                Integer numValueOf = null;
                if ((viewLJIIL instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJIIL) != null) {
                    layoutManager = recyclerView.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if (!(layoutManager instanceof LinearLayoutManager)) {
                    layoutManager = null;
                }
                boolean zCanScrollVertically = viewLJIIL.canScrollVertically(-1);
                if (layoutManager != null && (childAt = layoutManager.getChildAt(0)) != null) {
                    numValueOf = Integer.valueOf(layoutManager.getPosition(childAt));
                    top = childAt.getTop();
                } else {
                    top = 0;
                }
                if (zCanScrollVertically || top != 0 || numValueOf == null || numValueOf.intValue() != 0) {
                    return;
                }
            }
            if (Math.abs(i2) <= Math.abs(i)) {
                return;
            }
            if (i2 < 0) {
                super.onNestedPreScroll(coordinatorLayout, child, target, i, i2, consumed, i3);
            } else {
                if (LJFF() >= 0.0f) {
                    return;
                }
                if (LJI(child.getTop() - i2) > 0.0f) {
                    i2 = child.getTop() - this.j;
                }
                super.onNestedPreScroll(coordinatorLayout, child, target, i, i2, consumed, i3);
            }
        }
    }
}
