package com.ss.android.ugc.aweme.search.vision.result.tab;

import X.C08M1;
import X.C0XNL;
import Y.AUListenerS38S0110000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class PhotoSearchWaveIndicatorView extends View {
    public final Paint a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public final long f;
    public ValueAnimator g;
    public final Bitmap h;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.saveLayer(this.b, 0.0f, this.c, this.d, this.a);
        if (this.a != null && (bitmap = this.h) != null) {
            canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.a);
        }
        canvas.restore();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.tab.PhotoSearchWaveIndicatorView", "com_ss_android_ugc_aweme_search_vision_result_tab_PhotoSearchWaveIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(boolean z) {
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        int measuredWidth4 = 0;
        if (z) {
            measuredWidth = getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        this.b = measuredWidth;
        if (z) {
            measuredWidth2 = getMeasuredWidth();
        } else {
            measuredWidth2 = 0;
        }
        this.c = measuredWidth2;
        this.d = getMeasuredHeight();
        int[] iArr = new int[2];
        if (z) {
            measuredWidth3 = getMeasuredWidth();
        } else {
            measuredWidth3 = 0;
        }
        iArr[0] = measuredWidth3;
        if (!z) {
            measuredWidth4 = getMeasuredWidth();
        }
        iArr[1] = measuredWidth4;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        this.g = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setDuration(this.f);
        }
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(new AUListenerS38S0110000_4(z, this, 1));
        }
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoSearchWaveIndicatorView(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.f = 200L;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setStrokeWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        new Path();
        this.h = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f081a6c);
    }

    public final void LIZ(boolean z, final C08M1 c08m1) {
        int measuredWidth;
        int measuredWidth2 = 0;
        this.b = 0;
        this.c = getMeasuredWidth();
        this.d = getMeasuredHeight();
        int[] iArr = new int[2];
        if (z) {
            measuredWidth = getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        iArr[0] = measuredWidth;
        if (!z) {
            measuredWidth2 = getMeasuredWidth();
        }
        iArr[1] = measuredWidth2;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        this.g = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setDuration(this.f);
        }
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(new AUListenerS38S0110000_4(z, this, 0));
        }
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new Animator.AnimatorListener() { // from class: X.08M0
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C08M1 c08m12 = c08m1;
                    if (c08m12 != null) {
                        c08m12.onEnd();
                    }
                }
            });
        }
        ValueAnimator valueAnimator3 = this.g;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.e) {
            LIZIZ(false);
        }
    }
}
