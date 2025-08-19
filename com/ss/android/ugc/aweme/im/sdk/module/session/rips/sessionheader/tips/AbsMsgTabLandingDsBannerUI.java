package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C1181804d3;
import X.C14PK;
import X.C969810bEe;
import X.InterfaceC1728110uxi;
import X.InterpolatorC827910WTa;
import Y.AUListenerS20S0101000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLandingDSBannerSettings;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.LandingDsBannerManager;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes37.dex */
public abstract class AbsMsgTabLandingDsBannerUI extends RipsUI<MsgTabLandingDsBannerLogic, C969810bEe> {
    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C969810bEe initialState() {
        return new C969810bEe(false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.AbsMsgTabLandingDsBannerUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C969810bEe) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(422)).observe(getLifecycleOwner(), new C1181804d3(new ALambdaS925S0100000_41(this, 51)));
    }

    public final void showWithAnimation() {
        if (!LandingDsBannerManager.LIZIZ()) {
            return;
        }
        int i = LandingDsBannerManager.LIZ().getInt("key_cur_show_time", 0);
        if (i >= ((C14PK) ImLandingDSBannerSettings.LIZIZ.getValue()).LIZLLL()) {
            LandingDsBannerManager.LIZLLL();
        } else {
            LandingDsBannerManager.LIZ().storeInt("key_cur_show_time", i + 1);
        }
        LandingDsBannerManager.LIZJ("show", "");
    }

    public final void dismissWithAnimation() {
        final View myView = getMyView();
        if (myView.getHeight() > 0) {
            int height = myView.getHeight();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(height, 0.0f);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.32f, 0.94f, 0.6f, 1.0f));
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(height, myView, 18));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03kZ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    myView.setVisibility(8);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    myView.setAlpha(0.0f);
                    myView.getLayoutParams().height = 0;
                    myView.setVisibility(8);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    myView.setAlpha(1.0f);
                    myView.setVisibility(0);
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsMsgTabLandingDsBannerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.AbsMsgTabLandingDsBannerUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C969810bEe) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1181804d3(new ALambdaS925S0100000_41(this, 52)));
    }
}
