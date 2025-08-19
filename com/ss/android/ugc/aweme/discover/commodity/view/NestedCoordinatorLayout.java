package com.ss.android.ugc.aweme.discover.commodity.view;

import X.AbstractC1217050hfQ;
import X.C0XNL;
import X.C836530Wky;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class NestedCoordinatorLayout extends C836530Wky implements NestedScrollingChild2 {
    public NestedScrollingChildHelper c;
    public AbstractC1217050hfQ d;
    public boolean e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NestedCoordinatorLayout(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NestedCoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean getDisableChildHelper() {
        return this.e;
    }

    public final AbstractC1217050hfQ getNestedCoordinatorController() {
        return this.d;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        if (this.e) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isNestedScrollingEnabled: ");
        NestedScrollingChildHelper nestedScrollingChildHelper = this.c;
        NestedScrollingChildHelper nestedScrollingChildHelper2 = null;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        sb.append(nestedScrollingChildHelper.isNestedScrollingEnabled());
        StringBuilderCache.release(sb);
        NestedScrollingChildHelper nestedScrollingChildHelper3 = this.c;
        if (nestedScrollingChildHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
        } else {
            nestedScrollingChildHelper2 = nestedScrollingChildHelper3;
        }
        return nestedScrollingChildHelper2.isNestedScrollingEnabled();
    }

    public final void setDisableChildHelper(boolean z) {
        this.e = z;
    }

    public final void setNestedCoordinator(AbstractC1217050hfQ abstractC1217050hfQ) {
        this.d = abstractC1217050hfQ;
        if (abstractC1217050hfQ != null) {
            abstractC1217050hfQ.LIZ = this;
        }
    }

    public final boolean LIZ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        AbstractC1217050hfQ abstractC1217050hfQ = this.d;
        if (abstractC1217050hfQ == null) {
            return super.dispatchTouchEvent(ev);
        }
        return abstractC1217050hfQ.LIZ(ev);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        if (this.e) {
            return false;
        }
        NestedScrollingChildHelper nestedScrollingChildHelper = this.c;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        if (this.e) {
            return;
        }
        NestedScrollingChildHelper nestedScrollingChildHelper = this.c;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        nestedScrollingChildHelper.setNestedScrollingEnabled(z);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        if (this.e) {
            return;
        }
        NestedScrollingChildHelper nestedScrollingChildHelper = this.c;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        nestedScrollingChildHelper.stopNestedScroll(i);
    }

    @Override // X.C836530Wky, androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.NestedCoordinatorLayout", "com_ss_android_ugc_aweme_discover_commodity_view_NestedCoordinatorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        if (this.e) {
            return false;
        }
        NestedScrollingChildHelper nestedScrollingChildHelper = this.c;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.startNestedScroll(i);
    }

    public final void LJI(int i, View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        super.onStopNestedScroll(target, i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        if (this.e) {
            return false;
        }
        NestedScrollingChildHelper nestedScrollingChildHelper = this.c;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.dispatchNestedPreFling(f, f2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        AbstractC1217050hfQ abstractC1217050hfQ = this.d;
        if (abstractC1217050hfQ == null) {
            super.onStopNestedScroll(target, i);
        } else {
            abstractC1217050hfQ.LJIIIIZZ(target, i);
        }
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        if (this.e) {
            return false;
        }
        NestedScrollingChildHelper nestedScrollingChildHelper = this.c;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.startNestedScroll(i, i2);
    }

    public final boolean LIZJ(float f, float f2, View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        return super.onNestedPreFling(target, f, f2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        if (this.e) {
            return false;
        }
        NestedScrollingChildHelper nestedScrollingChildHelper = this.c;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.dispatchNestedFling(f, f2, z);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(target, "target");
        AbstractC1217050hfQ abstractC1217050hfQ = this.d;
        if (abstractC1217050hfQ == null) {
            return super.onNestedPreFling(target, f, f2);
        }
        return abstractC1217050hfQ.LJ(target, f, f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedCoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.e) {
            NestedScrollingChildHelper nestedScrollingChildHelper = new NestedScrollingChildHelper(this);
            this.c = nestedScrollingChildHelper;
            nestedScrollingChildHelper.setNestedScrollingEnabled(true);
        }
    }

    public final boolean LIZIZ(View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        return super.onNestedFling(target, f, f2, z);
    }

    public final boolean LJFF(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return super.onStartNestedScroll(child, target, i, i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NestedCoordinatorLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        if ((i & 4) != 0) {
            i3 = R.attr.__res_0x7f040442;
        } else {
            i3 = 0;
        }
        this(context, attributeSet, i3);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        AbstractC1217050hfQ abstractC1217050hfQ = this.d;
        if (abstractC1217050hfQ == null) {
            return super.onNestedFling(target, f, f2, z);
        }
        return abstractC1217050hfQ.LIZLLL(target, f, f2, z);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        AbstractC1217050hfQ abstractC1217050hfQ = this.d;
        if (abstractC1217050hfQ == null) {
            return super.onStartNestedScroll(child, target, i, i2);
        }
        return abstractC1217050hfQ.LJII(child, target, i, i2);
    }

    public final void LIZLLL(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        super.onNestedPreScroll(target, i, i2, consumed, i3);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        if (this.e) {
            return false;
        }
        NestedScrollingChildHelper nestedScrollingChildHelper = this.c;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        AbstractC1217050hfQ abstractC1217050hfQ = this.d;
        if (abstractC1217050hfQ == null) {
            super.onNestedPreScroll(target, i, i2, consumed, i3);
        } else {
            abstractC1217050hfQ.LJFF(target, i, i2, consumed, i3);
        }
    }

    public final void LJ(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        super.onNestedScroll(target, i, i2, i3, i4, i5);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        if (this.e) {
            return false;
        }
        NestedScrollingChildHelper nestedScrollingChildHelper = this.c;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        AbstractC1217050hfQ abstractC1217050hfQ = this.d;
        if (abstractC1217050hfQ == null) {
            super.onNestedScroll(target, i, i2, i3, i4, i5);
        } else {
            abstractC1217050hfQ.LJI(target, i, i2, i3, i4, i5);
        }
    }
}
