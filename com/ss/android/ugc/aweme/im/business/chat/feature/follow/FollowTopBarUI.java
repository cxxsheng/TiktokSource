package com.ss.android.ugc.aweme.im.business.chat.feature.follow;

import X.C0K04;
import X.C1435805cv;
import X.C1720800ulv;
import X.C1740710vI2;
import X.C1857810yKu;
import X.C1865790yXm;
import X.InterfaceC1728110uxi;
import Y.ACListenerS50S0100000_13;
import Y.AUListenerS31S0101000_36;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.common.utils.UExKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.BackGroundType;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.CoverOffsetServiceLogic;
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
public final class FollowTopBarUI extends TopBarUI<FollowTopBarLogic, C1857810yKu> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public View closeView;
    public final ReadOnlyProperty coverOffsetServiceLogic$delegate;
    public View followBar;
    public Drawable followBarBg;
    public DmtTextView followGuideInfoView;
    public TextView followView;
    public boolean isIncentiveCase;
    public View.OnClickListener onClickListener;
    public final int topHeight;

    private final int getClickableDrawableResId(boolean z) {
        return R.drawable.im_btn_bg_clickable;
    }

    private final int getClickableTextColor(boolean z) {
        return R.color.ConstTextInverse;
    }

    private final int getClickedDrawableResId(boolean z) {
        return R.drawable.im_btn_bg_clicked;
    }

    private final int getClickedTextColor(boolean z) {
        return R.color.TextSecondary;
    }

    private final int getFollowViewUnFollowText(int i) {
        return i == 1 ? R.string.__res_0x7f113fec : R.string.__res_0x7f113fea;
    }

    private final void optionAnimIfNeed(Animator animator, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1cf2;
    }

    public final void onBarShow(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final int generateViewHeight() {
        return this.topHeight;
    }

    private final void setAccessibilityDelegate() {
        updateFollowViewAccessibilityDelegate();
        updateCloseViewAccessibilityDelegate();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI
    public int getBgResourceType() {
        return BackGroundType.RESOURCE.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1857810yKu initialState() {
        return new C1857810yKu(0);
    }

    private final void initAlphaAnimations() {
        TextView textView = this.followView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followView");
            textView = null;
        }
        C1720800ulv.LIZIZ(textView);
    }

    private final void obtainClickHandle() {
        if (this.onClickListener == null) {
            this.onClickListener = new ACListenerS50S0100000_13(this, 110);
        }
    }

    public final CoverOffsetServiceLogic getCoverOffsetServiceLogic() {
        return (CoverOffsetServiceLogic) this.coverOffsetServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FollowTopBarUI.class, "coverOffsetServiceLogic", "getCoverOffsetServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/CoverOffsetServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void initListeners() {
        obtainClickHandle();
        TextView textView = this.followView;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followView");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this.onClickListener);
        View view2 = this.closeView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeView");
        } else {
            view = view2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this.onClickListener);
    }

    private final void updateCloseViewAccessibilityDelegate() {
        View view = this.closeView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeView");
            view = null;
        }
        if (view.getContentDescription() != null) {
            View view3 = this.closeView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeView");
                view3 = null;
            }
            View view4 = this.closeView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeView");
            } else {
                view2 = view4;
            }
            C1435805cv.LIZJ(view3, view2.getContentDescription().toString());
        }
    }

    private final void updateFollowViewAccessibilityDelegate() {
        TextView textView = this.followView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followView");
            textView = null;
        }
        if (textView.getText() != null) {
            TextView textView3 = this.followView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followView");
                textView3 = null;
            }
            TextView textView4 = this.followView;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followView");
            } else {
                textView2 = textView4;
            }
            C1435805cv.LIZJ(textView3, textView2.getText().toString());
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1857810yKu) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(323)).observe(getLifecycleOwner(), new C0K04(new ALambdaS920S0100000_36(this, 109)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowTopBarUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.topHeight = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 66.0f);
        this.coverOffsetServiceLogic$delegate = getInjectionAware().LJI(this, CoverOffsetServiceLogic.class, null);
    }

    public final void animateView(boolean z) {
        final int iGenerateViewHeight = generateViewHeight();
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, iGenerateViewHeight);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS31S0101000_36(this, iGenerateViewHeight, 0));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0yKv
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    View view = this.a.followBar;
                    View view2 = null;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followBar");
                        view = null;
                    }
                    view.setAlpha(0.0f);
                    View view3 = this.a.followBar;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followBar");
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
                    View view = this.a.followBar;
                    View view2 = null;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followBar");
                        view = null;
                    }
                    view.setAlpha(1.0f);
                    View view3 = this.a.followBar;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followBar");
                        view3 = null;
                    }
                    view3.getLayoutParams().height = iGenerateViewHeight;
                    CoverOffsetServiceLogic coverOffsetServiceLogic = this.a.getCoverOffsetServiceLogic();
                    if (coverOffsetServiceLogic != null && (mutableLiveData = coverOffsetServiceLogic.c) != null) {
                        mutableLiveData.setValue(Integer.valueOf(iGenerateViewHeight));
                    }
                    View view4 = this.a.followBar;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followBar");
                    } else {
                        view2 = view4;
                    }
                    view2.requestLayout();
                    ((FollowTopBarLogic) this.a.getLogic()).followBarShow();
                    this.a.onBarShow(true);
                }
            });
            optionAnimIfNeed(valueAnimatorOfFloat, true);
            C1857810yKu c1857810yKu = (C1857810yKu) getUiState().getValue();
            if (c1857810yKu != null && c1857810yKu.f) {
                ((FollowTopBarLogic) getLogic()).logIncentiveTopBarEvent("show", "follow_and_open");
            }
            valueAnimatorOfFloat.start();
            return;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(iGenerateViewHeight, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS31S0101000_36(this, iGenerateViewHeight, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0yKw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                View view = this.a.followBar;
                View view2 = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followBar");
                    view = null;
                }
                view.setAlpha(1.0f);
                View view3 = this.a.followBar;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followBar");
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
                View view = this.a.followBar;
                View view2 = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followBar");
                    view = null;
                }
                view.setAlpha(0.0f);
                View view3 = this.a.followBar;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followBar");
                    view3 = null;
                }
                view3.getLayoutParams().height = 0;
                CoverOffsetServiceLogic coverOffsetServiceLogic = this.a.getCoverOffsetServiceLogic();
                if (coverOffsetServiceLogic != null && (mutableLiveData = coverOffsetServiceLogic.c) != null) {
                    mutableLiveData.setValue(0);
                }
                View view4 = this.a.followBar;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followBar");
                } else {
                    view2 = view4;
                }
                view2.setVisibility(8);
                EventBusWrapper.post(new C1719970uka());
                this.a.onBarShow(false);
            }
        });
        optionAnimIfNeed(valueAnimatorOfFloat2, false);
        valueAnimatorOfFloat2.start();
    }

    public final void changeUIbyIncentive(boolean z) {
        DmtTextView dmtTextView = null;
        if (z) {
            TextView textView = this.followView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followView");
                textView = null;
            }
            textView.setTextSize(13.0f);
            View view = this.followBar;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followBar");
                view = null;
            }
            IMViewExtKt.LIZIZ(view, UExKt.LIZIZ(60));
            DmtTextView dmtTextView2 = this.followGuideInfoView;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followGuideInfoView");
                dmtTextView2 = null;
            }
            dmtTextView2.setTextSize(14.0f);
            DmtTextView dmtTextView3 = this.followGuideInfoView;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followGuideInfoView");
            } else {
                dmtTextView = dmtTextView3;
            }
            IMExtKt.LJIIL(UExKt.LIZIZ(9), dmtTextView);
            return;
        }
        TextView textView2 = this.followView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followView");
            textView2 = null;
        }
        textView2.setTextSize(14.0f);
        View view2 = this.followBar;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followBar");
            view2 = null;
        }
        IMViewExtKt.LIZIZ(view2, UExKt.LIZIZ(66));
        DmtTextView dmtTextView4 = this.followGuideInfoView;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followGuideInfoView");
            dmtTextView4 = null;
        }
        dmtTextView4.setTextSize(14.0f);
        DmtTextView dmtTextView5 = this.followGuideInfoView;
        if (dmtTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followGuideInfoView");
        } else {
            dmtTextView = dmtTextView5;
        }
        IMExtKt.LJIIL(UExKt.LIZIZ(12), dmtTextView);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jc1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.followBar = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jbq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.followView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jch);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
        this.followGuideInfoView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.cjk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.closeView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view = this.followBar;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followBar");
            view = null;
        }
        this.followBarBg = view.getBackground();
        initListeners();
        initAlphaAnimations();
        setAccessibilityDelegate();
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K04(new ALambdaS920S0100000_36(this, 110)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarUI.onViewCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1857810yKu) obj).b);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K04(new ALambdaS920S0100000_36(this, 111)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarUI.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1857810yKu) obj).f);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K04(new ALambdaS920S0100000_36(this, 112)));
    }

    public final void moveToState(int i, int i2) {
        boolean zLJIILJJIL = C1865790yXm.LJIILJJIL();
        int clickedDrawableResId = getClickedDrawableResId(zLJIILJJIL);
        int clickedTextColor = getClickedTextColor(zLJIILJJIL);
        int clickableDrawableResId = getClickableDrawableResId(zLJIILJJIL);
        int clickableTextColor = getClickableTextColor(zLJIILJJIL);
        TextView textView = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    TextView textView2 = this.followView;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followView");
                        textView2 = null;
                    }
                    textView2.setText(getFollowViewUnFollowText(i2));
                    TextView textView3 = this.followView;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followView");
                        textView3 = null;
                    }
                    textView3.setBackground(C1740710vI2.LIZIZ().getResources().getDrawable(clickableDrawableResId));
                    TextView textView4 = this.followView;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followView");
                    } else {
                        textView = textView4;
                    }
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1740710vI2.LIZIZ().getResources(), clickableTextColor));
                } else {
                    TextView textView5 = this.followView;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followView");
                        textView5 = null;
                    }
                    textView5.setText(R.string.__res_0x7f113fff);
                    TextView textView6 = this.followView;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followView");
                        textView6 = null;
                    }
                    textView6.setBackground(C1740710vI2.LIZIZ().getResources().getDrawable(clickedDrawableResId));
                    TextView textView7 = this.followView;
                    if (textView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followView");
                    } else {
                        textView = textView7;
                    }
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1740710vI2.LIZIZ().getResources(), clickedTextColor));
                }
            } else {
                TextView textView8 = this.followView;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followView");
                    textView8 = null;
                }
                textView8.setText(R.string.__res_0x7f114002);
                TextView textView9 = this.followView;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followView");
                    textView9 = null;
                }
                textView9.setBackground(C1740710vI2.LIZIZ().getResources().getDrawable(clickedDrawableResId));
                TextView textView10 = this.followView;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followView");
                } else {
                    textView = textView10;
                }
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1740710vI2.LIZIZ().getResources(), clickedTextColor));
            }
        } else {
            if (i2 >= 0) {
                if (i2 == 1) {
                    TextView textView11 = this.followView;
                    if (textView11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followView");
                        textView11 = null;
                    }
                    textView11.setText(R.string.__res_0x7f114002);
                } else {
                    TextView textView12 = this.followView;
                    if (textView12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followView");
                        textView12 = null;
                    }
                    textView12.setText(R.string.__res_0x7f114001);
                }
            } else {
                TextView textView13 = this.followView;
                if (textView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followView");
                    textView13 = null;
                }
                textView13.setText(R.string.__res_0x7f114001);
            }
            TextView textView14 = this.followView;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followView");
                textView14 = null;
            }
            textView14.setBackground(C1740710vI2.LIZIZ().getResources().getDrawable(clickedDrawableResId));
            TextView textView15 = this.followView;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followView");
            } else {
                textView = textView15;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1740710vI2.LIZIZ().getResources(), clickedTextColor));
        }
        updateFollowViewAccessibilityDelegate();
    }
}
