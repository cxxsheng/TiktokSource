package com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.bottomcard;

import X.C0K0N;
import X.C1721670unK;
import X.C1730280v1D;
import X.InterfaceC1728110uxi;
import X.InterfaceC1745860vQL;
import Y.AUListenerS198S0100000_13;
import Y.AUListenerS218S0100000_34;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.transition.Fade;
import androidx.transition.Slide;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.GlobalProxyLancet;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.bullet.abmock.ABImBulletHunterRefactorExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.bottomcard.BottomCardUI;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatRipsOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class BottomCardUI extends RipsUI<BottomCardLogic, C1730280v1D> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final long animateDuration;
    public InterfaceC1745860vQL bulletContainer;
    public final int cardHeightPx;
    public FrameLayout cardView;
    public final ReadOnlyProperty chatScreenSizeLogic$delegate;
    public AnimatorSet curAnimatorSet;
    public List<C1721670unK> data;
    public boolean inited;
    public final ReadOnlyProperty listApi$delegate;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final long getAnimateDuration() {
        return this.animateDuration;
    }

    public final InterfaceC1745860vQL getBulletContainer() {
        return this.bulletContainer;
    }

    public final int getCardHeightPx() {
        return this.cardHeightPx;
    }

    public final FrameLayout getCardView() {
        return this.cardView;
    }

    public final AnimatorSet getCurAnimatorSet() {
        return this.curAnimatorSet;
    }

    public final List<C1721670unK> getData() {
        return this.data;
    }

    public final boolean getInited() {
        return this.inited;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public boolean needDoFirstFrameOpt() {
        return ImEnterChatRipsOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        observeUIState();
    }

    private final ChatScreenSizeLogic getChatScreenSizeLogic() {
        return (ChatScreenSizeLogic) this.chatScreenSizeLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final ListApi getListApi() {
        return (ListApi) this.listApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    @Deprecated(message = "rips3可以不用覆写这个函数，只要相应的State有默认参数即可", replaceWith = @ReplaceWith(expression = "provideInitialState", imports = {}))
    public C1730280v1D initialState() {
        String conversationId = this.sessionInfo.getConversationId();
        Boolean bool = Boolean.FALSE;
        return new C1730280v1D(null, conversationId, bool, bool);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        if (ABImBulletHunterRefactorExp.LIZ()) {
            return R.layout.__res_0x7f0d18d9;
        }
        return R.layout.__res_0x7f0d18d8;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1730280v1D provideInitialState() {
        String conversationId = this.sessionInfo.getConversationId();
        Boolean bool = Boolean.FALSE;
        return new C1730280v1D(null, conversationId, bool, bool);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BottomCardUI.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BottomCardUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(BottomCardUI.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(BottomCardUI.class, "chatScreenSizeLogic", "getChatScreenSizeLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatScreenSizeLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.bottomcard.BottomCardUI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1730280v1D) obj).c;
            }
        }).observe(getLifecycleOwner(), new C0K0N(new ALambdaS918S0100000_34(this, 340)));
        ((LiveData) getChatScreenSizeLogic().e.getValue()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0N(new ALambdaS918S0100000_34(this, 341)));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void createBulletContainer() {
        /*
            r3 = this;
            X.0vQL r0 = r3.bulletContainer
            if (r0 == 0) goto L5
            return
        L5:
            com.ss.android.ugc.aweme.im.bullet.api.IBulletService r2 = com.ss.android.ugc.aweme.im.bullet.IMBulletService.LJIILIIL()
            android.view.View r0 = r3.getMyView()
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "IMCard"
            com.ss.android.ugc.aweme.im.bullet.api.IContainerView r1 = r2.generateBulletContainerView(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper.LIZJ()
            if (r0 == 0) goto L6e
            X.0y3O r0 = X.C1846950y3O.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeOpt.LIZ()
            if (r0 == 0) goto L6e
            r0 = 1
        L2e:
            r1.setZoom(r0)
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.bullet.api.IIMContainerView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.0vQL r1 = (X.InterfaceC1745860vQL) r1
            r3.bulletContainer = r1
            android.view.View r1 = r3.getMyView()
            r0 = 2131369211(0x7f0a1cfb, float:1.8358394E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            X.0vQL r1 = r3.bulletContainer
            java.lang.String r0 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.view.View r1 = (android.view.View) r1
            r2.addView(r1)
            X.0vQL r2 = r3.bulletContainer
            if (r2 == 0) goto L61
            com.bytedance.commerce.base.util.ScreenUtil r0 = com.bytedance.commerce.base.util.ScreenUtil.INSTANCE
            int r1 = r0.getScreenWidth()
            r0 = -1
            r2.setContainerSizeFlag(r1, r0)
        L61:
            X.0vQL r1 = r3.bulletContainer
            if (r1 == 0) goto L6d
            X.1Fpq r0 = new X.1Fpq
            r0.<init>()
            r1.setMBusinessLoadLifecycle(r0)
        L6d:
            return
        L6e:
            r0 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.bottomcard.BottomCardUI.createBulletContainer():void");
    }

    public final void setBulletContainer(InterfaceC1745860vQL interfaceC1745860vQL) {
        this.bulletContainer = interfaceC1745860vQL;
    }

    public final void setCardView(FrameLayout frameLayout) {
        this.cardView = frameLayout;
    }

    public final void setCurAnimatorSet(AnimatorSet animatorSet) {
        this.curAnimatorSet = animatorSet;
    }

    public final void setInited(boolean z) {
        this.inited = z;
    }

    public final void setData(List<C1721670unK> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.data = list;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        createBulletContainer();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomCardUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.High, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.data = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsKt.emptyList());
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.listApi$delegate = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.chatScreenSizeLogic$delegate = getInjectionAware().LJIIIZ(this, ChatScreenSizeLogic.class, null);
        this.cardHeightPx = UExKt.LIZIZ(112);
        this.animateDuration = 100L;
    }

    private final void hideWithTransition(boolean z) {
        ViewParent parent = getMyView().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionManager.LIZ((ViewGroup) parent);
        if (z) {
            final TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(new Slide(80));
            transitionSet.addTransition(new Fade());
            transitionSet.setDuration(this.animateDuration);
            transitionSet.addTarget(getMyView());
            ViewParent parent2 = getMyView().getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            TransitionManager.beginDelayedTransition((ViewGroup) parent2, transitionSet);
            getMyView().setVisibility(4);
            TimonTransmit.android_view_View_postDelayed(getMyView(), new Runnable() { // from class: X.0v1S
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewParent parent3 = this.a.getMyView().getParent();
                    Intrinsics.checkNotNull(parent3, "null cannot be cast to non-null type android.view.ViewGroup");
                    TransitionManager.LIZ((ViewGroup) parent3);
                    transitionSet.LIZJ(this.a.getMyView());
                    ViewParent parent4 = this.a.getMyView().getParent();
                    Intrinsics.checkNotNull(parent4, "null cannot be cast to non-null type android.view.ViewGroup");
                    TransitionManager.beginDelayedTransition((ViewGroup) parent4, null);
                    this.a.getMyView().setVisibility(8);
                }
            }, this.animateDuration);
            return;
        }
        getMyView().setVisibility(8);
    }

    private final void showWithTransition(boolean z) {
        ViewParent parent = getMyView().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionManager.LIZ((ViewGroup) parent);
        if (z) {
            Slide slide = new Slide(80);
            slide.setDuration(this.animateDuration);
            slide.addTarget(getMyView());
            ViewParent parent2 = getMyView().getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            TransitionManager.beginDelayedTransition((ViewGroup) parent2, slide);
            getMyView().setVisibility(0);
            TimonTransmit.android_view_View_postDelayed(getMyView(), new Runnable() { // from class: X.0v1X
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getLogic().updateInputPanelHeight();
                }
            }, this.animateDuration);
            return;
        }
        getMyView().setVisibility(0);
    }

    public final void hideWithOwnTransition(boolean z) {
        View myView = getMyView();
        Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionManager.LIZ((ViewGroup) myView);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.container);
        if (z) {
            final TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(new Slide(80));
            transitionSet.addTransition(new Fade(2));
            transitionSet.setDuration(this.animateDuration);
            transitionSet.addTarget(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            View myView2 = getMyView();
            Intrinsics.checkNotNull(myView2, "null cannot be cast to non-null type android.view.ViewGroup");
            TransitionManager.beginDelayedTransition((ViewGroup) myView2, transitionSet);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
            TimonTransmit.android_view_View_postDelayed(getMyView(), new Runnable() { // from class: X.0v1T
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View myView3 = this.a.getMyView();
                    Intrinsics.checkNotNull(myView3, "null cannot be cast to non-null type android.view.ViewGroup");
                    TransitionManager.LIZ((ViewGroup) myView3);
                    transitionSet.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    View myView4 = this.a.getMyView();
                    Intrinsics.checkNotNull(myView4, "null cannot be cast to non-null type android.view.ViewGroup");
                    TransitionManager.beginDelayedTransition((ViewGroup) myView4, null);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
            }, this.animateDuration);
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
    }

    public final void showWithOwnTransition(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.container);
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(new Slide(80));
            transitionSet.addTransition(new Fade(1));
            transitionSet.setDuration(this.animateDuration);
            transitionSet.addTarget(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            View myView = getMyView();
            Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type android.view.ViewGroup");
            TransitionManager.beginDelayedTransition((ViewGroup) myView, transitionSet);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            TimonTransmit.android_view_View_postDelayed(getMyView(), new Runnable() { // from class: X.0v1W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getLogic().updateInputPanelHeight();
                }
            }, this.animateDuration);
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
    }

    private final void hideWithAnimation(boolean z) {
        AnimatorSet animatorSet;
        if (getMyView().getVisibility() == 8) {
            return;
        }
        AnimatorSet animatorSet2 = this.curAnimatorSet;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.curAnimatorSet) != null) {
            animatorSet.end();
        }
        if (!z) {
            getMyView().setVisibility(8);
            return;
        }
        ValueAnimator.ofInt(this.cardHeightPx, 0).addUpdateListener(new AUListenerS218S0100000_34(this, 2));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(this, 6));
        View myView = getMyView();
        int i = this.cardHeightPx;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(myView, "translationY", 0.0f, i, i);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(valueAnimatorOfFloat);
        animatorSet3.playTogether(objectAnimatorOfFloat);
        this.curAnimatorSet = animatorSet3;
        AnimatorSet duration = animatorSet3.setDuration(this.animateDuration);
        if (duration != null) {
            TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0LnK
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
                    this.a.getMyView().setVisibility(8);
                }
            });
            duration.setInterpolator(new LinearInterpolator());
            duration.start();
        }
    }

    private final void showWithAnimation(boolean z) {
        AnimatorSet animatorSet;
        if (getMyView().getVisibility() == 0) {
            return;
        }
        AnimatorSet animatorSet2 = this.curAnimatorSet;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.curAnimatorSet) != null) {
            animatorSet.end();
        }
        if (!z) {
            getMyView().setVisibility(0);
            return;
        }
        ValueAnimator.ofInt(0, this.cardHeightPx).addUpdateListener(new AUListenerS198S0100000_13(this, 8));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(this, 7));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getMyView(), "translationY", this.cardHeightPx, 0.0f, 0.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(valueAnimatorOfFloat);
        animatorSet3.playTogether(objectAnimatorOfFloat);
        this.curAnimatorSet = animatorSet3;
        AnimatorSet duration = animatorSet3.setDuration(this.animateDuration);
        if (duration != null) {
            TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0v1V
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
                    this.a.getMyView().setVisibility(0);
                    this.a.getMyView().setAlpha(0.0f);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View myView = this.a.getMyView();
                    final BottomCardUI bottomCardUI = this.a;
                    TimonTransmit.android_view_View_post(myView, new Runnable() { // from class: X.0v1U
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            bottomCardUI.getLogic().updateInputPanelHeight();
                        }
                    });
                    this.a.getMyView().setAlpha(1.0f);
                }
            });
            duration.setInterpolator(new LinearInterpolator());
            duration.start();
        }
    }
}
