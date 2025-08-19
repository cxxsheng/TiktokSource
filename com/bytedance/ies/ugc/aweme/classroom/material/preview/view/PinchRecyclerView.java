package com.bytedance.ies.ugc.aweme.classroom.material.preview.view;

import X.C0XNL;
import X.C844080Wx9;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.material.preview.view.PinchRecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PinchRecyclerView extends RecyclerView {
    public int a;
    public final ScaleGestureDetector b;
    public final GestureDetector c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;

    public final void LJIJJLI() {
        float f = this.k;
        float f2 = this.d;
        float f3 = this.g;
        float f4 = ((((f * f2) * f3) / f) - f3) / f2;
        float f5 = 1;
        float f6 = ((f - f3) - ((f * f2) * (f5 - (f3 / f)))) / f2;
        float f7 = this.e;
        if (f7 > f4) {
            this.e = f4;
        } else if (f7 < f6) {
            this.e = f6;
        }
        float f8 = this.l;
        float f9 = this.h;
        float f10 = ((((f8 * f2) * f9) / f8) - f9) / f2;
        float f11 = ((f8 - f9) - ((f8 * f2) * (f5 - (f9 / f8)))) / f2;
        float f12 = this.f;
        if (f12 > f10) {
            this.f = f10;
        } else {
            if (f12 >= f11) {
                return;
            }
            this.f = f11;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        try {
            super.onDraw(canvas);
            canvas.save();
            float f = this.d;
            canvas.scale(f, f, this.g, this.h);
            canvas.translate(this.e, this.f);
            canvas.restore();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.mat.pre2.v.pin2", "odra", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        try {
            canvas.save();
            if (this.d == 1.0f) {
                this.e = 0.0f;
                this.f = 0.0f;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.d);
            sb.append(" -> ");
            sb.append(this.g);
            sb.append(" ->");
            sb.append(this.h);
            sb.append(" ->");
            sb.append(this.e);
            sb.append(" ->");
            sb.append(this.f);
            C844080Wx9.LIZ("PinchRecyclerView", StringBuilderCache.release(sb));
            float f = this.d;
            canvas.scale(f, f, this.g, this.h);
            canvas.translate(this.e, this.f);
            super.dispatchDraw(canvas);
            canvas.restore();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.mat.pre2.v.pin2", "dis2dra", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.mat.pre2.v.pin2", "com_bytedance_ies_ugc_aweme_classroom_material_preview_view_PinchRecyclerView__onInterceptTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
            zOnInterceptTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.mat.pre2.v.pin2", "com_bytedance_ies_ugc_aweme_classroom_material_preview_view_PinchRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            super.onTouchEvent(r7)
            android.view.ScaleGestureDetector r0 = r6.b
            if (r0 == 0) goto Lf
            r0.onTouchEvent(r7)
        Lf:
            android.view.GestureDetector r0 = r6.c
            if (r0 == 0) goto L16
            r0.onTouchEvent(r7)
        L16:
            int r4 = r7.getAction()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onTouchEvent -> "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PinchRecyclerView"
            X.C844080Wx9.LIZ(r0, r1)
            r2 = r4 & 255(0xff, float:3.57E-43)
            r5 = 1
            r3 = 0
            if (r2 == 0) goto L94
            if (r2 == r5) goto L90
            r0 = 2
            r1 = 65280(0xff00, float:9.1477E-41)
            if (r2 == r0) goto L68
            r0 = 3
            if (r2 == r0) goto L90
            r0 = 6
            if (r2 != r0) goto L63
            r4 = r4 & r1
            int r2 = r4 >> 8
            int r1 = r7.getPointerId(r2)
            int r0 = r6.a
            if (r1 != r0) goto L63
            if (r2 != 0) goto L51
            r3 = 1
        L51:
            float r0 = r7.getX(r3)
            r6.i = r0
            float r0 = r7.getY(r3)
            r6.j = r0
            int r0 = r7.getPointerId(r3)
            r6.a = r0
        L63:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            if (r0 == 0) goto Lc6
            goto La7
        L68:
            r4 = r4 & r1
            int r0 = r4 >> 8
            float r4 = r7.getX(r0)
            float r3 = r7.getY(r0)
            float r0 = r6.i
            float r2 = r4 - r0
            float r0 = r6.j
            float r1 = r3 - r0
            float r0 = r6.e
            float r0 = r0 + r2
            r6.e = r0
            float r0 = r6.f
            float r0 = r0 + r1
            r6.f = r0
            r6.LJIJJLI()
            r6.i = r4
            r6.j = r3
            r6.invalidate()
            goto L63
        L90:
            r0 = -1
            r6.a = r0
            goto L63
        L94:
            float r1 = r7.getX()
            float r0 = r7.getY()
            r6.i = r1
            r6.j = r0
            int r0 = r7.getPointerId(r3)
            r6.a = r0
            goto L63
        La7:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb9
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb9
            if (r0 == 0) goto Lc5
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb9
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb9
            if (r0 == 0) goto Lc5
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Lb9
            return r5
        Lb9:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.u.aw.cla.mat.pre2.v.pin2"
            java.lang.String r0 = "com_bytedance_ies_ugc_aweme_classroom_material_preview_view_PinchRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lc5:
            return r5
        Lc6:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.material.preview.view.PinchRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PinchRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.k = View.MeasureSpec.getSize(i);
        this.l = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.d = 1.0f;
        this.b = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: X.0X1G
            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                this.a.d *= detector.getScaleFactor();
                PinchRecyclerView pinchRecyclerView = this.a;
                pinchRecyclerView.d = Math.max(1.0f, Math.min(pinchRecyclerView.d, 3.0f));
                this.a.g = detector.getFocusX();
                this.a.h = detector.getFocusY();
                this.a.invalidate();
                return true;
            }
        });
        this.c = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0X1F
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                PinchRecyclerView pinchRecyclerView = this.a;
                float f = 2.0f;
                if (pinchRecyclerView.d >= 2.0f) {
                    f = 1.0f;
                }
                pinchRecyclerView.d = f;
                pinchRecyclerView.g = e.getX();
                this.a.h = e.getY();
                this.a.LJIJJLI();
                this.a.invalidate();
                return true;
            }
        });
    }
}
