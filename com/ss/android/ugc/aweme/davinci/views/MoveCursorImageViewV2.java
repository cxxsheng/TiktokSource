package com.ss.android.ugc.aweme.davinci.views;

import X.C0SW1;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MoveCursorImageViewV2 extends AppCompatImageView {
    public float a;
    public Function2<? super Float, ? super Float, Unit> b;
    public Function1<? super Float, Unit> c;
    public Function1<? super Float, Unit> d;
    public boolean e;
    public float f;
    public float g;
    public final boolean h;
    public final int[] i;
    public final float[] j;
    public final Paint k;
    public final Paint l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f9304m;

    public final Function1<Float, Unit> getOnMoveDownListener() {
        return this.d;
    }

    public final Function2<Float, Float, Unit> getOnMoveListener() {
        return this.b;
    }

    public final Function1<Float, Unit> getOnMoveUpListener() {
        return this.c;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setOnMoveDownListener(Function1<? super Float, Unit> function1) {
        this.d = function1;
    }

    public final void setOnMoveListener(Function2<? super Float, ? super Float, Unit> function2) {
        this.b = function2;
    }

    public final void setOnMoveUpListener(Function1<? super Float, Unit> function1) {
        this.c = function1;
    }

    public final void setTouchAble(boolean z) {
        this.e = z;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.h) {
            RectF rectF = new RectF(new Rect(0, 0, getWidth(), getHeight()));
            this.f9304m.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, this.i, this.j, Shader.TileMode.MIRROR));
            canvas.drawRect(rectF, this.f9304m);
        }
        float width = getWidth() / 2.0f;
        this.k.getStrokeWidth();
        float strokeWidth = this.l.getStrokeWidth() / 2;
        canvas.drawLine(width, strokeWidth, width, getHeight() - strokeWidth, this.l);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Integer numValueOf;
        if (!this.e) {
            z = false;
        } else {
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                if (numValueOf.intValue() == 0) {
                    this.f = motionEvent.getRawX();
                    this.a = motionEvent.getX();
                    this.g = motionEvent.getRawX();
                    Function1<? super Float, Unit> function1 = this.d;
                    if (function1 != null) {
                        function1.invoke(Float.valueOf(this.a));
                    }
                } else if (numValueOf.intValue() == 2) {
                    Function2<? super Float, ? super Float, Unit> function2 = this.b;
                    if (function2 != null) {
                        function2.invoke(Float.valueOf(motionEvent.getRawX() - this.g), Float.valueOf(motionEvent.getRawX()));
                    }
                    this.g = motionEvent.getRawX();
                } else if (numValueOf.intValue() == 1) {
                    float rawX = motionEvent.getRawX();
                    Function1<? super Float, Unit> function12 = this.c;
                    if (function12 != null) {
                        function12.invoke(Float.valueOf(rawX - this.f));
                    }
                }
            }
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dav.vie3.MoveCursorImageViewV2", "com_ss_android_ugc_aweme_davinci_views_MoveCursorImageViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MoveCursorImageViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoveCursorImageViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = true;
        this.h = true;
        this.i = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000")};
        this.j = new float[]{0.0f, 0.5f, 1.0f};
        Paint paint = new Paint();
        this.k = paint;
        Paint paint2 = new Paint();
        this.l = paint2;
        Paint paint3 = new Paint();
        this.f9304m = paint3;
        paint.setStrokeWidth(C0SW1.LIZ(40.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        paint2.setStrokeWidth(C0SW1.LIZ(2.0f));
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-1);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setAntiAlias(true);
    }
}
