package com.ss.android.ugc.aweme.interaction.barrage;

import X.C0XNL;
import X.C1321730kOG;
import X.C19452010wl;
import X.C20037113Li;
import X.C21629419e5;
import X.C715600RvP;
import Y.AUListenerS208S0200000_1;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.interaction.api.barrage.BarrageAndBottomBarAdaptLargeFontExp;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public abstract class BaseBarrageItemView<T> extends FrameLayout {
    public static final /* synthetic */ int p = 0;
    public final Context a;
    public final View b;
    public Animator.AnimatorListener c;
    public final AnimatorSet d;
    public ValueAnimator e;
    public AnimatorSet.Builder f;
    public Function1<? super C715600RvP, Unit> g;
    public Function1<? super C21629419e5, Unit> h;
    public float i;
    public final ArrayList<String> j;
    public final ArrayList<Object> k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public int f10927m;
    public int n;
    public VideoItemParams o;

    public void LIZ() {
    }

    public void LIZLLL() {
    }

    public long getBarrageFadeInDuration() {
        return 300L;
    }

    public long getBarrageFadeOutDuration() {
        return 500L;
    }

    public final C1321730kOG getBarrageListParams() {
        return null;
    }

    public abstract int getContentResId();

    public final void setBarrageListParams(C1321730kOG c1321730kOG) {
    }

    public final Function1<C715600RvP, Unit> getMActionListener() {
        return this.g;
    }

    public final Context getMContext() {
        return this.a;
    }

    public final Function1<C21629419e5, Unit> getMDataCenterListener() {
        return this.h;
    }

    public final View getMItemView() {
        return this.b;
    }

    public final VideoItemParams getParams() {
        return this.o;
    }

    public final ArrayList<String> getSplitStrings() {
        return this.j;
    }

    public final ArrayList<Object> getTailStructList() {
        return this.k;
    }

    public void LJII() {
        LIZIZ(this.b, 0.0f, 1.0f, getBarrageFadeInDuration(), 0L);
    }

    public final int getMeasureHeight() {
        if (this.f10927m == 0) {
            LJIIIIZZ();
        }
        return this.f10927m;
    }

    public final int getMeasureWidth() {
        if (this.n == 0) {
            LJIIIIZZ();
        }
        return this.n;
    }

    public final int getMaxLayoutWidth() {
        return (int) (UIUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), 88.0f));
    }

    public int getMaxTextWidth() {
        return (int) (UIUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), 160.0f));
    }

    private final float getOriginalTranslationDistance() {
        Integer numLIZJ;
        if (!BarrageAndBottomBarAdaptLargeFontExp.LIZ() || (numLIZJ = C19452010wl.LIZIZ.LIZIZ().LIZJ(Integer.valueOf((int) 200.0f), LargeFontRule.MAX_130)) == null) {
            return 200.0f;
        }
        return numLIZJ.intValue();
    }

    public final void LJIIIIZZ() {
        this.b.measure(View.MeasureSpec.makeMeasureSpec(getMaxLayoutWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.n = this.b.getMeasuredWidth();
        this.f10927m = this.b.getMeasuredHeight();
    }

    public long getTranslationDuration() {
        float fDip2Px = 1 - (this.i / UIUtils.dip2Px(getContext(), getOriginalTranslationDistance()));
        if (fDip2Px < 0.0f) {
            fDip2Px = 1.0f;
        }
        if (C20037113Li.LIZIZ().LJII == -1) {
            return MathKt__MathJVMKt.roundToLong(5000 * fDip2Px);
        }
        return MathKt__MathJVMKt.roundToLong(C20037113Li.LIZIZ().LJII * fDip2Px);
    }

    public final void setActionListener(Function1<? super C715600RvP, Unit> function1) {
        this.g = function1;
    }

    public final void setAnimationListener(Animator.AnimatorListener animatorListener) {
        this.c = animatorListener;
    }

    public final void setMActionListener(Function1<? super C715600RvP, Unit> function1) {
        this.g = function1;
    }

    public final void setParams(VideoItemParams videoItemParams) {
        this.o = videoItemParams;
    }

    public final void setDataCenterListener(Function1<? super C21629419e5, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    public final void setMDataCenterListener(Function1<? super C21629419e5, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.h = function1;
    }

    public final void LJFF(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setStartDelay(700L);
        objectAnimatorOfFloat.setDuration(300L);
        view.setVisibility(8);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07nr
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setVisibility(0);
            }
        });
        AnimatorSet.Builder builder = this.f;
        if (builder != null) {
            builder.with(objectAnimatorOfFloat);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.BaseBarrageItemView", "com_ss_android_ugc_aweme_interaction_barrage_BaseBarrageItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final long LJ(float f) {
        Object objValueOf;
        long duration;
        long currentPlayTime;
        if (f == 0.0f) {
            f = getMeasureHeight() + UIUtils.dip2Px(getContext(), 12.0f);
        }
        long jDip2Px = (long) (((f * 1.0f) / (UIUtils.dip2Px(getContext(), getOriginalTranslationDistance()) - this.i)) * getTranslationDuration());
        if (Build.VERSION.SDK_INT >= 26) {
            currentPlayTime = this.d.getCurrentPlayTime();
        } else {
            ValueAnimator valueAnimator = this.e;
            if (valueAnimator == null || (objValueOf = valueAnimator.getAnimatedValue()) == null) {
                objValueOf = Float.valueOf(0.0f);
            }
            float fAbs = Math.abs(((Float) objValueOf).floatValue()) / (UIUtils.dip2Px(getContext(), getOriginalTranslationDistance()) - this.i);
            ValueAnimator valueAnimator2 = this.e;
            if (valueAnimator2 != null) {
                duration = valueAnimator2.getDuration();
            } else {
                duration = 0;
            }
            currentPlayTime = (long) (fAbs * duration);
        }
        return jDip2Px - currentPlayTime;
    }

    public final void LJI(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        int measureWidth = getMeasureWidth();
        int measureHeight = getMeasureHeight();
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(0, 0);
        }
        layoutParams.width = this.b.getMeasuredWidth();
        layoutParams.height = this.b.getMeasuredHeight();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
        int i = (int) this.l;
        layoutParams2.width = i;
        layoutParams2.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootView, layoutParams2);
        LIZJ(this, rootView);
        float f = this.l;
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, measureWidth);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setStartDelay(500L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(layoutParams2, rootView, 29));
        ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(f, measureHeight);
        valueAnimatorOfFloat2.setDuration(300L);
        valueAnimatorOfFloat2.setStartDelay(500L);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS208S0200000_1(layoutParams2, rootView, 30));
        animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfFloat2);
        AnimatorSet.Builder builder = this.f;
        if (builder != null) {
            builder.with(animatorSet);
        }
    }

    public void LJIIIZ(boolean z) {
        long translationDuration;
        long barrageFadeOutDuration;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -(UIUtils.dip2Px(getContext(), getOriginalTranslationDistance()) - this.i));
        valueAnimatorOfFloat.setDuration(getTranslationDuration());
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 128));
        this.e = valueAnimatorOfFloat;
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener(this) { // from class: X.0m0B
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ BaseBarrageItemView<Object> a;

            {
                this.a = this;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener = this.a.c;
                if (animatorListener != null) {
                    animatorListener.onAnimationCancel(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener = this.a.c;
                if (animatorListener != null) {
                    animatorListener.onAnimationEnd(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener = this.a.c;
                if (animatorListener != null) {
                    animatorListener.onAnimationRepeat(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener = this.a.c;
                if (animatorListener != null) {
                    animatorListener.onAnimationStart(animation);
                }
            }
        });
        this.f = this.d.play(this.e);
        if (z) {
            translationDuration = getTranslationDuration() - getBarrageFadeOutDuration();
            barrageFadeOutDuration = LJ(0.0f) - LJ(UIUtils.dip2Px(getContext(), 40.0f));
        } else {
            translationDuration = getTranslationDuration();
            barrageFadeOutDuration = getBarrageFadeOutDuration();
        }
        LIZIZ(this.b, 1.0f, 0.0f, getBarrageFadeOutDuration(), translationDuration - barrageFadeOutDuration);
        if (!z) {
            LJII();
        }
        this.d.start();
    }

    public static void LIZJ(BaseBarrageItemView baseBarrageItemView, View view) {
        baseBarrageItemView.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 0.5f, 1.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setStartDelay(0L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 0.5f, 1.0f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setStartDelay(0L);
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        AnimatorSet.Builder builder = baseBarrageItemView.f;
        if (builder != null) {
            builder.with(animatorSet);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBarrageItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1079, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.b = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewStub viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = new AnimatorSet();
        this.h = AFLambdaS385S0000000_27.get$arr$(76);
        this.j = new ArrayList<>();
        this.k = new ArrayList<>();
        this.l = UIUtils.dip2Px(context, 48.0f);
        viewStub.setLayoutResource(getContentResId());
        viewStub.inflate();
    }

    public final void LIZIZ(View view, float f, float f2, long j, long j2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", f, f2);
        objectAnimatorOfFloat.setStartDelay(j2);
        objectAnimatorOfFloat.setDuration(j);
        AnimatorSet.Builder builder = this.f;
        if (builder != null) {
            builder.with(objectAnimatorOfFloat);
        }
    }
}
