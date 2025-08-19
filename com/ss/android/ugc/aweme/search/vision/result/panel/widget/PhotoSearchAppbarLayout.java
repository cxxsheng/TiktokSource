package com.ss.android.ugc.aweme.search.vision.result.panel.widget;

import X.C0XNL;
import X.C1217140hfZ;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS145S0400000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PhotoSearchAppbarLayout extends AppBarLayout implements NestedScrollingChild2 {
    public final NestedScrollingChildHelper a;
    public final C1217140hfZ b;
    public Function0<Boolean> c;
    public boolean d;
    public boolean e;

    public final boolean getCanConsumeNestedScroll() {
        return this.e;
    }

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
            setDragCallback(new AppBarLayout.BaseBehavior.BaseDragCallback<AppBarLayout>() { // from class: X.0hfa
                @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
                public final boolean canDrag(AppBarLayout p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (p0 instanceof PhotoSearchAppbarLayout) {
                        return ((PhotoSearchAppbarLayout) p0).d;
                    }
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
            setDragCallback(new AppBarLayout.BaseBehavior.BaseDragCallback<AppBarLayout>() { // from class: X.0hfa
                @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
                public final boolean canDrag(AppBarLayout p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (p0 instanceof PhotoSearchAppbarLayout) {
                        return ((PhotoSearchAppbarLayout) p0).d;
                    }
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
            if (ev.getActionMasked() == 0 && (child instanceof PhotoSearchAppbarLayout)) {
                boolean z = false;
                this.c = false;
                this.d = ev.getRawX();
                this.e = ev.getRawY();
                PhotoSearchAppbarLayout photoSearchAppbarLayout = (PhotoSearchAppbarLayout) child;
                Function0<Boolean> function0 = photoSearchAppbarLayout.c;
                if (function0 != null && function0.invoke().booleanValue()) {
                    z = true;
                }
                this.a = z;
                this.b = -1;
                if (z) {
                    C1217140hfZ c1217140hfZ = photoSearchAppbarLayout.b;
                    c1217140hfZ.getClass();
                    c1217140hfZ.LIZLLL = ev.getRawX();
                    c1217140hfZ.LJ = ev.getRawY();
                    c1217140hfZ.LJI = -1;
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
            if (child instanceof PhotoSearchAppbarLayout) {
                ALambdaS145S0400000_26 aLambdaS145S0400000_26 = new ALambdaS145S0400000_26(child, this, parent, ev, 4);
                if (this.b == -1) {
                    float fAbs = Math.abs(ev.getRawX() - this.d);
                    float fAbs2 = Math.abs(ev.getRawY() - this.e);
                    float f = (fAbs * fAbs) + (fAbs2 * fAbs2);
                    PhotoSearchAppbarLayout photoSearchAppbarLayout = (PhotoSearchAppbarLayout) child;
                    int scaledTouchSlop = ViewConfiguration.get(photoSearchAppbarLayout.getContext()).getScaledTouchSlop();
                    if (f > scaledTouchSlop * scaledTouchSlop) {
                        if (fAbs2 > fAbs) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        this.b = i;
                    }
                    if (this.b == 0 && this.a) {
                        photoSearchAppbarLayout.b.LJII.stopNestedScroll(0);
                    }
                }
                if (!this.a && this.b != 0) {
                    PhotoSearchAppbarLayout photoSearchAppbarLayout2 = (PhotoSearchAppbarLayout) child;
                    boolean zLIZ = photoSearchAppbarLayout2.LIZ();
                    boolean z = this.c;
                    this.c = zLIZ;
                    if (z != zLIZ && zLIZ) {
                        C1217140hfZ c1217140hfZ = photoSearchAppbarLayout2.b;
                        c1217140hfZ.getClass();
                        c1217140hfZ.LIZLLL = ev.getRawX();
                        c1217140hfZ.LJ = ev.getRawY();
                        c1217140hfZ.LJI = -1;
                    }
                    if (this.c) {
                        this.a = photoSearchAppbarLayout2.LIZIZ(ev, (PhotoSearchAppbarLayout$Behavior$onTouchEvent$1) new Function2<Float, Float, Boolean>() { // from class: com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout$Behavior$onTouchEvent$1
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
                    return ((PhotoSearchAppbarLayout) child).LIZIZ(ev, (PhotoSearchAppbarLayout$Behavior$onTouchEvent$2) new Function2<Float, Float, Boolean>() { // from class: com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout$Behavior$onTouchEvent$2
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

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
            onNestedPreScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, int i, int i2, int[] consumed, int i3) {
            Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
            Intrinsics.checkNotNullParameter(child, "child");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(consumed, "consumed");
            if (child instanceof PhotoSearchAppbarLayout) {
                if (i2 >= 0 || ((PhotoSearchAppbarLayout) child).getCanConsumeNestedScroll()) {
                    super.onNestedPreScroll(coordinatorLayout, child, target, i, i2, consumed, i3);
                    return;
                }
                return;
            }
            super.onNestedPreScroll(coordinatorLayout, child, target, i, i2, consumed, i3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1217140hfZ c1217140hfZ = this.b;
        VelocityTracker velocityTracker = c1217140hfZ.LIZ;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        c1217140hfZ.LIZ = null;
    }

    public final boolean LIZ() {
        try {
            if (getTotalScrollRange() == 0) {
                return true;
            }
            if (Math.abs(getY() / getTotalScrollRange()) == 0.0f) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.res.pa.w.pho55", "isexp7", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    public final void setCanConsumeNestedScroll(boolean z) {
        this.e = z;
    }

    public final void setCanDrag(boolean z) {
        this.d = z;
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

    public final void setPinView(final View view) {
        addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0hfb
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                View view2 = view;
                if (view2 != null) {
                    view2.setTranslationY(-i);
                }
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.pa.w.pho55", "com_ss_android_ugc_aweme_search_vision_result_panel_widget_PhotoSearchAppbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
    public PhotoSearchAppbarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new NestedScrollingChildHelper(this);
        this.b = new C1217140hfZ(this);
        this.d = true;
        setNestedScrollingEnabled(true);
        this.e = true;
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout.LIZIZ(android.view.MotionEvent, kotlin.jvm.functions.Function2):boolean");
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
