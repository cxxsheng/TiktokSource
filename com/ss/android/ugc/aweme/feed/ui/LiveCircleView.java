package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class LiveCircleView extends View {
    public Paint a;
    public float b;
    public Context c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public final int i;
    public int j;
    public Paint k;
    public boolean l;

    public LiveCircleView() {
        throw null;
    }

    public final void LIZIZ() {
        this.a = new Paint();
        this.a.setShader(new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495"), Shader.TileMode.MIRROR));
        this.a.setAntiAlias(true);
        this.a.setDither(true);
        this.a.setStyle(Paint.Style.STROKE);
        Context context = this.c;
        if (context != null) {
            this.a.setStrokeWidth(UIUtils.dip2Px(context, 1.5f));
        }
        this.k = new Paint(this.a);
    }

    public void setStrokeWidth(int i) {
        this.b = i;
    }

    public void setPaintWidth(int i) {
        float f = i;
        this.a.setStrokeWidth(f);
        this.k.setStrokeWidth(f);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.d, this.e, this.f, this.a);
        canvas.drawCircle(this.d, this.e, this.g, this.k);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.LiveCircleView", "com_ss_android_ugc_aweme_feed_ui_LiveCircleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setFraction(float f) {
        float f2 = this.f + (this.j * f);
        float f3 = this.b * (1.0f - f);
        if (Math.abs(f2 - this.g) < 0.5f && Math.abs(this.h - f3) < 0.5f) {
            return;
        }
        this.g = f2;
        this.h = f3;
        this.k.setStrokeWidth(f3);
        postInvalidate();
    }

    public void setFractionWithAlpha(float f) {
        float f2 = (this.f + (this.j * f)) * 1.08f;
        float f3 = this.b * (1.0f - f) * 1.2f;
        if (Math.abs(f2 - this.g) < 0.5f && Math.abs(this.h - f3) < 0.5f) {
            return;
        }
        if (f >= 0.5d) {
            f = Math.abs(f - 1.0f);
        }
        this.g = f2;
        if (this.a == null || this.k == null) {
            LIZIZ();
        }
        this.a.setAlpha((int) (this.i * (f + 0.5d)));
        this.h = f3;
        this.k.setAlpha((int) (this.i * f));
        this.k.setStrokeWidth(f3);
        postInvalidate();
    }

    public LiveCircleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void LIZJ(int i, int i2) {
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, i, i2, Shader.TileMode.MIRROR);
        this.a.setShader(linearGradient);
        this.k.setShader(linearGradient);
    }

    public void LIZ(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04087b, R.attr.__res_0x7f040885});
        this.b = (int) typedArrayObtainStyledAttributes.getDimension(1, UIUtils.dip2Px(context, 1.5f));
        typedArrayObtainStyledAttributes.recycle();
        this.c = context;
        LIZIZ();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d = getMeasuredWidth() / 2;
        this.e = getMeasuredHeight() / 2;
        if (!this.l) {
            this.f = (getMeasuredHeight() / 2) - getPaddingBottom();
        } else {
            this.f = ((getMeasuredHeight() / 2) - getPaddingBottom()) - ((int) this.b);
        }
        this.g = this.f;
        this.j = getPaddingBottom();
    }

    public LiveCircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.i = 255;
        LIZ(context, attributeSet);
    }
}
