package com.ss.android.ugc.aweme.closefriends.publish.location;

import X.C0XNL;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class IMLocationConstraintLayout extends ConstraintLayout {
    public boolean a;
    public final Paint b;
    public final TransmitHandler c;
    public float d;
    public ValueAnimator e;
    public float f;
    public ValueAnimator g;
    public float h;
    public ValueAnimator i;

    public final void H1() {
        TransmitHandler transmitHandler = this.c;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        this.d = -1.0f;
        this.f = -1.0f;
        this.h = -1.0f;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.i;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
    }

    public final void I1() {
        setWillNotDraw(false);
        this.a = true;
        H1();
        this.e = E1(new ALambdaS904S0100000_20(this, 108));
        TransmitHandler transmitHandler = this.c;
        if (transmitHandler != null) {
            transmitHandler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.closefriends.publish.location.IMLocationConstraintLayout$showAnim$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMLocationConstraintLayout iMLocationConstraintLayout = this.a;
                    ALambdaS904S0100000_20 aLambdaS904S0100000_20 = new ALambdaS904S0100000_20(iMLocationConstraintLayout, 109);
                    iMLocationConstraintLayout.getClass();
                    iMLocationConstraintLayout.g = IMLocationConstraintLayout.E1(aLambdaS904S0100000_20);
                    final IMLocationConstraintLayout iMLocationConstraintLayout2 = this.a;
                    TransmitHandler transmitHandler2 = iMLocationConstraintLayout2.c;
                    if (transmitHandler2 != null) {
                        transmitHandler2.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.closefriends.publish.location.IMLocationConstraintLayout$showAnim$2.2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IMLocationConstraintLayout iMLocationConstraintLayout3 = iMLocationConstraintLayout2;
                                ALambdaS904S0100000_20 aLambdaS904S0100000_202 = new ALambdaS904S0100000_20(iMLocationConstraintLayout3, 110);
                                iMLocationConstraintLayout3.getClass();
                                iMLocationConstraintLayout3.i = IMLocationConstraintLayout.E1(aLambdaS904S0100000_202);
                            }
                        }, 300L);
                    }
                }
            }, 300L);
        }
    }

    public static ValueAnimator E1(Function1 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(2000L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(function1, 103));
        valueAnimatorOfFloat.setInterpolator(new Interpolator() { // from class: X.0WiS
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                if (f < 0.5d) {
                    return 2.0f * f * f;
                }
                return (float) (1 - (Math.pow((f * (-2.0f)) + 2.0f, 2.0d) / 2.0f));
            }
        });
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.start();
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.pu.loc2.IMLocationConstraintLayout", "com_ss_android_ugc_aweme_closefriends_publish_location_IMLocationConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.a) {
            return;
        }
        canvas.drawColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF8F4EA"));
        Paint paint = this.b;
        if (paint != null) {
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0C161823"));
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int width = getWidth() / iRoundToInt;
            if (1 <= width) {
                int i = 1;
                while (true) {
                    float f = iRoundToInt * i;
                    canvas.drawLine(f, 0.0f, f + fRoundToInt, getHeight(), paint);
                    if (i == width) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            int height = getHeight() / iRoundToInt;
            if (1 <= height) {
                int i2 = 1;
                while (true) {
                    float f2 = i2 * iRoundToInt;
                    canvas.drawLine(0.0f, f2, getWidth(), f2 + fRoundToInt, paint);
                    if (i2 == height) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#19161823"));
            int width2 = getWidth() / iRoundToInt2;
            if (1 <= width2) {
                int i3 = 1;
                while (true) {
                    float f3 = iRoundToInt2 * i3;
                    canvas.drawLine(f3, 0.0f, f3 + fRoundToInt, getHeight(), paint);
                    if (i3 == width2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            int height2 = getHeight() / iRoundToInt2;
            if (1 <= height2) {
                int i4 = 1;
                while (true) {
                    float f4 = i4 * iRoundToInt2;
                    canvas.drawLine(0.0f, f4, getWidth(), f4 + fRoundToInt, paint);
                    if (i4 == height2) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        Paint paint2 = this.b;
        if (paint2 != null) {
            paint2.setStyle(Paint.Style.FILL);
            paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0C161823"));
            float f5 = 16;
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), paint2);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#19161823"));
            paint2.setStrokeWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), paint2);
        }
        D1(canvas, this.d);
        D1(canvas, this.f);
        D1(canvas, this.h);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMLocationConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(Canvas canvas, float f) {
        Paint paint;
        if (f >= 0.0f && (paint = this.b) != null) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#19161823"));
            paint.setAlpha((int) (26 * (1 - f)));
            paint.setStrokeWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 6.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 128, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f), paint);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMLocationConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = -1.0f;
        this.f = -1.0f;
        this.h = -1.0f;
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IMLocationConstraintLayout_<init>_myHandler");
        this.c = transmitHandler;
    }
}
