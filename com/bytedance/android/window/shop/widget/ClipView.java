package com.bytedance.android.window.shop.widget;

import X.C0XNL;
import X.C357840Dtj;
import X.C612510NtW;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ClipView extends View {
    public final Paint a;
    public final Paint b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;

    public final Paint getPaint() {
        return this.a;
    }

    public final float getRadius() {
        return this.i;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.0O6o] */
    private final Triple<Path, float[], Float> getArcLine() {
        boolean z;
        if (this.e - this.f == this.c) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Path path = new Path();
            path.moveTo(this.d - this.f, this.c);
            path.lineTo(this.d + this.f, this.c);
            float f = this.d;
            float f2 = this.f;
            float f3 = f + f2;
            return new Triple<>(path, new float[]{f - f2, f3}, Float.valueOf(f3));
        }
        Path path2 = new Path();
        path2.moveTo(this.g, this.c);
        final float f4 = this.d;
        final float f5 = this.e;
        final float f6 = this.f;
        ?? r1 = new Object(f4, f5, f6) { // from class: X.0O6o
            public final float LIZ;
            public final float LIZIZ;
            public final float LIZJ;

            public final float[] LIZ(float f7) {
                if (Math.abs(f7 - this.LIZIZ) > this.LIZJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("y: ");
                    sb.append(f7);
                    sb.append(" out of circle");
                    ECExceptionMonitor.ensureNotReachHere(new IllegalArgumentException(StringBuilderCache.release(sb)));
                    float f8 = this.LIZ;
                    return new float[]{f8, f8};
                }
                float fSqrt = (float) Math.sqrt((r1 * r1) - (r2 * r2));
                float f9 = this.LIZ;
                return new float[]{f9 - fSqrt, f9 + fSqrt};
            }

            {
                this.LIZ = f4;
                this.LIZIZ = f5;
                this.LIZJ = f6;
            }
        };
        float[] fArrLIZ = r1.LIZ(this.c);
        float[] fArrLIZ2 = r1.LIZ(this.h);
        float f7 = fArrLIZ[0];
        float f8 = this.c;
        float f9 = -1;
        float f10 = f9 / ((f5 - f8) / (f4 - f7));
        float f11 = fArrLIZ[1];
        float f12 = f9 / ((f5 - f8) / (f4 - f11));
        path2.moveTo(this.g, f8);
        float f13 = this.c;
        path2.quadTo((f13 - (f8 - (f7 * f10))) / f10, f13, fArrLIZ2[0], this.h);
        PointF pointF = new PointF(fArrLIZ2[0], this.h);
        float fAtan = (float) ((((float) Math.atan((pointF.y - f5) / (pointF.x - f4))) / 6.283185307179586d) * 360);
        path2.addArc(new RectF(f4 - f6, f5 - f6, f4 + f6, f5 + f6), 180 + fAtan, (90 - fAtan) * 2);
        float f14 = (f4 - this.g) + f4;
        path2.moveTo(f14, this.c);
        float f15 = this.c;
        path2.quadTo((f15 - (f8 - (f11 * f12))) / f12, f15, fArrLIZ2[1], this.h);
        return new Triple<>(path2, fArrLIZ2, Float.valueOf(f14));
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.ClipView", "com_bytedance_android_window_shop_widget_ClipView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Triple<Path, float[], Float> arcLine = getArcLine();
        Path first = arcLine.getFirst();
        float[] second = arcLine.getSecond();
        float fFloatValue = arcLine.getThird().floatValue();
        Path path = new Path();
        path.moveTo(this.g, this.c);
        path.lineTo(second[0], this.h);
        path.lineTo(second[0], this.c);
        path.lineTo(this.g, this.c);
        Path path2 = new Path();
        path2.moveTo(fFloatValue, this.c);
        path2.lineTo(second[1], this.h);
        path2.lineTo(second[1], this.c);
        path2.lineTo(fFloatValue, this.c);
        Path path3 = new Path();
        path3.moveTo(second[0], this.h);
        path3.lineTo(second[1], this.h);
        path3.lineTo(second[1], this.c);
        path3.lineTo(second[0], this.c);
        path3.lineTo(second[0], this.h);
        Path path4 = new Path();
        path4.addPath(first);
        path4.addPath(path);
        path4.addPath(path2);
        path4.addPath(path3);
        canvas.drawPath(path4, this.b);
        canvas.drawPath(first, this.a);
        float width = getWidth();
        float height = getHeight();
        float f = this.c;
        Path path5 = new Path();
        path5.moveTo(this.i, f);
        float f2 = 2;
        float f3 = this.i * f2;
        path5.arcTo(new RectF(0.0f, f, f3, f3 + f), 270.0f, -90.0f, true);
        path5.lineTo(0.0f, height - this.i);
        float f4 = this.i * f2;
        path5.arcTo(new RectF(0.0f, height - f4, f4, height), 180.0f, -90.0f, true);
        path5.lineTo(width - this.i, height);
        float f5 = this.i * f2;
        path5.arcTo(new RectF(width - f5, height - f5, width, height), 90.0f, -90.0f, true);
        path5.lineTo(width, this.i + f);
        float f6 = this.i * f2;
        path5.arcTo(new RectF(width - f6, f, width, f6 + f), 0.0f, -90.0f, true);
        path5.lineTo(this.i, f);
        canvas.drawPath(path5, this.a);
        float f7 = this.i;
        Paint paint = this.b;
        int i = C612510NtW.LIZ;
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.drawRoundRect(0.0f, f, width, height, f7, f7, paint);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(context.getResources().getDimension(R.dimen.__res_0x7f0701c2));
        this.a = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint2.setColor(-1);
        this.b = paint2;
        float fLIZIZ = C357840Dtj.LIZIZ(18);
        this.c = fLIZIZ;
        float fLIZIZ2 = C357840Dtj.LIZIZ(53);
        this.d = fLIZIZ2;
        float fLIZIZ3 = C357840Dtj.LIZIZ(38);
        this.e = fLIZIZ3;
        float fLIZIZ4 = C357840Dtj.LIZIZ(38);
        this.f = fLIZIZ4;
        this.g = fLIZIZ2 - fLIZIZ4;
        this.h = fLIZIZ - ((fLIZIZ - (fLIZIZ3 - fLIZIZ4)) * 0.25f);
        this.i = C357840Dtj.LIZIZ(12);
    }
}
