package com.ss.android.ugc.aweme.challenge.ui.header;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.header.ChallengeFilterBlock;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class ChallengeFilterBlock {
    public final View LIZ;
    public final View LIZIZ;
    public final DmtTextView LIZJ;
    public final Lazy LIZLLL;
    public final Context LJ;
    public AnimatorSet LJFF;
    public boolean LJI;
    public ChallengeDetailParam LJII;
    public final Lazy LJIIIIZZ;
    public int LJIIIZ;

    public final PopupWindow LIZIZ() {
        return (PopupWindow) this.LIZLLL.getValue();
    }

    public final boolean LIZJ() {
        View rootView;
        Rect rect = new Rect();
        DmtTextView dmtTextView = this.LIZJ;
        if (dmtTextView != null && (rootView = dmtTextView.getRootView()) != null) {
            rootView.getGlobalVisibleRect(rect);
        }
        Rect rect2 = new Rect();
        DmtTextView dmtTextView2 = this.LIZJ;
        if (dmtTextView2 != null) {
            dmtTextView2.getGlobalVisibleRect(rect2);
        }
        if (LIZIZ().getContentView().getMeasuredHeight() > rect.bottom - rect2.bottom) {
            return true;
        }
        return false;
    }

    public ChallengeFilterBlock(View view) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_o_res_0x7f0a19ca);
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._1vo_res_0x7f0ab52b);
        } else {
            dmtTextView = null;
        }
        this.LIZJ = dmtTextView;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 151));
        this.LJ = view.getContext();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 152));
    }

    public final void LIZ(final View view, final boolean z) {
        AnimatorSet animatorSet = this.LJFF;
        if (animatorSet == null) {
            this.LJFF = new AnimatorSet();
        } else {
            animatorSet.removeAllListeners();
            AnimatorSet animatorSet2 = this.LJFF;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.08JK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float y;
                Pair pair;
                long j;
                AnimatorSet.Builder builderPlay;
                view.setPivotX(r2.getRight() - this.LJIIIZ);
                boolean zLIZJ = this.LIZJ();
                View view2 = view;
                if (zLIZJ) {
                    y = view2.getBottom();
                } else {
                    y = view2.getY();
                }
                view2.setPivotY(y);
                if (z) {
                    pair = new Pair(Float.valueOf(0.0f), Float.valueOf(1.0f));
                } else {
                    pair = new Pair(Float.valueOf(1.0f), Float.valueOf(0.0f));
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", ((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", ((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                AnimatorSet animatorSet3 = this.LJFF;
                if (animatorSet3 != null && (builderPlay = animatorSet3.play(objectAnimatorOfFloat)) != null) {
                    builderPlay.with(objectAnimatorOfFloat2);
                }
                AnimatorSet animatorSet4 = this.LJFF;
                if (animatorSet4 != null) {
                    if (z) {
                        j = 200;
                    } else {
                        j = 150;
                    }
                    animatorSet4.setDuration(j);
                }
                AnimatorSet animatorSet5 = this.LJFF;
                if (animatorSet5 != null) {
                    final boolean z2 = z;
                    final View view3 = view;
                    final ChallengeFilterBlock challengeFilterBlock = this;
                    TimonTransmit.android_animation_Animator_addListener(animatorSet5, new AnimatorListenerAdapter() { // from class: X.08JL
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (!z2) {
                                view3.setVisibility(8);
                                AnimatorSet animatorSet6 = challengeFilterBlock.LJFF;
                                if (animatorSet6 != null) {
                                    animatorSet6.removeAllListeners();
                                }
                                AnimatorSet animatorSet7 = challengeFilterBlock.LJFF;
                                if (animatorSet7 != null) {
                                    animatorSet7.cancel();
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(challengeFilterBlock.LIZIZ());
                            }
                        }
                    });
                }
                AnimatorSet animatorSet6 = this.LJFF;
                if (animatorSet6 != null) {
                    animatorSet6.start();
                }
            }
        });
    }

    public static boolean LIZLLL(MotionEvent motionEvent, View view) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[0];
        int measuredWidth = view.getMeasuredWidth() + i;
        int i2 = iArr[1];
        int measuredHeight = view.getMeasuredHeight() + i2;
        if (motionEvent.getRawX() < i || motionEvent.getRawX() > measuredWidth || motionEvent.getRawY() < i2 || motionEvent.getRawY() > measuredHeight) {
            return false;
        }
        return true;
    }
}
