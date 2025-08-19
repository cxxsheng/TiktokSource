package com.bytedance.android.shopping.inflow.promo.widget;

import X.C0XNL;
import X.InterfaceC1217120hfX;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class NestedExpandLayout extends FrameLayout implements NestedScrollingParent3, NestedScrollingChild3 {
    public final NestedScrollingParentHelper a;
    public final NestedScrollingChildHelper b;
    public View c;
    public View d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public InterfaceC1217120hfX j;

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return (i & 2) != 0;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 0) {
            this.c = getChildAt(0);
        }
        if (getChildCount() > 1) {
            this.d = getChildAt(1);
        }
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        return this.b.hasNestedScrollingParent(i);
    }

    public final void setInit(InterfaceC1217120hfX listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.j = listener;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        this.b.stopNestedScroll(i);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro131.w.NestedExpandLayout", "com_bytedance_android_shopping_inflow_promo_widget_NestedExpandLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        return this.b.startNestedScroll(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedExpandLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new NestedScrollingParentHelper(this);
        this.b = new NestedScrollingChildHelper(this);
        this.e = -1;
        this.g = true;
        this.i = -1;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.f = false;
        this.a.onStopNestedScroll(target, i);
        stopNestedScroll(i);
    }

    public final void LIZ(int i, int[] iArr) {
        int measuredHeight;
        int i2;
        View view = this.d;
        if (view == null) {
            return;
        }
        View view2 = this.c;
        if (view2 != null) {
            measuredHeight = view2.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        int i3 = this.e;
        if (i3 < measuredHeight) {
            if (i3 - i >= measuredHeight) {
                this.g = true;
                InterfaceC1217120hfX interfaceC1217120hfX = this.j;
                if (interfaceC1217120hfX != null) {
                    interfaceC1217120hfX.LIZ();
                }
                i2 = measuredHeight - this.e;
            } else {
                i2 = -i;
            }
            ViewCompat.offsetTopAndBottom(view, i2);
            if (iArr != null) {
                iArr[1] = -i2;
            }
            this.e += i2;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        View view = this.c;
        if (view == null) {
            return;
        }
        if (view.getMeasuredHeight() != this.i) {
            this.i = view.getMeasuredHeight();
        }
        if (!this.f && this.g && !this.h) {
            this.e = this.i;
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.f = true;
        this.a.onNestedScrollAccepted(child, target, i, i2);
        startNestedScroll(2, i2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.b.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.d;
        if (view == null) {
            return;
        }
        if (!this.f && this.g && !this.h) {
            this.e = this.i;
        }
        ViewCompat.offsetTopAndBottom(view, this.e);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        View view;
        int i4;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i2 > 0 && (view = this.d) != null && (i4 = this.e) > 0) {
            if (i2 - i4 >= 0) {
                this.g = false;
                InterfaceC1217120hfX interfaceC1217120hfX = this.j;
                if (interfaceC1217120hfX != null) {
                    interfaceC1217120hfX.LIZIZ();
                }
                i2 = this.e;
            }
            ViewCompat.offsetTopAndBottom(view, -i2);
            consumed[1] = i2;
            this.e -= i2;
            this.h = true;
        }
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.b.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (i4 < 0) {
            LIZ(i4, null);
        }
    }

    @Override // androidx.core.view.NestedScrollingChild3
    public final void dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        this.b.dispatchNestedScroll(i, i2, i3, i4, iArr, i5, consumed);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i4 < 0) {
            LIZ(i4, consumed);
        }
    }
}
