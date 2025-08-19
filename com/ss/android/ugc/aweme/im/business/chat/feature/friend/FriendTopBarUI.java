package com.ss.android.ugc.aweme.im.business.chat.feature.friend;

import X.C0FEA;
import X.C1435805cv;
import X.C1720800ulv;
import X.C1740710vI2;
import X.C1857860yKz;
import X.C2286208qn;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import Y.AUListenerS31S0101000_36;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.feature.friend.FriendTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.BackGroundType;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.CoverOffsetServiceLogic;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class FriendTopBarUI extends TopBarUI<FriendTopBarLogic, C1857860yKz> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public View closeView;
    public final ReadOnlyProperty coverOffsetServiceLogic$delegate;
    public Drawable followBarBg;
    public View friendBar;
    public ImageView friendBarIconView;
    public DmtTextView friendBtnDesView;
    public View friendBtnView;
    public DmtTextView friendDesView;
    public final int topHeight;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1cf3;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final int generateViewHeight() {
        return this.topHeight;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI
    public int getBgResourceType() {
        return BackGroundType.RESOURCE.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1857860yKz initialState() {
        return new C1857860yKz(false, false);
    }

    private final void initAlphaAnimations() {
        View view = this.friendBtnView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendBtnView");
            view = null;
        }
        C1720800ulv.LIZIZ(view);
    }

    public final CoverOffsetServiceLogic getCoverOffsetServiceLogic() {
        return (CoverOffsetServiceLogic) this.coverOffsetServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FriendTopBarUI.class, "coverOffsetServiceLogic", "getCoverOffsetServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/CoverOffsetServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void initListeners() {
        View view = this.friendBtnView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendBtnView");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 311));
        View view3 = this.closeView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeView");
        } else {
            view2 = view3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS42S0100000_4(this, 312));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.friend.FriendTopBarUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1857860yKz) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(324)).observe(getLifecycleOwner(), new C2286208qn(new ALambdaS920S0100000_36(this, 115)));
    }

    private final void setAccessibilityDelegate() {
        DmtTextView dmtTextView = this.friendBtnDesView;
        View view = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendBtnDesView");
            dmtTextView = null;
        }
        if (dmtTextView.getText() != null) {
            View view2 = this.friendBtnView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendBtnView");
                view2 = null;
            }
            DmtTextView dmtTextView2 = this.friendBtnDesView;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendBtnDesView");
                dmtTextView2 = null;
            }
            C1435805cv.LIZJ(view2, dmtTextView2.getText().toString());
        }
        View view3 = this.closeView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeView");
            view3 = null;
        }
        if (view3.getContentDescription() != null) {
            View view4 = this.closeView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeView");
                view4 = null;
            }
            View view5 = this.closeView;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeView");
            } else {
                view = view5;
            }
            C1435805cv.LIZJ(view4, view.getContentDescription().toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendTopBarUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.topHeight = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 64.0f);
        this.coverOffsetServiceLogic$delegate = getInjectionAware().LJI(this, CoverOffsetServiceLogic.class, null);
    }

    public final void animateView(boolean z) {
        final int iGenerateViewHeight = generateViewHeight();
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, iGenerateViewHeight);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS31S0101000_36(this, iGenerateViewHeight, 2));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0yKy
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    View view = this.a.friendBar;
                    View view2 = null;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("friendBar");
                        view = null;
                    }
                    view.setAlpha(0.0f);
                    View view3 = this.a.friendBar;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("friendBar");
                    } else {
                        view2 = view3;
                    }
                    view2.setVisibility(0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    MutableLiveData<Integer> mutableLiveData;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    View view = this.a.friendBar;
                    View view2 = null;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("friendBar");
                        view = null;
                    }
                    view.setAlpha(1.0f);
                    View view3 = this.a.friendBar;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("friendBar");
                        view3 = null;
                    }
                    view3.getLayoutParams().height = iGenerateViewHeight;
                    CoverOffsetServiceLogic coverOffsetServiceLogic = this.a.getCoverOffsetServiceLogic();
                    if (coverOffsetServiceLogic != null && (mutableLiveData = coverOffsetServiceLogic.c) != null) {
                        mutableLiveData.setValue(Integer.valueOf(iGenerateViewHeight));
                    }
                    View view4 = this.a.friendBar;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("friendBar");
                    } else {
                        view2 = view4;
                    }
                    view2.requestLayout();
                    ((FriendTopBarLogic) this.a.getLogic()).onBannerShow();
                }
            });
            valueAnimatorOfFloat.start();
            return;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(iGenerateViewHeight, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS31S0101000_36(this, iGenerateViewHeight, 3));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0yKx
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                View view = this.a.friendBar;
                View view2 = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("friendBar");
                    view = null;
                }
                view.setAlpha(1.0f);
                View view3 = this.a.friendBar;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("friendBar");
                } else {
                    view2 = view3;
                }
                view2.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                MutableLiveData<Integer> mutableLiveData;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                View view = this.a.friendBar;
                View view2 = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("friendBar");
                    view = null;
                }
                view.setAlpha(0.0f);
                View view3 = this.a.friendBar;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("friendBar");
                    view3 = null;
                }
                view3.getLayoutParams().height = 0;
                CoverOffsetServiceLogic coverOffsetServiceLogic = this.a.getCoverOffsetServiceLogic();
                if (coverOffsetServiceLogic != null && (mutableLiveData = coverOffsetServiceLogic.c) != null) {
                    mutableLiveData.setValue(0);
                }
                View view4 = this.a.friendBar;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("friendBar");
                } else {
                    view2 = view4;
                }
                view2.setVisibility(8);
                EventBusWrapper.post(new C1719970uka());
            }
        });
        valueAnimatorOfFloat2.start();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jk3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.friendBar = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jkz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.friendBtnView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jk1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.friendDesView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (IMExperienceOpt.LIZ(5)) {
            DmtTextView dmtTextView = this.friendDesView;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendDesView");
                dmtTextView = null;
            }
            dmtTextView.setSingleLine(false);
            dmtTextView.setMaxLines(2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jk0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.friendBtnDesView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jk2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.friendBarIconView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.cjk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.closeView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View view = this.friendBar;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendBar");
            view = null;
        }
        this.followBarBg = view.getBackground();
        initListeners();
        initAlphaAnimations();
        setAccessibilityDelegate();
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.friend.FriendTopBarUI.onViewCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1857860yKz) obj).c);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286208qn(new ALambdaS920S0100000_36(this, 116)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.friend.FriendTopBarUI.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1857860yKz) obj).b);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286208qn(new ALambdaS920S0100000_36(this, 117)));
    }

    public final void updateState(boolean z) {
        DmtTextView dmtTextView = null;
        if (z) {
            ImageView imageView = this.friendBarIconView;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendBarIconView");
                imageView = null;
            }
            imageView.setVisibility(8);
            DmtTextView dmtTextView2 = this.friendDesView;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendDesView");
                dmtTextView2 = null;
            }
            dmtTextView2.setText(C0FEA.LIZ(R.string.__res_0x7f114014));
            DmtTextView dmtTextView3 = this.friendBtnDesView;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendBtnDesView");
            } else {
                dmtTextView = dmtTextView3;
            }
            dmtTextView.setText(C0FEA.LIZ(R.string.__res_0x7f114013));
            return;
        }
        if (ZoomUtils.LJIIIZ((Context) getInjectionAware().get(Context.class, null))) {
            ImageView imageView2 = this.friendBarIconView;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendBarIconView");
                imageView2 = null;
            }
            imageView2.setVisibility(8);
            DmtTextView dmtTextView4 = this.friendDesView;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendDesView");
                dmtTextView4 = null;
            }
            dmtTextView4.setText(C0FEA.LIZ(R.string.__res_0x7f114017));
        } else {
            ImageView imageView3 = this.friendBarIconView;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendBarIconView");
                imageView3 = null;
            }
            imageView3.setVisibility(0);
            DmtTextView dmtTextView5 = this.friendDesView;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendDesView");
                dmtTextView5 = null;
            }
            dmtTextView5.setText(C0FEA.LIZ(R.string.__res_0x7f114016));
        }
        DmtTextView dmtTextView6 = this.friendBtnDesView;
        if (dmtTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendBtnDesView");
        } else {
            dmtTextView = dmtTextView6;
        }
        dmtTextView.setText(C0FEA.LIZ(R.string.__res_0x7f114015));
    }
}
