package com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ImNestedCoordinatorLayout extends CoordinatorLayout implements NestedScrollingChild2, NestedScrollingParent3 {
    public NestedScrollingChildHelper a;
    public Function3<? super View, ? super Float, ? super Float, Boolean> b;
    public boolean c;

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        NestedScrollingChildHelper nestedScrollingChildHelper = this.a;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.isNestedScrollingEnabled();
    }

    public final void setIsIntercept(boolean z) {
        this.c = z;
    }

    public final void setNeedInterceptScroll(Function3<? super View, ? super Float, ? super Float, Boolean> needInterceptScroll) {
        Intrinsics.checkNotNullParameter(needInterceptScroll, "needInterceptScroll");
        this.b = needInterceptScroll;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        NestedScrollingChildHelper nestedScrollingChildHelper = this.a;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        NestedScrollingChildHelper nestedScrollingChildHelper = this.a;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        nestedScrollingChildHelper.setNestedScrollingEnabled(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        NestedScrollingChildHelper nestedScrollingChildHelper = this.a;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.startNestedScroll(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        NestedScrollingChildHelper nestedScrollingChildHelper = this.a;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        nestedScrollingChildHelper.stopNestedScroll(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        if (ev.getActionMasked() == 0 && zDispatchTouchEvent && this.c) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return zDispatchTouchEvent;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.searchemoji.ImNestedCoordinatorLayout", "com_ss_android_ugc_aweme_im_business_chat_feature_searchemoji_ImNestedCoordinatorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImNestedCoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.__res_0x7f040442);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        NestedScrollingChildHelper nestedScrollingChildHelper = this.a;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.dispatchNestedPreFling(f, f2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        super.onStopNestedScroll(target, i);
        stopNestedScroll(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        NestedScrollingChildHelper nestedScrollingChildHelper = this.a;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.startNestedScroll(i, i2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        NestedScrollingChildHelper nestedScrollingChildHelper = this.a;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.dispatchNestedFling(f, f2, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImNestedCoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        NestedScrollingChildHelper nestedScrollingChildHelper = new NestedScrollingChildHelper(this);
        this.a = nestedScrollingChildHelper;
        nestedScrollingChildHelper.setNestedScrollingEnabled(true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(target, "target");
        boolean zOnNestedPreFling = super.onNestedPreFling(target, f, f2);
        Function3<? super View, ? super Float, ? super Float, Boolean> function3 = this.b;
        if (((function3 == null || !function3.invoke(target, Float.valueOf(f), Float.valueOf(f2)).booleanValue()) && dispatchNestedPreFling(f, f2)) || zOnNestedPreFling) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        boolean zOnNestedFling = super.onNestedFling(target, f, f2, z);
        Function3<? super View, ? super Float, ? super Float, Boolean> function3 = this.b;
        if (((function3 == null || !function3.invoke(target, Float.valueOf(f), Float.valueOf(f2)).booleanValue()) && dispatchNestedFling(f, f2, z)) || zOnNestedFling) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (i2 == 0) {
            stopNestedScroll(1);
            ViewCompat.stopNestedScroll(child, 1);
        }
        boolean zOnStartNestedScroll = super.onStartNestedScroll(child, target, i, i2);
        if (startNestedScroll(i, i2) || zOnStartNestedScroll) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        int[] iArr = new int[2];
        Function3<? super View, ? super Float, ? super Float, Boolean> function3 = this.b;
        if (function3 == null || !function3.invoke(target, Float.valueOf(i), Float.valueOf(i2)).booleanValue()) {
            dispatchNestedPreScroll(i, i2, iArr, null);
            consumed[0] = consumed[0] + iArr[0];
            consumed[1] = consumed[1] + iArr[1];
            iArr[0] = 0;
            iArr[1] = 0;
        }
        super.onNestedPreScroll(target, i - consumed[0], i2 - consumed[1], iArr);
        consumed[0] = consumed[0] + iArr[0];
        consumed[1] = consumed[1] + iArr[1];
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        NestedScrollingChildHelper nestedScrollingChildHelper = this.a;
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
        int[] iArr = new int[2];
        Function3<? super View, ? super Float, ? super Float, Boolean> function3 = this.b;
        if (function3 == null || !function3.invoke(target, Float.valueOf(i), Float.valueOf(i2)).booleanValue()) {
            dispatchNestedPreScroll(i, i2, iArr, null, i3);
            consumed[0] = consumed[0] + iArr[0];
            consumed[1] = consumed[1] + iArr[1];
            iArr[0] = 0;
            iArr[1] = 0;
        }
        super.onNestedPreScroll(target, i - consumed[0], i2 - consumed[1], iArr, i3);
        consumed[0] = consumed[0] + iArr[0];
        consumed[1] = consumed[1] + iArr[1];
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(target, "target");
        int[] iArr = {i, i};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(target, iArr);
        int i5 = iArr[0];
        int i6 = iArr[1];
        super.onNestedScroll(target, i, i2, i3, i4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(target, iArr);
        int i7 = iArr[0] - i5;
        int i8 = iArr[1] - i6;
        dispatchNestedScroll(i, i2, i3 + i7, i4 + i8, null);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        NestedScrollingChildHelper nestedScrollingChildHelper = this.a;
        if (nestedScrollingChildHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childHelper");
            nestedScrollingChildHelper = null;
        }
        return nestedScrollingChildHelper.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        int[] iArr = {i, i};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(target, iArr);
        int i6 = iArr[0];
        int i7 = iArr[1];
        super.onNestedScroll(target, i, i2, i3, i4, i5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(target, iArr);
        int i8 = iArr[0] - i6;
        int i9 = iArr[1] - i7;
        dispatchNestedScroll(i, i2, i3 + i8, i4 + i9, null, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        onNestedScroll(target, i, i2, i3, i4, i5);
    }
}
