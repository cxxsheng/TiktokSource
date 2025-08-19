package com.ss.android.ugc.aweme.rewarded_ad.draw.v1.presenter;

import X.C1041103vS;
import X.C835070Wic;
import X.C919303bo;
import Y.AUListenerS25S0101000_20;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DrawPendantExtendPresenter extends QPresenter {
    public final float a;
    public ViewGroup b;
    public ViewGroup c;
    public TextView d;
    public TextView e;
    public AnimatorSet f;
    public AnimatorSet g;
    public boolean h;

    public final ViewGroup T() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("leftExtendLayout");
        return null;
    }

    public final ViewGroup U() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("leftLayout");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.g;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
    }

    public DrawPendantExtendPresenter(float f) {
        this.a = f;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.gi6).view();
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.b = viewGroup;
        ViewGroup viewGroup2 = (ViewGroup) getQuery().find(R.id.obh).view();
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.c = viewGroup2;
        TextView textView = (TextView) getQuery().find(R.id.gi7).view();
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.d = textView;
        TextView textView2 = (TextView) getQuery().find(R.id.gi5).view();
        Intrinsics.checkNotNullParameter(textView2, "<set-?>");
        this.e = textView2;
        FragmentActivity activity = getQContext().activity();
        Intrinsics.checkNotNullParameter(activity, "activity");
        ((C835070Wic) ViewModelProviders.of(activity).get(C835070Wic.class)).a.observe(getQContext().activity(), new C919303bo(new ALambdaS904S0100000_20(this, 288)));
        FragmentActivity activity2 = getQContext().activity();
        Intrinsics.checkNotNullParameter(activity2, "activity");
        ((C835070Wic) ViewModelProviders.of(activity2).get(C835070Wic.class)).b.observe(getQContext().activity(), new Observer() { // from class: com.ss.android.ugc.aweme.rewarded_ad.draw.v1.presenter.DrawPendantExtendPresenter.onBind.2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                final DrawPendantExtendPresenter drawPendantExtendPresenter = DrawPendantExtendPresenter.this;
                if (!drawPendantExtendPresenter.h) {
                    drawPendantExtendPresenter.h = true;
                    final ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(drawPendantExtendPresenter, 645);
                    drawPendantExtendPresenter.U().setVisibility(8);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(drawPendantExtendPresenter.U(), "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat.setDuration(200L);
                    objectAnimatorOfFloat.setStartDelay(400L);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Wie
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
                            drawPendantExtendPresenter.U().setVisibility(0);
                        }
                    });
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    int iDip2Px = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 48.0f);
                    int iDip2Px2 = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), drawPendantExtendPresenter.a);
                    View view = drawPendantExtendPresenter.getQuery().view();
                    while (!(view instanceof C1041103vS)) {
                        Object parent = view.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                        view = (View) parent;
                    }
                    int width = view.getWidth();
                    ValueAnimator duration = ValueAnimator.ofInt(iDip2Px, iDip2Px2).setDuration(400L);
                    Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                    duration.addUpdateListener(new AUListenerS25S0101000_20(drawPendantExtendPresenter, width, 5));
                    TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0Wig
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
                        }
                    });
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(duration, objectAnimatorOfFloat);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    drawPendantExtendPresenter.f = animatorSet2;
                    animatorSet2.playSequentially(animatorSet);
                    AnimatorSet animatorSet3 = drawPendantExtendPresenter.f;
                    if (animatorSet3 != null) {
                        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.04YQ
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
                                Function0<Unit> function0 = aLambdaS851S0100000_20;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                            }
                        });
                    }
                    AnimatorSet animatorSet4 = drawPendantExtendPresenter.f;
                    if (animatorSet4 != null) {
                        animatorSet4.start();
                    }
                }
            }
        });
    }
}
