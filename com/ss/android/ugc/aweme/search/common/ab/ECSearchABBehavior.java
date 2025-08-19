package com.ss.android.ugc.aweme.search.common.ab;

import X.C1194570h5A;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class ECSearchABBehavior extends CoordinatorLayout.Behavior<View> {
    public FrameLayout a;
    public FrameLayout b;
    public FrameLayout c;
    public final int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchABBehavior(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean layoutDependsOn(CoordinatorLayout parent, View child, View dependency) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        if (!(dependency instanceof FrameLayout) && !super.layoutDependsOn(parent, child, dependency)) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, View child, int i) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (this.a == null) {
            this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.xcb);
        }
        if (this.b == null) {
            FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.xb4);
            this.b = frameLayout2;
            if (frameLayout2 != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id.xb5);
            } else {
                frameLayout = null;
            }
            this.c = frameLayout;
        }
        return super.onLayoutChild(parent, child, i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onDependentViewChanged(CoordinatorLayout parent, View child, View dependency) {
        int i;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        if ((dependency instanceof FrameLayout) && dependency.getId() == R.id.xb1) {
            ECSearchABBottomSheetBehavior eCSearchABBottomSheetBehaviorLIZ = C1194570h5A.LIZ(dependency);
            int height = parent.getHeight();
            if (eCSearchABBottomSheetBehaviorLIZ.d) {
                i = -1;
            } else {
                i = eCSearchABBottomSheetBehaviorLIZ.b;
            }
            float top = (r1 - dependency.getTop()) / (height - i);
            FrameLayout frameLayout = this.a;
            if (frameLayout != null) {
                if (top > 0.5f) {
                    top = 0.5f;
                }
                frameLayout.setAlpha(top);
            }
            FrameLayout frameLayout2 = this.c;
            if (frameLayout2 != null) {
                int top2 = (height - dependency.getTop()) + this.d;
                ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = top2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
                }
            }
        }
        return super.onDependentViewChanged(parent, child, dependency);
    }
}
