package com.ss.android.ugc.aweme.im.shareflip;

import X.C1390910mBq;
import X.C847200X5f;
import X.C961230b0o;
import X.C962730b3E;
import X.C997020bwX;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class FeedShareFlipAnimationHelper {
    public static final long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    static {
        C961230b0o c961230b0o = C962730b3E.LIZ;
        LIZ = C962730b3E.LIZ.LJFF();
    }

    public static void LIZJ(View view, float f, float f2, long j, C1390910mBq c1390910mBq, final Function0 function0) {
        C847200X5f c847200X5f = new C847200X5f(f, f2, view.getWidth() / 2.0f, view.getHeight() / 2.0f, 0.0f);
        c847200X5f.setInterpolator(c1390910mBq);
        c847200X5f.setDuration(j);
        c847200X5f.setAnimationListener(new Animation.AnimationListener() { // from class: X.0c8j
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        view.startAnimation(c847200X5f);
    }

    public static void LIZ(final RemoteImageView remoteImageView, final TextView textView, final String str, final String str2, final boolean z, final Function0 function0, final Function0 function02) {
        if (remoteImageView == null || textView == null) {
            return;
        }
        LIZJ(remoteImageView, 0.0f, 90.0f, LIZ / 2, new C1390910mBq(), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.shareflip.FeedShareFlipAnimationHelper$startAnim$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int i = FeedShareFlipAnimationHelper.LIZIZ;
                final RemoteImageView remoteImageView2 = remoteImageView;
                final TextView textView2 = textView;
                final String str3 = str;
                final String str4 = str2;
                final boolean z2 = z;
                final Function0<Unit> function03 = function02;
                FeedShareFlipAnimationHelper.LIZJ(remoteImageView2, 90.0f, 180.0f, FeedShareFlipAnimationHelper.LIZ / 2, new C1390910mBq(), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.shareflip.FeedShareFlipAnimationHelper$rotateOut$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        Function0<Unit> function04 = function03;
                        if (function04 != null) {
                            function04.invoke();
                        }
                        C961230b0o c961230b0o = C962730b3E.LIZ;
                        C961230b0o c961230b0o2 = C962730b3E.LIZ;
                        if (c961230b0o2.LIZIZ() && !z2) {
                            int i2 = FeedShareFlipAnimationHelper.LIZIZ;
                            final RemoteImageView remoteImageView3 = remoteImageView2;
                            final TextView textView3 = textView2;
                            final String str5 = str3;
                            final String str6 = str4;
                            long jLIZ = c961230b0o2.LIZ();
                            int iLIZLLL = c961230b0o2.LIZLLL();
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, c961230b0o2.LIZJ(), 1.0f);
                            valueAnimatorOfFloat.setDuration(jLIZ);
                            valueAnimatorOfFloat.setRepeatCount(iLIZLLL - 1);
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) remoteImageView3, 187));
                            if (c961230b0o2.LJ() >= 0) {
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: com.ss.android.ugc.aweme.im.shareflip.FeedShareFlipAnimationHelper$createBreathingAnimation$2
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
                                        final RemoteImageView remoteImageView4 = remoteImageView3;
                                        if (remoteImageView4 != null) {
                                            final TextView textView4 = textView3;
                                            final String str7 = str5;
                                            final String str8 = str6;
                                            Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.im.shareflip.FeedShareFlipAnimationHelper$createBreathingAnimation$2$onAnimationEnd$1
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i3 = FeedShareFlipAnimationHelper.LIZIZ;
                                                    final RemoteImageView remoteImageView5 = remoteImageView4;
                                                    final TextView textView5 = textView4;
                                                    final String str9 = str7;
                                                    final String str10 = str8;
                                                    FeedShareFlipAnimationHelper.LIZ(remoteImageView5, textView5, str9, str10, true, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.shareflip.FeedShareFlipAnimationHelper$createBreathingAnimation$2$onAnimationEnd$1.1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(0);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function0
                                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                                            RemoteImageView remoteImageView6 = remoteImageView5;
                                                            if (remoteImageView6 != null) {
                                                                remoteImageView6.setImageResource(R.drawable.__res_0x7f084220);
                                                            }
                                                            TextView textView6 = textView5;
                                                            if (textView6 != null) {
                                                                textView6.setText(str10);
                                                            }
                                                            EventBusWrapper.post(new C997020bwX(str9));
                                                            return Unit.INSTANCE;
                                                        }
                                                    }, null);
                                                }
                                            };
                                            C961230b0o c961230b0o3 = C962730b3E.LIZ;
                                            TimonTransmit.android_view_View_postDelayed(remoteImageView4, runnable, C962730b3E.LIZ.LJ());
                                        }
                                    }
                                });
                            }
                            valueAnimatorOfFloat.start();
                        }
                        return Unit.INSTANCE;
                    }
                });
                textView2.animate().alpha(1.0f).setDuration(200L).setInterpolator(new C1390910mBq()).start();
                Function0<Unit> function04 = function0;
                if (function04 != null) {
                    function04.invoke();
                }
                return Unit.INSTANCE;
            }
        });
        textView.animate().alpha(0.0f).setDuration(200L).setInterpolator(new C1390910mBq()).start();
    }
}
