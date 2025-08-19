package com.ss.android.ugc.aweme.im.format.rips.title.follow;

import X.C1708630uSI;
import X.C2287808r3;
import X.C902903Ya;
import X.InterfaceC1728110uxi;
import X.InterpolatorC300840Bjz;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS88S0200000_34;
import Y.AUListenerS227S0200000_34;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class FormatTitleFollowUI extends RipsUI<FormatTitleFollowLogic, C1708630uSI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public ConstraintLayout followContainer;
    public ConstraintLayout followRequestingView;
    public final int followRequestingWidth;
    public final int followWidth;
    public ImageView followedView;
    public ConstraintLayout unfollowView;
    public final int unfollowWidth;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1256;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708630uSI initialState() {
        return new C1708630uSI(0);
    }

    private final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatTitleFollowLogic provideLogic() {
        return new FormatTitleFollowLogic(getInjectionAware());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatTitleFollowUI.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final void changeToRequesting() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        getMyView().setVisibility(0);
        ConstraintLayout constraintLayout = this.followContainer;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followContainer");
            constraintLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.width = this.followRequestingWidth;
            ConstraintLayout constraintLayout3 = this.followContainer;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followContainer");
                constraintLayout3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout3, marginLayoutParams);
        }
        ImageView imageView = this.followedView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followedView");
            imageView = null;
        }
        imageView.setVisibility(8);
        ConstraintLayout constraintLayout4 = this.unfollowView;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unfollowView");
            constraintLayout4 = null;
        }
        constraintLayout4.setVisibility(8);
        ConstraintLayout constraintLayout5 = this.followRequestingView;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followRequestingView");
            constraintLayout5 = null;
        }
        constraintLayout5.setVisibility(0);
        ConstraintLayout constraintLayout6 = this.followContainer;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followContainer");
        } else {
            constraintLayout2 = constraintLayout6;
        }
        constraintLayout2.setBackground(new ColorDrawable(0));
        TimonTransmit.android_view_View_postDelayed(getMyView(), new Runnable() { // from class: X.0uSK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getMyView().setVisibility(8);
            }
        }, PageSessionHandleDelay.DEFAULT);
    }

    public final void changeToUnFollow() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        getMyView().setVisibility(0);
        ConstraintLayout constraintLayout = this.followContainer;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followContainer");
            constraintLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.width = this.unfollowWidth;
            ConstraintLayout constraintLayout3 = this.followContainer;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followContainer");
                constraintLayout3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout3, marginLayoutParams);
        }
        ImageView imageView = this.followedView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followedView");
            imageView = null;
        }
        imageView.setVisibility(8);
        ConstraintLayout constraintLayout4 = this.unfollowView;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unfollowView");
            constraintLayout4 = null;
        }
        constraintLayout4.setVisibility(0);
        ConstraintLayout constraintLayout5 = this.unfollowView;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unfollowView");
            constraintLayout5 = null;
        }
        constraintLayout5.setAlpha(1.0f);
        ConstraintLayout constraintLayout6 = this.followRequestingView;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followRequestingView");
            constraintLayout6 = null;
        }
        constraintLayout6.setVisibility(8);
        ConstraintLayout constraintLayout7 = this.followContainer;
        if (constraintLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followContainer");
        } else {
            constraintLayout2 = constraintLayout7;
        }
        constraintLayout2.setBackground(getMyView().getContext().getDrawable(R.drawable.__res_0x7f08208b));
    }

    public final void startFollowAnim() {
        ConstraintLayout.LayoutParams layoutParams;
        ConstraintLayout constraintLayout = this.followRequestingView;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followRequestingView");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(8);
        ConstraintLayout constraintLayout3 = this.followContainer;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followContainer");
            constraintLayout3 = null;
        }
        constraintLayout3.setBackground(getMyView().getContext().getDrawable(R.drawable.__res_0x7f08208b));
        ConstraintLayout constraintLayout4 = this.followContainer;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followContainer");
            constraintLayout4 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = constraintLayout4.getLayoutParams();
        if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.unfollowWidth, this.followWidth);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(new InterpolatorC300840Bjz(0.25f, 0.1f, 0.25f, 1.0f));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS227S0200000_34(layoutParams, this, 1));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        C902903Ya.LIZ(valueAnimatorOfInt, new ALambdaS918S0100000_34(this, 738));
        ImageView imageView = this.followedView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followedView");
            imageView = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.25f, 0.1f, 0.25f, 1.0f));
        ConstraintLayout constraintLayout5 = this.unfollowView;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unfollowView");
        } else {
            constraintLayout2 = constraintLayout5;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(constraintLayout2, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(100L);
        objectAnimatorOfFloat2.setInterpolator(new InterpolatorC300840Bjz(0.25f, 0.1f, 0.25f, 1.0f));
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        C902903Ya.LIZ(objectAnimatorOfFloat2, new ALambdaS507S0200000_34(this, objectAnimatorOfFloat, 94));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat2, valueAnimatorOfInt);
        animatorSet.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatTitleFollowUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.unfollowWidth = DuxUnitExtensionKt.dp2px(40);
        this.followRequestingWidth = DuxUnitExtensionKt.dp2px(46);
        this.followWidth = DuxUnitExtensionKt.dp2px(24);
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._3hu_res_0x7f0abf92);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.unfollowView = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.m27);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.followedView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.m25);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.followContainer = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._1___res_0x7f0ab814);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.followRequestingView = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ConstraintLayout constraintLayout = this.followContainer;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followContainer");
            constraintLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS18S0200000_4(constraintLayout, this, 191));
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2287808r3(new ALambdaS507S0200000_34(this, myView, 93)));
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS88S0200000_34(myView, this, 8));
        }
    }
}
