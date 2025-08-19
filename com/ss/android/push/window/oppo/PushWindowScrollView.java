package com.ss.android.push.window.oppo;

import X.InterfaceC1670106Zc;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* loaded from: classes34.dex */
public class PushWindowScrollView extends FrameLayout {
    public int a;
    public VelocityTracker b;
    public int c;
    public float d;
    public float e;
    public float f;
    public int g;
    public boolean h;
    public int i;
    public boolean j;
    public int k;

    public void setOnScrollListener(InterfaceC1670106Zc interfaceC1670106Zc) {
    }

    public final void LIZ(MotionEvent motionEvent) {
        int i = this.g;
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex == -1) {
            this.g = -1;
        }
        if (i != -1 && iFindPointerIndex != -1) {
            float x = motionEvent.getX(iFindPointerIndex);
            float fAbs = Math.abs(x - this.d);
            float y = motionEvent.getY(iFindPointerIndex);
            float fAbs2 = Math.abs(y - this.e);
            float f = this.a;
            if (fAbs2 > f && fAbs2 > fAbs) {
                this.j = true;
                this.d = x;
                this.e = y;
            } else {
                if (fAbs <= f) {
                    return;
                }
                this.h = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r1 = r7.getAction()
            r3 = -1
            r0 = 3
            r2 = 0
            if (r1 == r0) goto L6c
            r0 = 1
            if (r1 == r0) goto L6c
            if (r1 == 0) goto L4d
            boolean r0 = r6.h
            if (r0 != 0) goto L6c
            r1 = r1 & 255(0xff, float:3.57E-43)
            if (r1 == 0) goto L4d
            r0 = 2
            if (r1 != r0) goto L2d
            int r0 = r6.g
            int r1 = r7.findPointerIndex(r0)
            if (r1 != r3) goto L23
            r6.g = r3
        L23:
            int r0 = r6.g
            if (r0 == r3) goto L2d
            r7.getY(r1)
            r6.LIZ(r7)
        L2d:
            boolean r0 = r6.j
            if (r0 != 0) goto L40
            android.view.VelocityTracker r0 = r6.b
            if (r0 != 0) goto L3b
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.b = r0
        L3b:
            android.view.VelocityTracker r0 = r6.b
            r0.addMovement(r7)
        L40:
            boolean r2 = r6.j
        L42:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L9c
            boolean r5 = r0.booleanValue()
            goto L7d
        L4d:
            int r1 = r7.getActionIndex()
            int r0 = r7.getPointerId(r1)
            r6.g = r0
            if (r0 == r3) goto L2d
            float r0 = r7.getX(r1)
            r6.d = r0
            float r0 = r7.getY(r1)
            r6.e = r0
            r6.f = r0
            r6.j = r2
            r6.h = r2
            goto L2d
        L6c:
            r6.j = r2
            r6.h = r2
            r6.g = r3
            android.view.VelocityTracker r0 = r6.b
            if (r0 == 0) goto L42
            r0.recycle()
            r0 = 0
            r6.b = r0
            goto L42
        L7d:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L8f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L8f
            if (r0 == 0) goto L9b
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L8f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8f
            if (r0 == 0) goto L9b
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L8f
            return r5
        L8f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.pus.wi.opp.PushWindowScrollView"
            java.lang.String r0 = "com_ss_android_push_window_oppo_PushWindowScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L9b:
            return r5
        L9c:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.push.window.oppo.PushWindowScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.push.window.oppo.PushWindowScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public PushWindowScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = -1;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.a = viewConfiguration.getScaledTouchSlop();
        viewConfiguration.getScaledMinimumFlingVelocity();
        this.c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.i = (int) (getContext().getResources().getDisplayMetrics().density * 25.0f);
    }
}
