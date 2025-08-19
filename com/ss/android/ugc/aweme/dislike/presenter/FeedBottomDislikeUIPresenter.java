package com.ss.android.ugc.aweme.dislike.presenter;

import X.C395201Yt;
import X.C942450aWW;
import X.InterpolatorC836940Wld;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dislike.FeedDislikeHelperKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS166S0101000_22;
import kotlin.jvm.internal.ALambdaS72S0201000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class FeedBottomDislikeUIPresenter extends FeedKtAsyncPresenter {
    public Aweme r;
    public final String q = "dislike_bottom_bar";
    public int s = -1;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        if (!Intrinsics.areEqual(this.r, LJJIZ().getAweme())) {
            getQuery().LJJ(new ALambdaS166S0101000_22(this, LJJIZ().mFeedContext.feedDataContext().getCurrentPosition(), 17));
        }
        this.r = LJJIZ().mFeedContext.feedDataContext().getCurrentItem();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        this.r = LJJIZ().mFeedContext.feedDataContext().getCurrentItem();
        this.s = LJJIZ().mFeedContext.feedDataContext().getCurrentPosition();
    }

    public final void LJJJJLI() {
        Aweme aweme = LJJIZ().getAweme();
        if (aweme == null) {
            return;
        }
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        Lazy lazy = FeedDislikeHelperKt.LIZ;
        FeedDislikeHelperKt.LIZJ.add(aid);
        View viewLJJIJIL = getQuery().LJIJJLI().LJJIJIL();
        ObjectAnimator duration = ObjectAnimator.ofFloat(viewLJJIJIL, "alpha", 1.0f, 0.0f).setDuration(200L);
        duration.setInterpolator(new InterpolatorC836940Wld(0.3f, 0.0f, 0.9f, 0.6f));
        int i = viewLJJIJIL.getLayoutParams().height;
        ValueAnimator duration2 = ValueAnimator.ofInt(viewLJJIJIL.getHeight(), 0).setDuration(330L);
        duration2.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.1f, 1.0f));
        duration2.addUpdateListener(new AUListenerS189S0100000_1(viewLJJIJIL, 118));
        ValueAnimator duration3 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(100L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(duration3).with(duration).before(duration2);
        final ALambdaS72S0201000_22 aLambdaS72S0201000_22 = new ALambdaS72S0201000_22(this, viewLJJIJIL, i, 2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.07us
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                aLambdaS72S0201000_22.invoke(animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                aLambdaS72S0201000_22.invoke(animator);
            }
        });
        animatorSet.start();
        if (!FeedDislikeHelperKt.LIZIZ(aweme)) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("group_id", aweme.getAid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_dislike_bottom_bar", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dislike.presenter.FeedBottomDislikeUIPresenter", "com.ss.android.ugc.aweme.dislike.presenter.FeedBottomDislikeUIPresenter", "onDislikeCanceled", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.b_o_res_0x7f0a1307);
        if (FeedDislikeHelperKt.LIZIZ(LJJIZ().getAweme())) {
            String strOptString = C395201Yt.LIZ().optString("dislike_bar_text", "内容怎么样？");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            asyncQueryLJIIJ.LJJIII(strOptString);
        } else {
            String strLJ = C942450aWW.LIZ.LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            asyncQueryLJIIJ.LJJIII(strLJ);
        }
        asyncQueryLJIIJ.LJJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.ConstTextInverse));
        AsyncQuery asyncQueryLJIIJ2 = getQuery().LJIIJ(R.id.b54);
        if (FeedDislikeHelperKt.LIZIZ(LJJIZ().getAweme())) {
            String strOptString2 = C395201Yt.LIZ().optString("dislike_action_button_text", "不感兴趣");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            asyncQueryLJIIJ2.LJJIII(strOptString2);
        } else {
            asyncQueryLJIIJ2.LJJIII(C942450aWW.LIZ.LJFF());
        }
        AsyncQuery asyncQueryLJIIJ3 = getQuery().LJIIJ(R.id.b50);
        if (FeedDislikeHelperKt.LIZIZ(LJJIZ().getAweme())) {
            String strOptString3 = C395201Yt.LIZ().optString("cancel_button_text", "还不错");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            asyncQueryLJIIJ3.LJJIII(strOptString3);
        } else {
            asyncQueryLJIIJ3.LJJIII(C942450aWW.LIZ.LIZ());
        }
        asyncQueryLJIIJ3.LJFF(new ACListenerS40S0100000_2(this, 1896));
        getQuery().LJIIJ(R.id.b5u).LJFF(new ACListenerS40S0100000_2(this, 1897));
    }
}
