package com.ss.ugc.android.editor.base.view;

import X.AbstractC726330SUi;
import X.C0SU7;
import X.C0SW2;
import X.C0XNL;
import Y.AUListenerS202S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.android.editor.base.theme.resource.Position;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class CircleSeekBar extends View {
    public static final int K = C0SW2.LIZ(2.5f);
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public final boolean F;
    public AbstractC726330SUi G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f14130J;
    public int a;
    public Animator b;
    public int c;
    public Position d;
    public final int e;
    public final boolean f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f14131m;
    public final float n;
    public final int o;
    public final Rect p;
    public final int q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f14132t;
    public float u;
    public float v;
    public int w;
    public boolean x;
    public int y;
    public final float z;

    public final int getCurrPosition() {
        return this.y;
    }

    public final int getDefaultPosition() {
        return this.w;
    }

    public final boolean getDrawDefaultPoint() {
        return this.x;
    }

    public final boolean getEnableSliding() {
        return this.B;
    }

    public final float getHandleCenterRelativeY() {
        return this.f14132t;
    }

    public final int getMax() {
        return this.H;
    }

    public final int getMaxValue() {
        return this.H;
    }

    public final int getMinValue() {
        return this.I;
    }

    public final float getHandleRadius() {
        return this.z + this.n;
    }

    public final int getCustomTouchAllowance() {
        return Math.max(this.f14130J, K);
    }

    private final Interpolator getEaseOut() {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.54f, 0.0f, 0.94f, 0.74f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        return interpolatorCreate;
    }

    public final float LIZ() {
        this.r = getPaddingLeft() + this.v + this.n;
        float measuredWidth = ((getMeasuredWidth() - getPaddingRight()) - this.v) - this.n;
        this.s = measuredWidth;
        float f = this.r;
        int i = this.H;
        int i2 = this.I;
        return (((this.y - i2) / (i - i2)) * (measuredWidth - f)) + f;
    }

    private final void setMaxValue(int i) {
        this.H = i;
    }

    private final void setMinValue(int i) {
        this.I = i;
    }

    public final void setCustomTouchAllowance(int i) {
        this.f14130J = i;
    }

    public final void setDefaultPosition(int i) {
        this.w = i;
    }

    public final void setDrawDefaultPoint(boolean z) {
        this.x = z;
    }

    public final void setEnableSliding(boolean z) {
        this.B = z;
    }

    public final void setOnSliderChangeListener(AbstractC726330SUi abstractC726330SUi) {
        this.G = abstractC726330SUi;
    }

    public final void setDrawColorProgress(boolean z) {
        this.C = z;
        invalidate();
    }

    public final void setDrawProgressText(boolean z) {
        this.E = z;
        invalidate();
    }

    public final void setProcessLineColor(int i) {
        this.c = i;
        postInvalidate();
    }

    public final void setCurrPosition(int i) {
        if (this.y != i) {
            this.y = Math.max(Math.min(i, this.H), this.I);
            invalidate();
        }
    }

    public final void setProcessTextPosition(Position position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.d = position;
        if (position == Position.DOWN) {
            this.a = C0SW2.LIZ(10.5f);
        }
        postInvalidate();
    }

    public final int LIZIZ(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float f = this.r;
        if (x <= this.s && f <= x) {
            return (int) Math.ceil(((x - f) / this.u) + this.I);
        }
        if (x < f) {
            return this.I;
        }
        return this.H;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x018e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r14) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.base.view.CircleSeekBar.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (motionEvent != null && this.f14131m) {
            motionEvent.getAction();
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                            if (this.A) {
                                this.A = false;
                                AbstractC726330SUi abstractC726330SUi = this.G;
                                if (abstractC726330SUi != null) {
                                    abstractC726330SUi.LIZJ(this.y);
                                }
                            }
                        }
                    } else if (this.A) {
                        int iLIZIZ = LIZIZ(motionEvent);
                        if (this.y != iLIZIZ) {
                            setCurrPosition(iLIZIZ);
                            AbstractC726330SUi abstractC726330SUi2 = this.G;
                            if (abstractC726330SUi2 != null) {
                                abstractC726330SUi2.LIZIZ(this.y);
                            }
                        }
                        AbstractC726330SUi abstractC726330SUi3 = this.G;
                        if (abstractC726330SUi3 != null) {
                            abstractC726330SUi3.LIZLLL(LIZ(), 2, iLIZIZ);
                        }
                    }
                } else {
                    if (this.A) {
                        this.A = false;
                        int iLIZIZ2 = LIZIZ(motionEvent);
                        if (this.y != iLIZIZ2) {
                            setCurrPosition(iLIZIZ2);
                        }
                        if (this.F) {
                            int i = this.y;
                            int i2 = this.I;
                            int i3 = this.H;
                            float f = (i - i2) / (i3 - i2);
                            if (f < 0.05f) {
                                setCurrPosition(i2);
                            } else if (f > 0.95f) {
                                setCurrPosition(i3);
                            }
                        }
                        AbstractC726330SUi abstractC726330SUi4 = this.G;
                        if (abstractC726330SUi4 != null) {
                            abstractC726330SUi4.LIZJ(this.y);
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS202S0100000_17(this, 17));
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0SUh
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                this.a.invalidate();
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                this.a.invalidate();
                            }
                        });
                        valueAnimatorOfFloat.setInterpolator(getEaseOut());
                        valueAnimatorOfFloat.setDuration(2000L);
                        valueAnimatorOfFloat.start();
                        this.b = valueAnimatorOfFloat;
                    }
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            } else if (this.B) {
                float y = motionEvent.getY();
                this.f14132t = getMeasuredHeight() / 2.0f;
                float customTouchAllowance = this.z + getCustomTouchAllowance();
                float f2 = this.f14132t;
                float f3 = f2 - customTouchAllowance;
                if (y <= f2 + customTouchAllowance && f3 <= y) {
                    Animator animator = this.b;
                    if (animator != null) {
                        animator.cancel();
                    }
                    int iLIZIZ3 = LIZIZ(motionEvent);
                    if (this.y != iLIZIZ3) {
                        setCurrPosition(iLIZIZ3);
                        AbstractC726330SUi abstractC726330SUi5 = this.G;
                        if (abstractC726330SUi5 != null) {
                            abstractC726330SUi5.LIZIZ(this.y);
                        }
                    }
                    AbstractC726330SUi abstractC726330SUi6 = this.G;
                    if (abstractC726330SUi6 != null) {
                        abstractC726330SUi6.LIZLLL(LIZ(), 0, iLIZIZ3);
                    }
                    this.A = true;
                    this.D = true;
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else {
                C0SU7.LIZJ("当前片段不可调整");
                z = true;
            }
            invalidate();
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.v.CircleSeekBar", "com_ss_ugc_android_editor_base_view_CircleSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(int i, int i2) {
        setMinValue(i);
        setMaxValue(i2);
        setCurrPosition(Math.min(i2, this.y));
        setCurrPosition(Math.max(i, this.y));
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r10, int r11) {
        /*
            r9 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r10)
            r8 = 0
            r3 = 1073741824(0x40000000, float:2.0)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r2) goto L76
            if (r0 == 0) goto L68
            if (r0 == r3) goto L76
            r5 = 0
        L10:
            int r4 = android.view.View.MeasureSpec.getSize(r11)
            int r0 = r9.I
            java.lang.String r7 = java.lang.String.valueOf(r0)
            android.graphics.Paint r6 = r9.i
            int r1 = r7.length()
            android.graphics.Rect r0 = r9.p
            r6.getTextBounds(r7, r8, r1, r0)
            android.graphics.Rect r0 = r9.p
            int r0 = r0.height()
            float r1 = r9.z
            float r0 = (float) r0
            float r1 = r1 + r0
            int r0 = r9.a
            float r0 = (float) r0
            float r1 = r1 + r0
            r0 = 2
            float r0 = (float) r0
            float r1 = r1 * r0
            int r1 = (int) r1
            int r0 = r9.getPaddingTop()
            int r1 = r1 + r0
            int r0 = r9.getPaddingBottom()
            int r1 = r1 + r0
            int r0 = android.view.View.MeasureSpec.getMode(r11)
            if (r0 == r2) goto L63
            if (r0 == r3) goto L4a
            r4 = r1
        L4a:
            r9.setMeasuredDimension(r5, r4)
            boolean r0 = r9.F
            if (r0 == 0) goto L55
            r0 = 0
        L52:
            r9.v = r0
            return
        L55:
            float r1 = r9.z
            r0 = 1092616192(0x41200000, float:10.0)
            int r0 = X.C0SW2.LIZ(r0)
            float r0 = (float) r0
            float r0 = java.lang.Math.max(r1, r0)
            goto L52
        L63:
            int r4 = java.lang.Math.min(r1, r4)
            goto L4a
        L68:
            android.content.Context r1 = r9.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r5 = X.C0SW2.LIZIZ(r1)
            goto L10
        L76:
            int r5 = android.view.View.MeasureSpec.getSize(r10)
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.base.view.CircleSeekBar.onMeasure(int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleSeekBar(Context context, AttributeSet attributeSet) {
        float dimensionPixelSize;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C0SW2.LIZ(5.5f);
        this.c = 1073741824;
        this.d = Position.UP;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66FFFFFF");
        Paint paint = new Paint(1);
        this.g = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        Paint paint3 = new Paint(1);
        this.i = paint3;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        this.k = -1;
        this.l = -1;
        this.f14131m = true;
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#363636");
        float f = (int) ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().scaledDensity * 10.0f) + 0.5f);
        this.p = new Rect();
        this.q = C0SW2.LIZ(6.0f);
        this.u = 1.0f;
        this.w = -1;
        this.x = true;
        this.B = true;
        this.C = true;
        this.D = true;
        this.E = true;
        this.H = 100;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040518, R.attr.__res_0x7f040519, R.attr.__res_0x7f0405cb, R.attr.__res_0x7f0405da, R.attr.__res_0x7f04062f, R.attr.__res_0x7f040630, R.attr.__res_0x7f040631, R.attr.__res_0x7f040632, R.attr.__res_0x7f040861, R.attr.__res_0x7f040863, R.attr.__res_0x7f040865, R.attr.__res_0x7f040943, R.attr.__res_0x7f040a40, R.attr.__res_0x7f040c12});
        this.c = typedArrayObtainStyledAttributes.getColor(8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#fe2c55"));
        int color = typedArrayObtainStyledAttributes.getColor(4, -1);
        this.l = color;
        this.k = typedArrayObtainStyledAttributes.getColor(5, -1);
        this.x = typedArrayObtainStyledAttributes.getBoolean(0, true);
        this.e = typedArrayObtainStyledAttributes.getColor(9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66FFFFFF"));
        boolean z = typedArrayObtainStyledAttributes.getBoolean(11, true);
        this.f14131m = z;
        if (z) {
            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, C0SW2.LIZ(7.5f));
        } else {
            dimensionPixelSize = 0.0f;
        }
        this.z = dimensionPixelSize;
        float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, C0SW2.LIZ(2.0f));
        this.n = dimensionPixelSize2;
        int color2 = typedArrayObtainStyledAttributes.getColor(13, 1073741824);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, C0SW2.LIZ(2.0f));
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, C0SW2.LIZ(2.0f));
        this.F = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.f = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(dimensionPixelSize3);
        paint.setShadowLayer(C0SW2.LIZ(1.0f), 0.0f, 0.0f, color2);
        if (dimensionPixelSize4 > 0 && dimensionPixelSize4 != dimensionPixelSize3) {
            Paint paint4 = new Paint(1);
            paint4.setStyle(Paint.Style.FILL_AND_STROKE);
            paint4.setStrokeWidth(dimensionPixelSize4);
            paint4.setColor(this.c);
            this.j = paint4;
        }
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(color);
        paint2.setStrokeWidth(dimensionPixelSize2);
        paint2.setShadowLayer(C0SW2.LIZ(3.0f), 0.0f, 0.0f, color2);
        paint3.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        paint3.setTextSize(f);
    }
}
