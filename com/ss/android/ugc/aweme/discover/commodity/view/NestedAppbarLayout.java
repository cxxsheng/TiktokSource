package com.ss.android.ugc.aweme.discover.commodity.view;

import X.C0XNL;
import X.C1217190hfe;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParentHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS145S0400000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class NestedAppbarLayout extends AppBarLayout implements NestedScrollingChild2 {
    public final NestedScrollingChildHelper a;
    public final C1217190hfe b;
    public Function0<Boolean> c;

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.a.isNestedScrollingEnabled();
    }

    public static final class Behavior extends AppBarLayout.Behavior {
        public boolean a;
        public int b;
        public boolean c;
        public float d;
        public float e;

        public Behavior() {
            this.b = -1;
            setDragCallback(new AppBarLayout.BaseBehavior.BaseDragCallback<AppBarLayout>() { // from class: X.0hfc
                @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
                public final boolean canDrag(AppBarLayout p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    return true;
                }
            });
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Behavior(Context context, AttributeSet attrs) {
            super(context, attrs);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            this.b = -1;
            setDragCallback(new AppBarLayout.BaseBehavior.BaseDragCallback<AppBarLayout>() { // from class: X.0hfc
                @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
                public final boolean canDrag(AppBarLayout p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    return true;
                }
            });
        }

        @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onInterceptTouchEvent(CoordinatorLayout parent, View view, MotionEvent ev) {
            AppBarLayout child = (AppBarLayout) view;
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(child, "child");
            Intrinsics.checkNotNullParameter(ev, "ev");
            if (ev.getActionMasked() == 0 && (child instanceof NestedAppbarLayout)) {
                boolean z = false;
                this.c = false;
                this.d = ev.getRawX();
                this.e = ev.getRawY();
                NestedAppbarLayout nestedAppbarLayout = (NestedAppbarLayout) child;
                Function0<Boolean> function0 = nestedAppbarLayout.c;
                if (function0 != null && function0.invoke().booleanValue()) {
                    z = true;
                }
                this.a = z;
                this.b = -1;
                if (z) {
                    C1217190hfe c1217190hfe = nestedAppbarLayout.b;
                    c1217190hfe.getClass();
                    c1217190hfe.LIZLLL = ev.getRawX();
                    c1217190hfe.LJ = ev.getRawY();
                    c1217190hfe.LJI = -1;
                }
            }
            return super.onInterceptTouchEvent(parent, child, ev);
        }

        @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onTouchEvent(CoordinatorLayout parent, View view, MotionEvent ev) {
            int i;
            AppBarLayout child = (AppBarLayout) view;
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(child, "child");
            Intrinsics.checkNotNullParameter(ev, "ev");
            if (child instanceof NestedAppbarLayout) {
                ALambdaS145S0400000_26 aLambdaS145S0400000_26 = new ALambdaS145S0400000_26(child, this, parent, ev, 0);
                if (this.b == -1) {
                    float fAbs = Math.abs(ev.getRawX() - this.d);
                    float fAbs2 = Math.abs(ev.getRawY() - this.e);
                    float f = (fAbs * fAbs) + (fAbs2 * fAbs2);
                    NestedAppbarLayout nestedAppbarLayout = (NestedAppbarLayout) child;
                    int scaledTouchSlop = ViewConfiguration.get(nestedAppbarLayout.getContext()).getScaledTouchSlop();
                    if (f > scaledTouchSlop * scaledTouchSlop) {
                        if (fAbs2 > fAbs) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        this.b = i;
                    }
                    if (this.b == 0 && this.a) {
                        nestedAppbarLayout.b.LJII.stopNestedScroll(0);
                    }
                }
                if (!this.a && this.b != 0) {
                    NestedAppbarLayout nestedAppbarLayout2 = (NestedAppbarLayout) child;
                    boolean zLIZ = nestedAppbarLayout2.LIZ();
                    boolean z = this.c;
                    this.c = zLIZ;
                    if (z != zLIZ && zLIZ) {
                        C1217190hfe c1217190hfe = nestedAppbarLayout2.b;
                        c1217190hfe.getClass();
                        c1217190hfe.LIZLLL = ev.getRawX();
                        c1217190hfe.LJ = ev.getRawY();
                        c1217190hfe.LJI = -1;
                    }
                    if (this.c) {
                        this.a = nestedAppbarLayout2.LIZIZ(ev, (NestedAppbarLayout$Behavior$onTouchEvent$1) new Function2<Float, Float, Boolean>() { // from class: com.ss.android.ugc.aweme.discover.commodity.view.NestedAppbarLayout$Behavior$onTouchEvent$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Boolean invoke(Float f2, Float f3) {
                                boolean z2;
                                f2.floatValue();
                                if (f3.floatValue() > 0.0f) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                return Boolean.valueOf(z2);
                            }
                        });
                    }
                }
                if (this.a && this.b == 1) {
                    return ((NestedAppbarLayout) child).LIZIZ(ev, (NestedAppbarLayout$Behavior$onTouchEvent$2) new Function2<Float, Float, Boolean>() { // from class: com.ss.android.ugc.aweme.discover.commodity.view.NestedAppbarLayout$Behavior$onTouchEvent$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Boolean invoke(Float f2, Float f3) {
                            f2.floatValue();
                            f3.floatValue();
                            return Boolean.TRUE;
                        }
                    });
                }
                return ((Boolean) aLambdaS145S0400000_26.invoke()).booleanValue();
            }
            return super.onTouchEvent(parent, child, ev);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1217190hfe c1217190hfe = this.b;
        VelocityTracker velocityTracker = c1217190hfe.LIZ;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        c1217190hfe.LIZ = null;
    }

    public final boolean LIZ() {
        try {
            if (getTotalScrollRange() != 0) {
                if (Math.abs(getY() / getTotalScrollRange()) != 0.0f) {
                    return false;
                }
                return true;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.v.nes6", "isexp7", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        return this.a.hasNestedScrollingParent();
    }

    public final void setNeedInterceptScroll(Function0<Boolean> needInterceptScroll) {
        Intrinsics.checkNotNullParameter(needInterceptScroll, "needInterceptScroll");
        this.c = needInterceptScroll;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.a.setNestedScrollingEnabled(z);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        this.a.stopNestedScroll(i);
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.nes6", "com_ss_android_ugc_aweme_discover_commodity_view_NestedAppbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.a.dispatchNestedPreFling(f, f2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        return this.a.startNestedScroll(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedAppbarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new NestedScrollingChildHelper(this);
        new NestedScrollingParentHelper(this);
        this.b = new C1217190hfe(this);
        setNestedScrollingEnabled(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(android.view.MotionEvent r19, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, java.lang.Boolean> r20) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.view.NestedAppbarLayout.LIZIZ(android.view.MotionEvent, kotlin.jvm.functions.Function2):boolean");
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.a.dispatchNestedFling(f, f2, z);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.a.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.a.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }
}
