package com.bytedance.ug.sdk.luckydog.window.notification;

import X.InterfaceC1218060hh3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* loaded from: classes20.dex */
public class PushWindowScrollView extends FrameLayout {
    public InterfaceC1218060hh3 a;
    public int b;
    public VelocityTracker c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public int i;
    public boolean j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f8141m;

    public void setOnScrollListener(InterfaceC1218060hh3 interfaceC1218060hh3) {
        this.a = interfaceC1218060hh3;
    }

    public final void LIZ(MotionEvent motionEvent) {
        int i = this.i;
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex == -1) {
            this.i = -1;
        }
        if (i != -1 && iFindPointerIndex != -1) {
            float x = motionEvent.getX(iFindPointerIndex);
            float fAbs = Math.abs(x - this.f);
            float y = motionEvent.getY(iFindPointerIndex);
            float fAbs2 = Math.abs(y - this.g);
            float f = this.b;
            if (fAbs2 > f && fAbs2 > fAbs) {
                this.l = true;
                this.f = x;
                this.g = y;
            } else {
                if (fAbs <= f) {
                    return;
                }
                this.j = true;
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
            boolean r0 = r6.j
            if (r0 != 0) goto L6c
            r1 = r1 & 255(0xff, float:3.57E-43)
            if (r1 == 0) goto L4d
            r0 = 2
            if (r1 != r0) goto L2d
            int r0 = r6.i
            int r1 = r7.findPointerIndex(r0)
            if (r1 != r3) goto L23
            r6.i = r3
        L23:
            int r0 = r6.i
            if (r0 == r3) goto L2d
            r7.getY(r1)
            r6.LIZ(r7)
        L2d:
            boolean r0 = r6.l
            if (r0 != 0) goto L40
            android.view.VelocityTracker r0 = r6.c
            if (r0 != 0) goto L3b
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.c = r0
        L3b:
            android.view.VelocityTracker r0 = r6.c
            r0.addMovement(r7)
        L40:
            boolean r2 = r6.l
        L42:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L9c
            boolean r5 = r0.booleanValue()
            goto L7d
        L4d:
            int r1 = r7.getActionIndex()
            int r0 = r7.getPointerId(r1)
            r6.i = r0
            if (r0 == r3) goto L2d
            float r0 = r7.getX(r1)
            r6.f = r0
            float r0 = r7.getY(r1)
            r6.g = r0
            r6.h = r0
            r6.l = r2
            r6.j = r2
            goto L2d
        L6c:
            r6.l = r2
            r6.j = r2
            r6.i = r3
            android.view.VelocityTracker r0 = r6.c
            if (r0 == 0) goto L42
            r0.recycle()
            r0 = 0
            r6.c = r0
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
            java.lang.String r1 = "c.b.ug.sd.luc.wi.no.PushWindowScrollView"
            java.lang.String r0 = "com_bytedance_ug_sdk_luckydog_window_notification_PushWindowScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L9b:
            return r5
        L9c:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.window.notification.PushWindowScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0127  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.window.notification.PushWindowScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public PushWindowScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = -1;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.b = viewConfiguration.getScaledTouchSlop();
        this.d = viewConfiguration.getScaledMinimumFlingVelocity();
        this.e = viewConfiguration.getScaledMaximumFlingVelocity();
        this.k = (int) (getContext().getResources().getDisplayMetrics().density * 25.0f);
    }
}
