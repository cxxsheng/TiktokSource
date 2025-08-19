package com.bytedance.dux.panel.pad;

import X.C10MD;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.BottomSheetBehavior;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class PadBottomSheetBehavior<V extends View> extends BottomSheetBehavior<V> {
    public Location U;
    public boolean V;

    @Override // com.bytedance.dux.panel.BottomSheetBehavior
    public final void calculateCollapsedOffset() {
        int iMax;
        if (this.V) {
            super.calculateCollapsedOffset();
            return;
        }
        if (this.a) {
            int i = this.v - this.w;
            int i2 = this.x;
            iMax = Math.max(i - i2, this.i - i2);
        } else {
            iMax = (this.v - this.w) - this.x;
        }
        this.k = iMax;
        int i3 = C10MD.LIZ[this.U.ordinal()];
        if (i3 != 1 && i3 != 2) {
            if (i3 == 3) {
                this.k /= 2;
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.U = Location.CENTER;
    }

    @Override // com.bytedance.dux.panel.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.V) {
            return super.onInterceptTouchEvent(parent, child, event);
        }
        return false;
    }

    @Override // com.bytedance.dux.panel.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.V) {
            return super.onTouchEvent(parent, child, event);
        }
        return false;
    }

    @Override // com.bytedance.dux.panel.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, V child, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (this.V) {
            super.onLayoutChild(parent, child, i);
            return true;
        }
        parent.onLayoutChild(child, i);
        int height = child.getHeight();
        int height2 = parent.getHeight();
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int i3 = 0;
        if (marginLayoutParams != null) {
            i2 = marginLayoutParams.bottomMargin;
        } else {
            i2 = 0;
        }
        if (height > height2 - i2) {
            ViewGroup.LayoutParams layoutParams2 = child.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2;
                int height3 = parent.getHeight();
                ViewGroup.LayoutParams layoutParams3 = child.getLayoutParams();
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    i3 = marginLayoutParams2.bottomMargin;
                }
                marginLayoutParams3.height = height3 - i3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(child, marginLayoutParams3);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            }
        }
        super.onLayoutChild(parent, child, i);
        return true;
    }

    @Override // com.bytedance.dux.panel.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.V) {
            return super.onStartNestedScroll(coordinatorLayout, child, directTargetChild, target, i, i2);
        }
        return false;
    }
}
