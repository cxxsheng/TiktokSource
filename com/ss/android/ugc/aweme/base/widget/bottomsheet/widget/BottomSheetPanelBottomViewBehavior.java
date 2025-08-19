package com.ss.android.ugc.aweme.base.widget.bottomsheet.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes20.dex */
public final class BottomSheetPanelBottomViewBehavior extends CoordinatorLayout.Behavior<View> {
    public int a;

    public BottomSheetPanelBottomViewBehavior() {
        this(null, null);
    }

    public BottomSheetPanelBottomViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean layoutDependsOn(CoordinatorLayout parent, View child, View dependency) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        if (dependency.getId() == R.id.fxo) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onDependentViewChanged(CoordinatorLayout parent, View child, View dependency) {
        int height;
        float height2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        if (this.a < 0 && (dependency.getLayoutParams() instanceof CoordinatorLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = dependency.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof BottomSheetPanelBehavior) {
                this.a = ((ViewPagerBottomSheetBehavior) behavior).getPeekHeight();
            } else if (behavior instanceof BottomSheetBehavior) {
                this.a = ((BottomSheetBehavior) behavior).getPeekHeight();
            }
        }
        float translationY = child.getTranslationY();
        int height3 = parent.getHeight() - dependency.getTop();
        int i = this.a;
        if (i > 0) {
            height2 = parent.getHeight() - (child.getHeight() * RangesKt___RangesKt.coerceAtMost((height3 * 1.0f) / i, 1.0f));
        } else {
            if (height3 > child.getHeight()) {
                height = parent.getHeight() - child.getHeight();
            } else {
                height = parent.getHeight() - height3;
            }
            height2 = height;
        }
        if (translationY == height2) {
            return false;
        }
        child.setTranslationY(height2);
        return true;
    }
}
