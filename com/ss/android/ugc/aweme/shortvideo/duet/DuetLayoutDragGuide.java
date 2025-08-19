package com.ss.android.ugc.aweme.shortvideo.duet;

import X.C1345740l0z;
import X.C2179231AAk;
import X.C696850REy;
import Y.AUListenerS201S0100000_16;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutDragGuide;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class DuetLayoutDragGuide implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final ViewGroup a;
    public final LayoutModeEnum b;
    public final LottieAnimationView c;
    public ValueAnimator d;
    public final long e;
    public final float f;
    public final long g;
    public final long h;
    public final long i;
    public float j;
    public Function2<? super Float, ? super Float, Unit> k;
    public Function0<Unit> l;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LayoutModeEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LayoutModeEnum[] $VALUES;
        public static final LayoutModeEnum NONE;
        public static final LayoutModeEnum THREE_SCREEN;
        public static final LayoutModeEnum UP_DOWN;

        public static EnumEntries<LayoutModeEnum> getEntries() {
            return $ENTRIES;
        }

        public static LayoutModeEnum[] values() {
            return (LayoutModeEnum[]) $VALUES.clone();
        }

        static {
            LayoutModeEnum layoutModeEnum = new LayoutModeEnum("UP_DOWN", 0);
            UP_DOWN = layoutModeEnum;
            LayoutModeEnum layoutModeEnum2 = new LayoutModeEnum("THREE_SCREEN", 1);
            THREE_SCREEN = layoutModeEnum2;
            LayoutModeEnum layoutModeEnum3 = new LayoutModeEnum("NONE", 2);
            NONE = layoutModeEnum3;
            LayoutModeEnum[] layoutModeEnumArr = {layoutModeEnum, layoutModeEnum2, layoutModeEnum3};
            $VALUES = layoutModeEnumArr;
            $ENTRIES = EnumEntriesKt.enumEntries(layoutModeEnumArr);
        }

        public static LayoutModeEnum valueOf(String str) {
            return (LayoutModeEnum) Enum.valueOf(LayoutModeEnum.class, str);
        }

        public LayoutModeEnum(String str, int i) {
        }
    }

    public final void LIZ() {
        int i = C2179231AAk.LIZ[this.b.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C696850REy c696850REy = C1345740l0z.LIZIZ;
                if (c696850REy.LIZIZ == null) {
                    c696850REy.LIZIZ = c696850REy.LIZ.edit();
                }
                c696850REy.LIZIZ.putBoolean("duet_layout_three_screen_drag_gesture_hint", false).apply();
                return;
            }
            return;
        }
        C696850REy c696850REy2 = C1345740l0z.LIZIZ;
        if (c696850REy2.LIZIZ == null) {
            c696850REy2.LIZIZ = c696850REy2.LIZ.edit();
        }
        c696850REy2.LIZIZ.putBoolean("duet_layout_up_down_drag_gesture_hint", false).apply();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.c.pauseAnimation();
        TimonTransmit.android_view_View_postDelayed(this.c, new Runnable() { // from class: X.1AVC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final DuetLayoutDragGuide duetLayoutDragGuide = this.a;
                duetLayoutDragGuide.c.resumeAnimation();
                duetLayoutDragGuide.c.setTranslationY(duetLayoutDragGuide.j);
                Function2<? super Float, ? super Float, Unit> function2 = duetLayoutDragGuide.k;
                if (function2 != null) {
                    function2.invoke(Float.valueOf(duetLayoutDragGuide.j), Float.valueOf(0.0f));
                }
                TimonTransmit.android_view_View_postDelayed(duetLayoutDragGuide.c, new Runnable() { // from class: X.1AVD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ValueAnimator valueAnimator = duetLayoutDragGuide.d;
                        if (valueAnimator != null) {
                            valueAnimator.start();
                        }
                    }
                }, duetLayoutDragGuide.g);
            }
        }, this.i);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(this.h);
        duration.removeAllUpdateListeners();
        duration.addUpdateListener(new AUListenerS201S0100000_16(this, 14));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1AL7
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation2) {
                Intrinsics.checkNotNullParameter(animation2, "animation");
                Function0<Unit> function0 = this.a.l;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        duration.start();
        LIZ();
    }

    public DuetLayoutDragGuide(ViewGroup mRootLayout, LayoutModeEnum mLayoutMode) throws Throwable {
        Intrinsics.checkNotNullParameter(mRootLayout, "mRootLayout");
        Intrinsics.checkNotNullParameter(mLayoutMode, "mLayoutMode");
        this.a = mRootLayout;
        this.b = mLayoutMode;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(mRootLayout.getContext()), R.layout.__res_0x7f0d371f, mRootLayout, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.c = lottieAnimationView;
        this.e = 880L;
        this.g = 680L;
        this.h = 520L;
        this.i = 300L;
        mRootLayout.addView(lottieAnimationView);
        this.f = AVScreenAdaptPresenter.LIZ.LIZ();
    }
}
