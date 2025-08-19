package com.ss.android.ugc.aweme.emoji.view;

import X.AbstractC1390860mBl;
import X.C0XNL;
import X.C1390870mBm;
import X.C1390880mBn;
import X.InterpolatorC1390900mBp;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.view.AudioEmojiPlayView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class AudioEmojiPlayView extends View {
    public AbstractC1390860mBl a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public float e;
    public float f;
    public final RectF g;
    public final RectF h;
    public float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f9703m;
    public ValueAnimator n;
    public int o;
    public int p;
    public int q;

    public final boolean LIZ() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("from:");
            sb.append(from);
            IMLog.LIZ(StringBuilderCache.release(sb));
            valueAnimator.cancel();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.v.AudioEmojiPlayView", "com_ss_android_ugc_aweme_emoji_view_AudioEmojiPlayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(long j) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i = (int) (j / 750);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPlay,voiceLength=");
        sb.append(j);
        sb.append(",repeatCount=");
        sb.append(i);
        IMLog.LIZ(StringBuilderCache.release(sb));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 750);
        valueAnimatorOfInt.setInterpolator(new InterpolatorC1390900mBp() { // from class: X.0mBo
            {
                PointF pointF = this.LIZIZ;
                pointF.x = 0.4f;
                pointF.y = 0.0f;
                PointF pointF2 = this.LIZJ;
                pointF2.x = 0.2f;
                pointF2.y = 1.0f;
            }
        });
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.setRepeatMode(1);
        valueAnimatorOfInt.setRepeatCount(i);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29(this, 52));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0mBk
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                IMLog iMLog = IMLog.LIZ;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                AudioEmojiPlayView.LJ(this.a, C1390880mBn.LIZ);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                AudioEmojiPlayView.LJ(this.a, C1390880mBn.LIZ);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                AudioEmojiPlayView.LJ(this.a, C1390870mBm.LIZ);
            }
        });
        valueAnimatorOfInt.start();
        this.n = valueAnimatorOfInt;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float measuredWidth = (getMeasuredWidth() - this.l) / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        RectF rectF = this.g;
        float f = this.k;
        rectF.set(measuredWidth - f, measuredHeight - f, measuredWidth + f, f + measuredHeight);
        RectF rectF2 = this.h;
        float f2 = this.l;
        rectF2.set(measuredWidth - f2, measuredHeight - f2, measuredWidth + f2, f2 + measuredHeight);
        float f3 = this.f9703m;
        float f4 = -f3;
        float f5 = f3 * 2;
        if (Intrinsics.areEqual(this.a, C1390870mBm.LIZ)) {
            if (this.o < 375.0f) {
                this.d.setAlpha(0);
                this.c.setAlpha((int) ((this.o / 375.0f) * 255));
            } else {
                this.c.setAlpha(255);
                this.d.setAlpha((int) (((this.o - 375.0f) / 375.0f) * 255));
            }
        }
        canvas.drawCircle(measuredWidth, measuredHeight, this.j, this.b);
        canvas.drawArc(this.g, f4, f5, false, this.c);
        canvas.drawArc(this.h, f4, f5, false, this.d);
    }

    public static void LJ(AudioEmojiPlayView audioEmojiPlayView, AbstractC1390860mBl newState) {
        audioEmojiPlayView.getClass();
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (!Intrinsics.areEqual(audioEmojiPlayView.a, newState)) {
            audioEmojiPlayView.a = newState;
            if (Intrinsics.areEqual(newState, C1390880mBn.LIZ)) {
                audioEmojiPlayView.o = 750;
                audioEmojiPlayView.b.setColor(audioEmojiPlayView.p);
                audioEmojiPlayView.c.setColor(audioEmojiPlayView.p);
                audioEmojiPlayView.d.setColor(audioEmojiPlayView.p);
                audioEmojiPlayView.n = null;
            } else if (Intrinsics.areEqual(newState, C1390870mBm.LIZ)) {
                audioEmojiPlayView.b.setColor(audioEmojiPlayView.q);
                audioEmojiPlayView.c.setColor(audioEmojiPlayView.q);
                audioEmojiPlayView.d.setColor(audioEmojiPlayView.q);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            audioEmojiPlayView.invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioEmojiPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C1390880mBn.LIZ;
        float f = 2;
        this.e = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.f = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.g = new RectF();
        this.h = new RectF();
        this.i = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float fApplyDimension = TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.j = fApplyDimension;
        float f2 = this.i;
        float f3 = fApplyDimension + f2 + this.e;
        this.k = f3;
        this.l = f3 + f2 + this.f;
        this.f9703m = 45.0f;
        this.o = 750;
        Paint paint = new Paint();
        this.c = paint;
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.e);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.d = paint2;
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(this.f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.b = paint3;
        paint3.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint3.setStyle(Paint.Style.FILL);
        Paint paint4 = new Paint();
        paint4.setColor(-65536);
        paint4.setStyle(Paint.Style.FILL);
        this.p = ViewCompat.MEASURED_STATE_MASK;
        this.q = ViewCompat.MEASURED_STATE_MASK;
    }

    public final void LIZIZ(int i, int i2, int i3) {
        this.p = i;
        this.q = i2;
        if (i3 == 2) {
            float f = (float) 2.5d;
            this.e = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            this.f = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            this.i = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            this.j = TypedValue.applyDimension(1, (float) 1.8d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            float f2 = 2;
            this.e = TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            this.f = TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            this.i = TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            this.j = TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        float f3 = this.j;
        float f4 = this.i;
        float f5 = this.e;
        float f6 = f3 + f4 + f5;
        this.k = f6;
        this.l = f6 + f4 + this.f;
        this.c.setStrokeWidth(f5);
        this.d.setStrokeWidth(this.f);
        this.b.setColor(i);
        if (this.a instanceof C1390870mBm) {
            i = i2;
        }
        this.c.setColor(i);
        this.d.setColor(i);
        invalidate();
    }
}
