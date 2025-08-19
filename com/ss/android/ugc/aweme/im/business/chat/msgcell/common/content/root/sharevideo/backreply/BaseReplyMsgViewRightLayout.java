package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply;

import X.C1720800ulv;
import X.C1731680v3T;
import X.InterpolatorC827910WTa;
import Y.AUListenerS198S0100000_13;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public abstract class BaseReplyMsgViewRightLayout extends ExViewStub {
    public Message a;
    public AnimatorSet b;
    public AnimatorSet c;

    public abstract void LIZLLL();

    public void LJ() {
    }

    public abstract void onShow();

    public final void LJFF() {
        AnimatorSet animatorSet;
        LJ();
        if (getVisibility() == 0) {
            return;
        }
        AnimatorSet animatorSet2 = this.c;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.c) != null) {
            animatorSet.end();
        }
        AnimatorSet animatorSet3 = this.b;
        if (animatorSet3 != null && animatorSet3.isRunning()) {
            return;
        }
        Message message = this.a;
        Intrinsics.checkNotNull(message);
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1731680v3T.LJ(conversationId).LJIIIZ = new ALambdaS971S0100000_34(this, 32);
        onShow();
        Message message2 = this.a;
        Intrinsics.checkNotNull(message2);
        String conversationId2 = message2.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        if (C1731680v3T.LJ(conversationId2).LJIIIIZZ) {
            Message message3 = this.a;
            Intrinsics.checkNotNull(message3);
            String conversationId3 = message3.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
            C1731680v3T.LJ(conversationId3).LJIIIIZZ = false;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.32d, 0.94d, 0.6d));
            valueAnimatorOfFloat.setDuration(200L);
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0uTF
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    this.a.setVisibility(0);
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(this, 13));
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(valueAnimatorOfFloat);
            animatorSet4.setStartDelay(250L);
            this.b = animatorSet4;
            animatorSet4.start();
            return;
        }
        View parentView = getParentView();
        if (parentView != null) {
            parentView.setAlpha(1.0f);
        }
        View parentView2 = getParentView();
        if (parentView2 != null) {
            parentView2.setScaleX(1.0f);
        }
        View parentView3 = getParentView();
        if (parentView3 != null) {
            parentView3.setScaleY(1.0f);
        }
        setVisibility(0);
    }

    public BaseReplyMsgViewRightLayout(ViewStub viewStub) {
        super(viewStub);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        C1720800ulv.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k4v));
    }

    public final void LIZJ(boolean z) {
        AnimatorSet animatorSet;
        LIZLLL();
        if (getVisibility() == 8) {
            return;
        }
        AnimatorSet animatorSet2 = this.b;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.b) != null) {
            animatorSet.end();
        }
        AnimatorSet animatorSet3 = this.c;
        if (animatorSet3 != null && animatorSet3.isRunning()) {
            return;
        }
        Message message = this.a;
        Intrinsics.checkNotNull(message);
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1731680v3T.LJ(conversationId).LJIIIZ = null;
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.32d, 0.94d, 0.6d));
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(this, 12));
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0uTE
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    this.a.setVisibility(8);
                }
            });
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(valueAnimatorOfFloat);
            this.c = animatorSet4;
            animatorSet4.start();
            return;
        }
        setVisibility(8);
    }
}
