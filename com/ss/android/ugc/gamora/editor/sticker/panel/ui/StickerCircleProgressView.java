package com.ss.android.ugc.gamora.editor.sticker.panel.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StickerCircleProgressView extends View {
    public Paint a;
    public Paint b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public float i;
    public final RectF j;

    public final int getHeight$tools_creative_camera_edit_release() {
        return this.d;
    }

    public final int getWidth$tools_creative_camera_edit_release() {
        return this.c;
    }

    public final void setCircleRadius(float f) {
        this.i = f;
    }

    public final void setHeight$tools_creative_camera_edit_release(int i) {
        this.d = i;
    }

    public final void setMaxProgress(int i) {
        this.f = i;
    }

    public final void setStartAngle(int i) {
        this.g = i;
    }

    public final void setWidth$tools_creative_camera_edit_release(int i) {
        this.c = i;
    }

    public final void setProgress(int i) {
        this.e = i;
        invalidate();
    }

    public final void setBgCircleColor(int i) {
        Paint paint = this.a;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint = null;
        }
        paint.setColor(i);
    }

    public final void setCircleWidth(int i) {
        Paint paint = this.b;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint = null;
        }
        paint.setStrokeWidth(i);
    }

    public final void setProgressColor(int i) {
        Paint paint = this.b;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint = null;
        }
        paint.setColor(i);
    }

    public final void setBgCircleWidth(int i) {
        this.h = i / 2;
        Paint paint = this.a;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint = null;
        }
        paint.setStrokeWidth(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.pa.ui.StickerCircleProgressView", "com_ss_android_ugc_gamora_editor_sticker_panel_ui_StickerCircleProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.i;
        if (f > 0.0f) {
            RectF rectF = this.j;
            int i = this.c;
            rectF.set((i / 2) - f, (this.d / 2) - f, (i / 2) + f, (i / 2) + f);
        } else {
            RectF rectF2 = this.j;
            int i2 = this.h;
            rectF2.set(i2, i2, this.c - i2, this.d - i2);
        }
        RectF rectF3 = this.j;
        float f2 = this.g - 90;
        Paint paint = this.a;
        Paint paint2 = null;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint = null;
        }
        canvas.drawArc(rectF3, f2, 360.0f, false, paint);
        RectF rectF4 = this.j;
        float f3 = this.g - 90;
        float f4 = ((this.e * 1.0f) / this.f) * 360;
        Paint paint3 = this.b;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
        } else {
            paint2 = paint3;
        }
        canvas.drawArc(rectF4, f3, f4, false, paint2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = View.MeasureSpec.getSize(i);
        this.d = View.MeasureSpec.getSize(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerCircleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = 100;
        this.i = UIUtils.dip2Px(context, 7.0f);
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.a;
        Paint paint3 = null;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint2 = null;
        }
        paint2.setStrokeCap(Paint.Cap.BUTT);
        Paint paint4 = this.a;
        if (paint4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint4 = null;
        }
        paint4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF"));
        Paint paint5 = this.a;
        if (paint5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint5 = null;
        }
        paint5.setStyle(Paint.Style.STROKE);
        Paint paint6 = this.a;
        if (paint6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint6 = null;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        paint6.setStrokeWidth(UIUtils.dip2Px(context2, 2.0f));
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.h = (int) UIUtils.dip2Px(context3, 0.5f);
        Paint paint7 = new Paint();
        this.b = paint7;
        paint7.setAntiAlias(true);
        Paint paint8 = this.b;
        if (paint8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint8 = null;
        }
        paint8.setStyle(Paint.Style.STROKE);
        Paint paint9 = this.b;
        if (paint9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint9 = null;
        }
        paint9.setStrokeCap(Paint.Cap.BUTT);
        Paint paint10 = this.b;
        if (paint10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint10 = null;
        }
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        paint10.setStrokeWidth(UIUtils.dip2Px(context4, 2.0f));
        Paint paint11 = this.b;
        if (paint11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
        } else {
            paint3 = paint11;
        }
        paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        this.j = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
