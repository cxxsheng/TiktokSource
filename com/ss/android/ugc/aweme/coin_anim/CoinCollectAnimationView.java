package com.ss.android.ugc.aweme.coin_anim;

import X.C0XNL;
import X.C1051203x5;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.coin_anim.CoinCollectAnimationView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.security.SecureRandom;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class CoinCollectAnimationView extends FrameLayout {
    public final float a;
    public float b;
    public float c;
    public float d;
    public final DuxImageView e;
    public final DuxImageView f;
    public final DuxImageView g;
    public final DuxImageView h;
    public final DuxImageView i;
    public final DuxImageView j;
    public boolean k;
    public Animator.AnimatorListener l;

    /* renamed from: m, reason: collision with root package name */
    public Animator f8941m;
    public final SecureRandom n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoinCollectAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final PointF getStartPos() {
        return new PointF((getMeasuredWidth() / this.c) * this.n.nextFloat(), (getMeasuredHeight() / this.d) * this.n.nextFloat());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.coin_anim.CoinCollectAnimationView", "com_ss_android_ugc_aweme_coin_anim_CoinCollectAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZLLL(final CoinCollectAnimationView coinCollectAnimationView) {
        if (!coinCollectAnimationView.k) {
            coinCollectAnimationView.k = true;
            coinCollectAnimationView.e.setScaleType(ImageView.ScaleType.FIT_CENTER);
            coinCollectAnimationView.e.setImageResource(R.drawable.__res_0x7f081085);
            coinCollectAnimationView.e.setVisibility(8);
            DuxImageView duxImageView = coinCollectAnimationView.e;
            int i = (int) coinCollectAnimationView.a;
            coinCollectAnimationView.addView(duxImageView, new FrameLayout.LayoutParams(i, i));
            coinCollectAnimationView.f.setScaleType(ImageView.ScaleType.FIT_CENTER);
            coinCollectAnimationView.f.setImageResource(R.drawable.__res_0x7f081085);
            coinCollectAnimationView.f.setVisibility(8);
            DuxImageView duxImageView2 = coinCollectAnimationView.f;
            int i2 = (int) coinCollectAnimationView.a;
            coinCollectAnimationView.addView(duxImageView2, new FrameLayout.LayoutParams(i2, i2));
            coinCollectAnimationView.g.setScaleType(ImageView.ScaleType.FIT_CENTER);
            coinCollectAnimationView.g.setImageResource(R.drawable.__res_0x7f081085);
            coinCollectAnimationView.g.setVisibility(8);
            DuxImageView duxImageView3 = coinCollectAnimationView.g;
            int i3 = (int) coinCollectAnimationView.a;
            coinCollectAnimationView.addView(duxImageView3, new FrameLayout.LayoutParams(i3, i3));
            coinCollectAnimationView.h.setScaleType(ImageView.ScaleType.FIT_CENTER);
            coinCollectAnimationView.h.setImageResource(R.drawable.__res_0x7f081085);
            coinCollectAnimationView.h.setVisibility(8);
            DuxImageView duxImageView4 = coinCollectAnimationView.h;
            int i4 = (int) coinCollectAnimationView.a;
            coinCollectAnimationView.addView(duxImageView4, new FrameLayout.LayoutParams(i4, i4));
            coinCollectAnimationView.i.setScaleType(ImageView.ScaleType.FIT_CENTER);
            coinCollectAnimationView.i.setImageResource(R.drawable.__res_0x7f081085);
            coinCollectAnimationView.i.setVisibility(8);
            DuxImageView duxImageView5 = coinCollectAnimationView.i;
            int i5 = (int) coinCollectAnimationView.a;
            coinCollectAnimationView.addView(duxImageView5, new FrameLayout.LayoutParams(i5, i5));
            coinCollectAnimationView.j.setScaleType(ImageView.ScaleType.FIT_CENTER);
            coinCollectAnimationView.j.setImageResource(R.drawable.__res_0x7f081085);
            coinCollectAnimationView.j.setVisibility(8);
            DuxImageView duxImageView6 = coinCollectAnimationView.j;
            int i6 = (int) coinCollectAnimationView.a;
            coinCollectAnimationView.addView(duxImageView6, new FrameLayout.LayoutParams(i6, i6));
        }
        Animator animator = coinCollectAnimationView.f8941m;
        if (animator != null) {
            animator.cancel();
        }
        final Animator.AnimatorListener animatorListener = null;
        coinCollectAnimationView.f8941m = null;
        coinCollectAnimationView.l = null;
        TimonTransmit.android_view_View_post(coinCollectAnimationView, new Runnable() { // from class: X.03x3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ(animatorListener);
            }
        });
    }

    public final void LJ(Animator.AnimatorListener animatorListener) {
        PointF pointF = new PointF(((getMeasuredWidth() - this.a) - getPaddingStart()) - getPaddingEnd(), this.b);
        Animator animatorLIZJ = LIZJ(this.e, getStartPos(), pointF, 0L);
        Animator animatorLIZJ2 = LIZJ(this.f, getStartPos(), pointF, 85L);
        Animator animatorLIZJ3 = LIZJ(this.g, getStartPos(), pointF, 170L);
        Animator animatorLIZJ4 = LIZJ(this.h, getStartPos(), pointF, 255L);
        Animator animatorLIZJ5 = LIZJ(this.i, getStartPos(), pointF, 340L);
        Animator animatorLIZJ6 = LIZJ(this.j, getStartPos(), pointF, 425L);
        this.l = animatorListener;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animatorLIZJ, animatorLIZJ2, animatorLIZJ3, animatorLIZJ4, animatorLIZJ5, animatorLIZJ6);
        animatorSet.start();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03rF
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener2 = this.a.l;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationCancel(animation);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener2 = this.a.l;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationStart(animation);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener2 = this.a.l;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationEnd(animation);
                }
                CoinCollectAnimationView coinCollectAnimationView = this.a;
                coinCollectAnimationView.f8941m = null;
                coinCollectAnimationView.l = null;
            }
        });
        this.f8941m = animatorSet;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CoinCollectAnimationView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0403be, R.attr.__res_0x7f0403bf, R.attr.__res_0x7f0403c0, R.attr.__res_0x7f0403c1});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getDimension(1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.b = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.c = typedArrayObtainStyledAttributes.getFloat(2, 2.0f);
        this.d = typedArrayObtainStyledAttributes.getFloat(3, 2.0f);
        this.e = new DuxImageView(context, null, 6, 0);
        this.f = new DuxImageView(context, null, 6, 0);
        this.g = new DuxImageView(context, null, 6, 0);
        this.h = new DuxImageView(context, null, 6, 0);
        this.i = new DuxImageView(context, null, 6, 0);
        this.j = new DuxImageView(context, null, 6, 0);
        this.n = new SecureRandom();
    }

    public final Animator LIZJ(final DuxImageView duxImageView, final PointF pointF, PointF pointF2, long j) {
        C1051203x5 c1051203x5 = new C1051203x5(pointF, pointF2, new PointF((pointF.x + pointF2.x) / 2, getMeasuredHeight()));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(220L);
        valueAnimatorOfFloat.setDuration(570L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(c1051203x5, duxImageView, 0));
        valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.71f, 0.0f, 0.67f, 1.0f));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(220L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((Object) duxImageView, 3));
        valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 1.0f);
        valueAnimatorOfFloat3.setDuration(470L);
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1((Object) duxImageView, 4));
        valueAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat4.setDuration(100L);
        valueAnimatorOfFloat4.addUpdateListener(new AUListenerS189S0100000_1((Object) duxImageView, 5));
        valueAnimatorOfFloat4.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.0f, 0.83f, 1.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(valueAnimatorOfFloat, animatorSet);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.03nd
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                duxImageView.setVisibility(8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                duxImageView.setTranslationX(pointF.x);
                duxImageView.setTranslationY(pointF.y);
                duxImageView.setScaleX(0.0f);
                duxImageView.setScaleY(0.0f);
                duxImageView.setVisibility(0);
            }
        });
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(animatorSet2);
        animatorSet3.setStartDelay(j);
        return animatorSet3;
    }
}
