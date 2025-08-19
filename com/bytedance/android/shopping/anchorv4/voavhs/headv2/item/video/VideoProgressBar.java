package com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video;

import X.C0XNL;
import X.C357840Dtj;
import X.InterfaceC332930Cue;
import Y.AUListenerS194S0100000_7;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class VideoProgressBar extends View {
    public static final float l = DimensUtilKt.getDpFloat(2);

    /* renamed from: m, reason: collision with root package name */
    public static final float f7070m = DimensUtilKt.getDpFloat(12);
    public static final float n = DimensUtilKt.getDpFloat(8);
    public static final float o = DimensUtilKt.getDpFloat(16);
    public final Paint a;
    public float b;
    public float c;
    public float d;
    public final RectF e;
    public ValueAnimator f;
    public float g;
    public boolean h;
    public boolean i;
    public InterfaceC332930Cue j;
    public boolean k;

    public final float getDragProgress() {
        return this.d;
    }

    public final void LIZJ(float f) {
        this.b = f;
        InterfaceC332930Cue interfaceC332930Cue = this.j;
        if (interfaceC332930Cue != null) {
            interfaceC332930Cue.LJ(f);
        }
        invalidate();
    }

    public final void LIZIZ(final boolean z) {
        float f;
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 1.0f - f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS194S0100000_7(this, 4));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Cud
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                InterfaceC332930Cue interfaceC332930Cue;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z && (interfaceC332930Cue = this.j) != null) {
                    interfaceC332930Cue.LIZIZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                InterfaceC332930Cue interfaceC332930Cue;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z && (interfaceC332930Cue = this.j) != null) {
                    interfaceC332930Cue.LIZ();
                }
            }
        });
        valueAnimatorOfFloat.start();
        this.f = valueAnimatorOfFloat;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.it.vi.VideoProgressBar", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_item_video_VideoProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LIZ(MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                if (motionEvent.getY() < getBottom() - C357840Dtj.LIZ(44)) {
                    this.i = false;
                    return false;
                }
                this.i = true;
                this.g = motionEvent.getX();
                this.h = false;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                this.d = this.c;
                return true;
            }
            if (numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
                if (numValueOf.intValue() == 2 && this.i) {
                    if (!this.h) {
                        this.h = true;
                        LIZIZ(true);
                    }
                    float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(this.d + ((motionEvent.getX() - this.g) / getWidth()), 1.0f), 0.0f);
                    this.d = fCoerceAtLeast;
                    InterfaceC332930Cue interfaceC332930Cue = this.j;
                    if (interfaceC332930Cue != null) {
                        interfaceC332930Cue.LIZLLL(fCoerceAtLeast);
                    }
                    invalidate();
                    this.g = motionEvent.getX();
                    return true;
                }
            } else if (this.h) {
                this.h = false;
                LIZIZ(false);
                float f = this.d;
                this.c = f;
                InterfaceC332930Cue interfaceC332930Cue2 = this.j;
                if (interfaceC332930Cue2 != null) {
                    interfaceC332930Cue2.LIZJ(f);
                }
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f2 = this.b;
        float f3 = f7070m;
        float f4 = l;
        float f5 = (f2 * (f3 - f4)) + f4;
        float f6 = f5 / 2.0f;
        float width = getWidth();
        float f7 = 0.0f;
        if (this.b > 0.0f) {
            f = this.d;
        } else {
            f = this.c;
        }
        float f8 = width * f;
        if (this.k) {
            this.e.set(0.0f, (getHeight() - f5) / 2.0f, getWidth(), (getHeight() + f5) / 2.0f);
        } else {
            this.e.set(0.0f, getHeight() - f5, getWidth(), getHeight());
        }
        this.a.setColor(1476395007);
        canvas.drawRoundRect(this.e, f6, f6, this.a);
        this.a.setColor(-1056964609);
        RectF rectF = this.e;
        rectF.right = f8;
        canvas.drawRoundRect(rectF, f6, f6, this.a);
        if (this.b > 0.0f) {
            this.a.setColor(-1);
            RectF rectF2 = this.e;
            float f9 = n;
            float f10 = this.b;
            float f11 = o;
            rectF2.set(((-f9) / 2.0f) * f10, ((-f11) / 2.0f) * f10, (f9 / 2.0f) * f10, (f11 / 2.0f) * f10);
            float f12 = 2;
            float fWidth = f8 - (f6 - (this.e.width() / f12));
            if (fWidth >= 0.0f) {
                f7 = fWidth;
            }
            if (this.k) {
                this.e.offset(f7, getHeight() / 2.0f);
            } else {
                this.e.offset(f7, getHeight() - f6);
            }
            float fWidth2 = this.e.width() / f12;
            canvas.drawRoundRect(this.e, fWidth2, fWidth2, this.a);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), (int) f7070m);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Paint(1);
        this.e = new RectF();
    }
}
