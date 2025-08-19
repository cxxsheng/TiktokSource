package com.ixigua.commonui.view.pullrefresh;

import X.C0XNL;
import X.C1009903qQ;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ixigua.commonui.view.pullrefresh.FeedFlashMaskView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class FeedFlashMaskView extends View {
    public ValueAnimator a;
    public int b;
    public Paint c;
    public C1009903qQ d;
    public float e;
    public boolean f;
    public RectF g;
    public final int[] h;

    public final void LIZJ() {
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.a.cancel();
        }
    }

    public Shader LIZ() {
        return new LinearGradient(this.b, 0.0f, r1 + getWidth(), getHeight(), this.h, (float[]) null, Shader.TileMode.MIRROR);
    }

    public final void LIZIZ() {
        if (getShiningAnimator() != null) {
            this.a.removeAllUpdateListeners();
            this.a.addUpdateListener(this.d);
            this.a.start();
        }
    }

    public Paint getPaint() {
        Paint paint = new Paint();
        if (this.f) {
            paint.setAlpha(128);
        }
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        return paint;
    }

    private Animator getShiningAnimator() {
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.a = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1300L);
        this.a.setFloatValues(new float[0]);
        this.a.setRepeatCount(-1);
        this.a.setRepeatMode(1);
        this.a.addUpdateListener(this.d);
        return this.a;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            LIZJ();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.c.setShader(LIZ());
        this.g.set(0.0f, 0.0f, getWidth(), getHeight());
        RectF rectF = this.g;
        float f = this.e;
        canvas.drawRoundRect(rectF, f, f, this.c);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.03qQ] */
    public FeedFlashMaskView(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        this.f = true;
        this.h = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060910), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060911)};
        if (attributeSet != null && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04062e, R.attr.__res_0x7f04093b})) != null) {
            this.e = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            this.f = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.c = getPaint();
        this.d = new ValueAnimator.AnimatorUpdateListener(this) { // from class: X.03qQ
            public int a;
            public long b;
            public final WeakReference<FeedFlashMaskView> c;

            {
                this.c = new WeakReference<>(this);
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FeedFlashMaskView feedFlashMaskView;
                if (System.currentTimeMillis() - this.b >= 0 && (feedFlashMaskView = this.c.get()) != null) {
                    this.b = System.currentTimeMillis();
                    if (this.a == 0) {
                        int height = feedFlashMaskView.getHeight();
                        int width = feedFlashMaskView.getWidth();
                        if (width != 0) {
                            this.a = (width + ((height * height) / width)) * 2;
                        }
                    }
                    feedFlashMaskView.b = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.a);
                    feedFlashMaskView.invalidate();
                }
            }
        };
        this.g = new RectF();
    }
}
