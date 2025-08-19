package com.bytedance.android.window.shop.innerflow.holder.element.barrage;

import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;
import defpackage.v2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BarrageBackgroundView extends View {
    public final ConcurrentHashMap<Integer, LinearGradient> a;
    public final ConcurrentHashMap<Integer, Path> b;
    public final ConcurrentHashMap<Integer, LinearGradient> c;
    public final ConcurrentHashMap<Integer, Path> d;
    public final Paint e;
    public final float f;
    public final float g;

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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.inn5.hol.el.bar.BarrageBackgroundView", "com_bytedance_android_window_shop_innerflow_holder_element_barrage_BarrageBackgroundView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.e.setColor(2147483392);
        Paint paint = this.e;
        int width = getWidth();
        int height = getHeight();
        LinearGradient linearGradient = this.a.get(Integer.valueOf(width));
        if (linearGradient == null) {
            linearGradient = new LinearGradient(0.0f, 0.0f, width, height, -2143620353, -2143620353, Shader.TileMode.CLAMP);
            this.a.put(Integer.valueOf(width), linearGradient);
        }
        paint.setShader(linearGradient);
        int width2 = getWidth();
        int height2 = getHeight();
        Path path = this.b.get(Integer.valueOf(width2));
        if (path == null) {
            float f = width2;
            float f2 = height2;
            float f3 = f2 / 2;
            RectF rectF = new RectF(0.0f, 0.0f, f2, f2);
            RectF rectF2 = new RectF(f - f2, 0.0f, f, f2);
            RectF rectF3 = new RectF(this.f, this.g, f2, f2);
            RectF rectF4 = new RectF(f - (f2 - this.g), this.f, f, f2);
            path = new Path();
            path.moveTo(f3, f2);
            path.arcTo(rectF, 90.0f, 180.0f);
            path.lineTo(f - f3, 0.0f);
            path.arcTo(rectF2, 270.0f, 180.0f);
            path.arcTo(rectF4, 90.0f, -180.0f);
            path.lineTo(rectF3.centerX(), rectF3.top);
            path.arcTo(rectF3, 270.0f, -180.0f);
            path.lineTo(f3, f2);
            this.b.put(Integer.valueOf(width2), path);
        }
        canvas.drawPath(path, this.e);
        this.e.setColor(2147418112);
        Paint paint2 = this.e;
        int width3 = getWidth();
        int height3 = getHeight();
        LinearGradient linearGradient2 = this.c.get(Integer.valueOf(width3));
        if (linearGradient2 == null) {
            linearGradient2 = new LinearGradient(0.0f, 0.0f, width3 - this.g, height3 - this.f, Integer.MIN_VALUE, TaskScheduleExperiment.MASK_HIGH_THREAD_SIZE, Shader.TileMode.CLAMP);
            this.c.put(Integer.valueOf(width3), linearGradient2);
        }
        paint2.setShader(linearGradient2);
        int width4 = getWidth();
        int height4 = getHeight();
        Path path2 = this.d.get(Integer.valueOf(width4));
        if (path2 == null) {
            float f4 = width4;
            float f5 = height4;
            float f6 = f5 / 2;
            RectF rectF5 = new RectF(this.f, this.g, f5, f5);
            RectF rectF6 = new RectF(f4 - (f5 - this.g), this.f, f4, f5);
            path2 = new Path();
            path2.moveTo(f6, f5);
            path2.arcTo(rectF5, 90.0f, 180.0f);
            path2.lineTo(f4 - f6, this.f);
            path2.arcTo(rectF6, 270.0f, 180.0f);
            path2.close();
            this.d.put(Integer.valueOf(width4), path2);
        }
        canvas.drawPath(path2, this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarrageBackgroundView(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = new ConcurrentHashMap<>();
        this.b = new ConcurrentHashMap<>();
        this.c = new ConcurrentHashMap<>();
        this.d = new ConcurrentHashMap<>();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.e = paint;
        this.f = C357840Dtj.LIZIZ(2);
        this.g = C357840Dtj.LIZIZ(2);
    }
}
