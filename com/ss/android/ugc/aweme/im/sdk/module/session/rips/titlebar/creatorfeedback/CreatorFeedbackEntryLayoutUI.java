package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creatorfeedback;

import X.C0UU2;
import X.C1720520ulT;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C515010K1o;
import X.InterfaceC1728110uxi;
import Y.AUListenerS213S0200000_12;
import Y.AUListenerS228S0200000_36;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class CreatorFeedbackEntryLayoutUI extends RipsUI<CreatorFeedbackLogic, C0UU2> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public final Context mContext;
    public AppCompatImageView mCreatorFeedbackEntranceIcon;
    public FrameLayout mCreatorFeedbackEntranceLayout;
    public DuxTextView mCreatorFeedbackEntranceText;
    public LinearLayout mCreatorFeedbackEntranceTextLinear;
    public View mViewBgPrimary;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1853;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UU2 initialState() {
        return new C0UU2(false);
    }

    private final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CreatorFeedbackEntryLayoutUI.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void showTextStartAnimation() {
        ViewGroup.LayoutParams layoutParams;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(UnitUtils.dp2px(92.0d), 0);
        valueAnimatorOfInt.setDuration(600L);
        View view = this.mViewBgPrimary;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams2, "getLayoutParams(...)");
        valueAnimatorOfInt.addUpdateListener(new AUListenerS228S0200000_36(layoutParams2, this, 7));
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(UnitUtils.dp2px(92.0d), 0);
        valueAnimatorOfInt2.setDuration(600L);
        AppCompatImageView appCompatImageView = this.mCreatorFeedbackEntranceIcon;
        if (appCompatImageView != null) {
            layoutParams = appCompatImageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS213S0200000_12((FrameLayout.LayoutParams) layoutParams, this, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new Animator.AnimatorListener() { // from class: X.0yXh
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
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.a.mViewBgPrimary;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LinearLayout linearLayout = this.a.mCreatorFeedbackEntranceTextLinear;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                View view2 = this.a.mViewBgPrimary;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
        });
        DuxTextView duxTextView = this.mCreatorFeedbackEntranceText;
        if (duxTextView != null && (objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxTextView, "alpha", 0.0f, 1.0f)) != null) {
            objectAnimatorOfFloat.setDuration(300L);
            LinearLayout linearLayout = this.mCreatorFeedbackEntranceTextLinear;
            if (linearLayout != null && (objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout, "alpha", 0.0f, 1.0f)) != null) {
                objectAnimatorOfFloat2.setDuration(600L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2, objectAnimatorOfFloat, objectAnimatorOfFloat2);
                animatorSet.start();
            }
        }
    }

    public final void showCreatorFeedbackEntranceText() {
        ViewGroup.LayoutParams layoutParams;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        LinearLayout linearLayout = this.mCreatorFeedbackEntranceTextLinear;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        showTextStartAnimation();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, UnitUtils.dp2px(92.0d));
        valueAnimatorOfInt.setDuration(600L);
        View view = this.mViewBgPrimary;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams2, "getLayoutParams(...)");
        valueAnimatorOfInt.addUpdateListener(new AUListenerS228S0200000_36(layoutParams2, this, 6));
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, UnitUtils.dp2px(92.0d));
        valueAnimatorOfInt2.setDuration(600L);
        AppCompatImageView appCompatImageView = this.mCreatorFeedbackEntranceIcon;
        if (appCompatImageView != null) {
            layoutParams = appCompatImageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS213S0200000_12((FrameLayout.LayoutParams) layoutParams, this, 0));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new Animator.AnimatorListener() { // from class: X.0yXg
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
                View view2 = this.a.mViewBgPrimary;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.a.mViewBgPrimary;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                LinearLayout linearLayout2 = this.a.mCreatorFeedbackEntranceTextLinear;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
            }
        });
        DuxTextView duxTextView = this.mCreatorFeedbackEntranceText;
        if (duxTextView != null && (objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxTextView, "alpha", 1.0f, 0.0f)) != null) {
            objectAnimatorOfFloat.setDuration(300L);
            LinearLayout linearLayout2 = this.mCreatorFeedbackEntranceTextLinear;
            if (linearLayout2 != null && (objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout2, "alpha", 1.0f, 0.0f)) != null) {
                objectAnimatorOfFloat2.setDuration(600L);
                final AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2, objectAnimatorOfFloat, objectAnimatorOfFloat2);
                FrameLayout frameLayout = this.mCreatorFeedbackEntranceLayout;
                if (frameLayout != null) {
                    TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.0lB3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            animatorSet.start();
                        }
                    }, 5000L);
                }
                String string = this.mContext.getString(R.string.__res_0x7f113e16);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "chat");
                c1849320y7D.LJJIFFI("content_detail", string);
                C1866710yZG.LJFF("feedback_to_fans_icon_show", c1849320y7D.builder());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreatorFeedbackEntryLayoutUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.mContext = (Context) getInjectionAware().get(Context.class, null);
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.mCreatorFeedbackEntranceLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.oat);
        this.mCreatorFeedbackEntranceTextLinear = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.oul);
        this.mViewBgPrimary = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._4ml_res_0x7f0ac6a4);
        this.mCreatorFeedbackEntranceIcon = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.mt_);
        this.mCreatorFeedbackEntranceText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._12r_res_0x7f0ab646);
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZIZ(this.mViewBgPrimary);
        FrameLayout frameLayout = this.mCreatorFeedbackEntranceLayout;
        if (frameLayout != null) {
            ViewExtensionKt.LIZJ(frameLayout, new ALambdaS926S0100000_42(this, 278));
        }
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C515010K1o(new ALambdaS920S0100000_36(this, 320)));
    }
}
