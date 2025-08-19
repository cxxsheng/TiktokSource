package com.ss.android.ugc.aweme.search.visualsearch;

import X.C1227030hvW;
import X.C1227070hva;
import X.InterfaceC1227100hvd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.widget.ViewDragHelper;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VisualSearchBehavior<V extends View> extends SearchBottomSheetBehavior<V> {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f12197J = 0;
    public Function1<? super View, Boolean> E;
    public final boolean F;
    public boolean G;
    public Integer H;
    public final C1227070hva I;

    public VisualSearchBehavior() {
        this(null, null);
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior
    public final int LJIIIZ(int i) {
        Integer num = this.H;
        if (num != null) {
            return num.intValue();
        }
        return super.LJIIIZ(i);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hva] */
    public VisualSearchBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = AvOutsideServiceImpl.LIZ().abTestService().abScanQuestionEnable();
        this.I = new InterfaceC1227100hvd() { // from class: X.0hva
            @Override // X.InterfaceC1227100hvd
            public final Interpolator create() {
                return new Interpolator() { // from class: X.0hvc
                    @Override // android.animation.TimeInterpolator
                    public final float getInterpolation(float f) {
                        float f2 = f - 1.0f;
                        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior
    public final ViewDragHelper LJI(CoordinatorLayout parent, ViewDragHelper.Callback callback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return C1227030hvW.LIZ(parent, this.I, callback);
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior
    public final boolean shouldHide(View view, float f) {
        int top;
        if (f <= 0.0f) {
            if (view != null) {
                top = view.getTop();
            } else {
                top = 0;
            }
            if (top <= this.f) {
                return super.shouldHide(view, f);
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        Function1<? super View, Boolean> function1 = this.E;
        if (function1 != null && function1.invoke(child).booleanValue()) {
            return false;
        }
        return super.onInterceptTouchEvent(parent, child, event);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    @Override // com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(float r5, float r6, android.view.View r7) {
        /*
            r4 = this;
            java.lang.String r0 = "releasedChild"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r4.F
            if (r0 != 0) goto Ld
            super.LJIIJ(r5, r6, r7)
            return
        Ld:
            r0 = 0
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r3 = 3
            if (r1 >= 0) goto L3e
            boolean r0 = r4.j
            if (r0 != 0) goto L3b
            int r0 = r7.getTop()
            int r2 = r4.g
            if (r0 <= r2) goto L3b
        L1f:
            r3 = 4
        L20:
            androidx.customview.widget.ViewDragHelper r1 = r4.l
            if (r1 == 0) goto Lcb
            int r0 = r7.getLeft()
            boolean r0 = r1.settleCapturedViewAt(r0, r2)
            if (r0 == 0) goto Lcb
            r0 = 2
            r4.setStateInternal(r0)
            X.0hvT r0 = new X.0hvT
            r0.<init>(r4, r7, r3)
            androidx.core.view.ViewCompat.postOnAnimation(r7, r0)
            return
        L3b:
            int r2 = r4.f
            goto L20
        L3e:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.settings.VSearchBehaviorSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L76
            if (r1 != 0) goto L69
            int r2 = r7.getTop()
            int r0 = r4.f
            int r0 = r2 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r4.g
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            if (r1 >= r0) goto L66
            int r2 = r4.f
            goto L20
        L66:
            int r2 = r4.g
            goto L1f
        L69:
            boolean r0 = r4.j
            if (r0 != 0) goto L93
            int r0 = r7.getTop()
            int r2 = r4.g
            if (r0 >= r2) goto L93
            goto L1f
        L76:
            boolean r0 = r4.j
            if (r0 != 0) goto L84
            int r0 = r7.getTop()
            int r2 = r4.g
            if (r0 >= r2) goto L84
            r3 = 4
            goto L20
        L84:
            boolean r0 = r4.h
            if (r0 == 0) goto La8
            boolean r0 = r4.shouldHide(r7, r6)
            if (r0 == 0) goto La8
            int r2 = r4.LJIIIIZZ()
            goto La1
        L93:
            boolean r0 = r4.h
            if (r0 == 0) goto La4
            boolean r0 = r4.shouldHide(r7, r6)
            if (r0 == 0) goto La4
            int r2 = r4.LJIIIIZZ()
        La1:
            r3 = 5
            goto L20
        La4:
            int r2 = r4.g
            goto L1f
        La8:
            if (r1 != 0) goto Lc7
            int r2 = r7.getTop()
            int r0 = r4.f
            int r0 = r2 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r4.g
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            if (r1 >= r0) goto Lc3
            int r2 = r4.f
            goto L20
        Lc3:
            int r2 = r4.g
            goto L1f
        Lc7:
            int r2 = r4.g
            goto L1f
        Lcb:
            r4.setStateInternal(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior.LJIIJ(float, float, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0042 A[PHI: r2
      0x0042: PHI (r2v9 int) = (r2v0 int), (r2v3 int), (r2v7 int), (r2v11 int) binds: [B:51:0x00c2, B:50:0x00bf, B:35:0x0075, B:21:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a3  */
    @Override // com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r5, V r6, android.view.View r7) {
        /*
            r4 = this;
            java.lang.String r0 = "coordinatorLayout"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "child"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r4.F
            if (r0 != 0) goto L17
            super.onStopNestedScroll(r5, r6, r7)
            return
        L17:
            int r1 = r6.getTop()
            int r0 = r4.f
            r3 = 3
            if (r1 != r0) goto L24
            r4.setStateInternal(r3)
            return
        L24:
            java.lang.ref.WeakReference<android.view.View> r0 = r4.r
            if (r0 == 0) goto L63
            java.lang.Object r0 = r0.get()
            if (r7 != r0) goto L63
            boolean r0 = r4.o
            if (r0 == 0) goto L63
            int r0 = r4.n
            if (r0 <= 0) goto L6b
            boolean r0 = r4.j
            if (r0 != 0) goto L68
            int r0 = r6.getTop()
            int r2 = r4.g
            if (r0 <= r2) goto L68
        L42:
            r3 = 4
        L43:
            androidx.customview.widget.ViewDragHelper r1 = r4.l
            if (r1 == 0) goto L64
            int r0 = r6.getLeft()
            boolean r0 = r1.smoothSlideViewTo(r6, r0, r2)
            if (r0 == 0) goto L64
            r0 = 2
            r4.setStateInternal(r0)
            X.0hvT r0 = new X.0hvT
            r0.<init>(r4, r6, r3)
            androidx.core.view.ViewCompat.postOnAnimation(r6, r0)
        L5d:
            r0 = 0
            r4.o = r0
            r0 = 1
            r4.G = r0
        L63:
            return
        L64:
            r4.setStateInternal(r3)
            goto L5d
        L68:
            int r2 = r4.f
            goto L43
        L6b:
            boolean r0 = r4.j
            if (r0 != 0) goto L78
            int r0 = r6.getTop()
            int r2 = r4.g
            if (r0 >= r2) goto L78
            goto L42
        L78:
            boolean r0 = r4.h
            if (r0 == 0) goto La3
            android.view.VelocityTracker r0 = r4.f12176t
            if (r0 != 0) goto L86
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r4.f12176t = r0
        L86:
            android.view.VelocityTracker r2 = r4.f12176t
            r1 = 1000(0x3e8, float:1.401E-42)
            float r0 = r4.a
            r2.computeCurrentVelocity(r1, r0)
            android.view.VelocityTracker r1 = r4.f12176t
            int r0 = r4.u
            float r0 = r1.getYVelocity(r0)
            boolean r0 = r4.shouldHide(r6, r0)
            if (r0 == 0) goto La3
            int r2 = r4.LJIIIIZZ()
            r3 = 5
            goto L43
        La3:
            int r0 = r4.n
            if (r0 != 0) goto Lc2
            int r2 = r6.getTop()
            int r0 = r4.f
            int r0 = r2 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r4.g
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            if (r1 >= r0) goto Lbf
            int r2 = r4.f
            goto L43
        Lbf:
            int r2 = r4.g
            goto L42
        Lc2:
            int r2 = r4.g
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View):void");
    }
}
