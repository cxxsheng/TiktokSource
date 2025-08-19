package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view;

import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class FeedSwipeGuideView extends LinearLayout {
    public int a;
    public AnimatorSet b;

    public final boolean LIZ() {
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null && animatorSet.isStarted()) {
            return true;
        }
        AnimatorSet animatorSet2 = this.b;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        if (this.b == null) {
            final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "translationY", 0.0f, -UnitUtils.dp2px(8));
            objectAnimatorOfFloat2.setDuration(800L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat3.setStartDelay(500L);
            objectAnimatorOfFloat3.setDuration(300L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setStartDelay(200L);
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            final AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playSequentially(objectAnimatorOfFloat, animatorSet);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0Wny
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    this.a.a++;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    RelationService relationService = RelationService.INSTANCE;
                    relationService.abService();
                    if (relationService.abService().LIZ(this.a.a)) {
                        animatorSet2.setStartDelay(800L);
                        animatorSet2.start();
                    } else {
                        this.a.animate().translationX(0.0f).translationY(0.0f).start();
                        ObjectAnimator objectAnimator = objectAnimatorOfFloat;
                        objectAnimator.setStartDelay(800L);
                        objectAnimator.start();
                    }
                }
            });
            this.b = animatorSet2;
        }
        AnimatorSet animatorSet3 = this.b;
        if (animatorSet3 != null && !animatorSet3.isStarted() && !animatorSet3.isRunning()) {
            setAlpha(0.0f);
            setVisibility(0);
            animatorSet3.start();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.gre.v.FeedSwipeGuideView", "com_ss_android_ugc_aweme_im_sdk_feed_familiar_greet_view_FeedSwipeGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedSwipeGuideView(Context context, AttributeSet attributeSet) {
        Drawable drawableLIZIZ;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1be9, this);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mv0);
        if (imageView != null && (drawableLIZIZ = RelationService.INSTANCE.getRelationUtils().LIZIZ(R.drawable.__res_0x7f082c14, R.color.__res_0x7f060096, context)) != null) {
            imageView.setImageDrawable(drawableLIZIZ);
        }
    }
}
