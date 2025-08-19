package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter;

import X.C1IK1;
import android.content.Context;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class MultiScreenUIGesturePresenter {
    public final NewPadMultiScreenDrawerLayout LIZ;
    public int LIZIZ;
    public final float LIZJ;
    public float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public VelocityTracker LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public final int LJIILIIL;

    public final View LIZIZ() {
        Object value = this.LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r1 = r6.getActionMasked()
            com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout r0 = r5.LIZ
            int r0 = r0.getOpenState()
            if (r0 == 0) goto L1c
            r4 = 1
            if (r1 == 0) goto L87
            if (r1 == r4) goto L66
            r0 = 2
            if (r1 == r0) goto L2e
            r0 = 3
            if (r1 == r0) goto L66
        L1c:
            android.view.VelocityTracker r0 = r5.LJI
            if (r0 != 0) goto L26
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r5.LJI = r0
        L26:
            android.view.VelocityTracker r0 = r5.LJI
            if (r0 == 0) goto L2d
            r0.addMovement(r6)
        L2d:
            return
        L2e:
            boolean r0 = r5.LJIIIZ
            if (r0 != r4) goto L1c
            boolean r0 = r5.LJIIJ
            if (r0 != 0) goto L1c
            float r1 = r6.getX()
            float r0 = r5.LJIIJJI
            float r1 = r1 - r0
            float r3 = java.lang.Math.abs(r1)
            float r1 = r6.getY()
            float r0 = r5.LJIIL
            float r1 = r1 - r0
            float r2 = java.lang.Math.abs(r1)
            float r1 = r5.LIZJ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L56
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L1c
        L56:
            r5.LJIIJ = r4
            kotlin.Lazy r0 = r5.LJII
            java.lang.Object r0 = r0.getValue()
            X.1Dfk r0 = (X.C2265891Dfk) r0
            if (r0 == 0) goto L1c
            r0.cl1()
            goto L1c
        L66:
            boolean r0 = r5.LJIIIZ
            if (r0 != r4) goto L1c
            boolean r0 = r5.LJIIJ
            if (r0 != r4) goto L1c
            r0 = 0
            r5.LJIIJ = r0
            r5.LJIIIZ = r0
            kotlin.Lazy r0 = r5.LJII
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L1c
            com.ss.android.ugc.aweme.utils.FpsMonitorFactory$Companion r1 = com.ss.android.ugc.aweme.utils.FpsMonitorFactory.Companion
            java.lang.String r0 = "multi_screen"
            com.ss.android.ugc.aweme.utils.FpsMonitor r0 = r1.create(r0)
            r0.stop()
            goto L1c
        L87:
            float r0 = r6.getX()
            r5.LJIIJJI = r0
            float r0 = r6.getY()
            r5.LJIIL = r0
            r5.LJIIIZ = r4
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter.MultiScreenUIGesturePresenter.onTouchEvent(android.view.MotionEvent):void");
    }

    public MultiScreenUIGesturePresenter(Context context, NewPadMultiScreenDrawerLayout drawerLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawerLayout, "drawerLayout");
        this.LIZ = drawerLayout;
        this.LIZIZ = -1;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 165));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 164));
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.LJ = viewConfiguration.getScaledMaximumFlingVelocity();
        this.LJFF = viewConfiguration.getScaledMinimumFlingVelocity();
        this.LIZJ = viewConfiguration.getScaledTouchSlop();
        this.LJIILIIL = (int) (25 * drawerLayout.getResources().getDisplayMetrics().density);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(View v, boolean z, int i, int i2, int i3, int i4) {
        boolean zLIZ;
        int i5;
        C1IK1 c1ik1;
        Intrinsics.checkNotNullParameter(v, "v");
        if (v instanceof ViewGroup) {
            int scrollX = v.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(v);
            ViewGroup viewGroup = (ViewGroup) v;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1IK1) && (c1ik1 = (C1IK1) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    zLIZ = c1ik1.LIZ();
                } else {
                    zLIZ = true;
                }
                int i6 = i3 + scrollX;
                if (i6 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i6 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && (i5 = i4 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) {
                    if (zLIZ) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        if (LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, i, i2, i6 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                        }
                    }
                    return true;
                }
            }
        }
        if (z && v.canScrollHorizontally(-i)) {
            return true;
        }
        return false;
    }
}
