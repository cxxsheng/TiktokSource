package com.ss.android.ugc.aweme.longervideo.landscape.view;

import X.C0O9A;
import X.C0O9B;
import X.C0O9C;
import android.content.Context;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HorizontalSwipeContainer extends FrameLayout {
    public final C0O9B a;
    public WeakReference<C0O9C> b;
    public C0O9A c;
    public float d;
    public float e;
    public VelocityTracker f;

    public final void setListener(C0O9A listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    public static View LIZ(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof C0O9C) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewLIZ = LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                if (viewLIZ != null) {
                    return viewLIZ;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            X.0O9A r0 = r6.c
            if (r0 != 0) goto L13
            boolean r1 = super.onInterceptTouchEvent(r7)
        L8:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto Lac
            boolean r5 = r0.booleanValue()
            goto L8d
        L13:
            if (r7 == 0) goto L47
            float r4 = r7.getRawX()
            float r2 = r7.getRawY()
            int r0 = r7.getAction()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L47
            int r0 = r1.intValue()
            if (r0 != 0) goto L50
            r6.d = r4
            r6.e = r2
            java.lang.ref.WeakReference<X.0O9C> r0 = r6.b
            if (r0 == 0) goto L38
            r0.clear()
        L38:
            android.view.View r1 = LIZ(r6)
            boolean r0 = r1 instanceof X.C0O9C
            if (r0 == 0) goto L47
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r1)
            r6.b = r0
        L47:
            r1 = 0
        L48:
            android.view.VelocityTracker r0 = r6.f
            if (r0 == 0) goto L8
            r0.addMovement(r7)
            goto L8
        L50:
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto L47
            float r0 = r6.d
            float r4 = r4 - r0
            float r0 = r6.e
            float r2 = r2 - r0
            float r3 = java.lang.Math.abs(r4)
            float r2 = java.lang.Math.abs(r2)
            java.lang.ref.WeakReference<X.0O9C> r0 = r6.b
            if (r0 == 0) goto L71
            java.lang.Object r1 = r0.get()
            X.0O9C r1 = (X.C0O9C) r1
            if (r1 != 0) goto L73
        L71:
            X.0O9B r1 = r6.a
        L73:
            float r3 = r3 - r2
            r0 = 1084227584(0x40a00000, float:5.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L47
            int r0 = (int) r4
            boolean r0 = r1.LJIILIIL(r0)
            if (r0 != 0) goto L47
            android.view.VelocityTracker r0 = r6.f
            if (r0 != 0) goto L8b
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.f = r0
        L8b:
            r1 = 1
            goto L48
        L8d:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L9f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto Lab
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L9f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto Lab
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L9f
            return r5
        L9f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.lon.lan.v.HorizontalSwipeContainer"
            java.lang.String r0 = "com_ss_android_ugc_aweme_longervideo_landscape_view_HorizontalSwipeContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lab:
            return r5
        Lac:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.view.HorizontalSwipeContainer.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            X.0O9A r0 = r6.c
            if (r0 != 0) goto L14
            boolean r0 = super.onTouchEvent(r7)
        L8:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Lb2
            boolean r5 = r0.booleanValue()
            goto L93
        L14:
            android.view.VelocityTracker r0 = r6.f
            if (r0 == 0) goto L1b
            r0.addMovement(r7)
        L1b:
            r3 = 0
            if (r7 == 0) goto L3e
            int r0 = r7.getAction()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r2 = 1
            if (r4 == 0) goto L3e
            int r1 = r4.intValue()
            r0 = 2
            if (r1 != r0) goto L40
            X.0O9A r2 = r6.c
            if (r2 == 0) goto L3e
            float r1 = r7.getRawX()
            float r0 = r6.d
            float r1 = r1 - r0
            r2.LJ(r1)
        L3e:
            r0 = 1
            goto L8
        L40:
            int r1 = r4.intValue()
            r0 = 3
            if (r1 == r0) goto L4d
            int r0 = r4.intValue()
            if (r0 != r2) goto L3e
        L4d:
            android.view.VelocityTracker r2 = r6.f
            r0 = 0
            if (r2 == 0) goto L84
            int r1 = r7.getPointerId(r0)
            r0 = 1000(0x3e8, float:1.401E-42)
            r2.computeCurrentVelocity(r0)
            float r0 = r2.getXVelocity(r1)
            float r1 = java.lang.Math.abs(r0)
            r0 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L84
            X.0O9A r0 = r6.c
            if (r0 == 0) goto L73
            r7.getRawX()
            r0.onFling()
        L73:
            android.view.VelocityTracker r0 = r6.f
            if (r0 == 0) goto L7a
            r0.clear()
        L7a:
            android.view.VelocityTracker r0 = r6.f
            if (r0 == 0) goto L81
            r0.recycle()
        L81:
            r6.f = r3
            goto L3e
        L84:
            X.0O9A r2 = r6.c
            if (r2 == 0) goto L73
            float r1 = r7.getRawX()
            float r0 = r6.d
            float r1 = r1 - r0
            r2.LIZ(r1)
            goto L73
        L93:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La5
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lb1
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La5
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lb1
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> La5
            return r5
        La5:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.lon.lan.v.HorizontalSwipeContainer"
            java.lang.String r0 = "com_ss_android_ugc_aweme_longervideo_landscape_view_HorizontalSwipeContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lb1:
            return r5
        Lb2:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.view.HorizontalSwipeContainer.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0O9B] */
    public HorizontalSwipeContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C0O9C() { // from class: X.0O9B
            @Override // X.C0O9C
            public final boolean LJIILIIL(int i) {
                return false;
            }
        };
    }
}
