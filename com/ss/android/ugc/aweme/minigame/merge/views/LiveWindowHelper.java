package com.ss.android.ugc.aweme.minigame.merge.views;

import X.C0ZPA;
import X.C1363110lT0;
import Y.ACListenerS41S0200000_29;
import Y.AObjectS320S0100000_29;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.minigame.merge.views.LiveWindowLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class LiveWindowHelper extends AbsFloatViewDelegate<LiveWindowLayout> {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final Function1<LiveWindowEvent, Unit> LIZJ;
    public boolean LIZLLL;
    public final int LJ;

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate
    public final boolean canOutOfSafeAreaY() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate
    public final boolean isAttachedToEdge() {
        return getFloatView().q;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate
    public final boolean isDraggable() {
        return getFloatView().p;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate
    public final void show() {
        getFloatView().setVisibility(0);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate, com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public final void informMoveStart() {
        super.informMoveStart();
        setAttachArea(new AbsFloatViewDelegate.AttachArea(0.0f, getViewParentHeight(), C0ZPA.LIZ(this.LJ), getViewParentHeight()));
    }

    public final void LIZ() {
        if (this.LIZLLL && !getFloatView().q) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LiveWindowHelper_tempDismiss");
            transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame.merge.views.LiveWindowHelper$tempDismiss$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int width;
                    final LiveWindowLayout floatView = this.a.getFloatView();
                    final ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this.a, 571);
                    floatView.getClass();
                    if (floatView.e == LiveWindowLayout.LiveWindowStatus.RIGHT) {
                        Object parent = floatView.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                        width = ((View) parent).getWidth();
                    } else {
                        width = -floatView.getWidth();
                    }
                    final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatView, "x", width);
                    objectAnimatorOfFloat.setDuration(300L);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07sa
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
                            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler2, "LiveWindowLayout$attachToEdgeWithAnim$1_onAnimationEnd");
                            final LiveWindowLayout liveWindowLayout = floatView;
                            final Function0<Unit> function0 = aLambdaS860S0100000_29;
                            final ObjectAnimator objectAnimator = objectAnimatorOfFloat;
                            transmitHandler2.postDelayed(new Runnable() { // from class: X.0lSu
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int iLIZ;
                                    FrameLayout frameLayout = liveWindowLayout.b;
                                    if (frameLayout == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("arrowBackContainer");
                                        frameLayout = null;
                                    }
                                    frameLayout.setVisibility(0);
                                    LiveWindowLayout liveWindowLayout2 = liveWindowLayout;
                                    if (liveWindowLayout2.e == LiveWindowLayout.LiveWindowStatus.RIGHT) {
                                        Object parent2 = liveWindowLayout2.getParent();
                                        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                                        iLIZ = ((View) parent2).getWidth() - C0ZPA.LIZ(liveWindowLayout.i);
                                    } else {
                                        iLIZ = (-liveWindowLayout2.getWidth()) + C0ZPA.LIZ(liveWindowLayout.i);
                                    }
                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(liveWindowLayout, "x", iLIZ);
                                    final Function0<Unit> function02 = function0;
                                    final LiveWindowLayout liveWindowLayout3 = liveWindowLayout;
                                    final ObjectAnimator objectAnimator2 = objectAnimator;
                                    objectAnimatorOfFloat2.setDuration(270L);
                                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0lSw
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationCancel(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationRepeat(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                            function02.invoke();
                                            liveWindowLayout3.q = true;
                                            LiveWindowLayout liveWindowLayout4 = liveWindowLayout3;
                                            ObjectAnimator objectAnimator3 = objectAnimator2;
                                            Intrinsics.checkNotNull(objectAnimator3);
                                            liveWindowLayout4.LIZ(objectAnimator3);
                                        }
                                    });
                                    objectAnimatorOfFloat2.start();
                                }
                            }, 30L);
                        }
                    });
                    Intrinsics.checkNotNull(objectAnimatorOfFloat);
                    synchronized (floatView.v) {
                        if (floatView.f11264t == null) {
                            floatView.f11264t = objectAnimatorOfFloat;
                            objectAnimatorOfFloat.start();
                        } else {
                            floatView.u = objectAnimatorOfFloat;
                        }
                    }
                    this.a.LIZLLL = false;
                }
            });
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate, com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public final void informEventDown(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.informEventDown(event);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate, com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public final void informEventMove(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.informEventMove(event);
    }

    public final void LIZIZ(boolean z) {
        LiveWindowLayout floatView = getFloatView();
        boolean z2 = this.LIZ;
        boolean z3 = this.LIZIZ;
        floatView.r = z;
        floatView.s = z3;
        if (z2) {
            LiveWindowLayout.LiveWindowStatus liveWindowStatus = LiveWindowLayout.LiveWindowStatus.RIGHT;
            floatView.e = liveWindowStatus;
            floatView.LIZIZ(liveWindowStatus);
            ViewGroup.LayoutParams layoutParams = floatView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.bottomMargin = C0ZPA.LIZ(40);
            layoutParams2.rightMargin = C0ZPA.LIZ(12);
            layoutParams2.addRule(12, -1);
            layoutParams2.addRule(11, -1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(floatView, layoutParams2);
            return;
        }
        LiveWindowLayout.LiveWindowStatus liveWindowStatus2 = LiveWindowLayout.LiveWindowStatus.LEFT;
        floatView.e = liveWindowStatus2;
        floatView.LIZIZ(liveWindowStatus2);
        ViewGroup.LayoutParams layoutParams3 = floatView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.topMargin = C0ZPA.LIZ(ReportExperiment.MASK_REPORT);
        layoutParams4.leftMargin = C0ZPA.LIZ(12);
        layoutParams4.addRule(10, -1);
        layoutParams4.addRule(9, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(floatView, layoutParams4);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate, com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public final void informEventUp(MotionEvent event) {
        LiveWindowLayout.LiveWindowStatus liveWindowStatus;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getRawX() < event.getX() || (getFloatView().getWidth() - event.getX()) + event.getRawX() > getViewParentWidth()) {
            Boolean boolLIZIZ = C1363110lT0.LIZ().LIZIZ();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolLIZIZ, bool)) {
                this.LIZLLL = true;
            }
            if (!Intrinsics.areEqual(C1363110lT0.LIZ().LIZ(), bool)) {
                getFloatView().o = false;
                LiveWindowLayout floatView = getFloatView();
                if (getFallDirection() == 0) {
                    liveWindowStatus = LiveWindowLayout.LiveWindowStatus.LEFT;
                } else {
                    liveWindowStatus = LiveWindowLayout.LiveWindowStatus.RIGHT;
                }
                floatView.LIZIZ(liveWindowStatus);
                LIZ();
            }
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate, com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public final void informFallEnd(int i) {
        Function1<LiveWindowEvent, Unit> function1;
        if (!getFloatView().q && (function1 = this.LIZJ) != null) {
            function1.invoke(LiveWindowEvent.MOVE_END);
        }
        if (i != 0) {
            if (i == 1) {
                getFloatView().o = false;
                getFloatView().LIZIZ(LiveWindowLayout.LiveWindowStatus.RIGHT);
            }
        } else {
            getFloatView().o = false;
            getFloatView().LIZIZ(LiveWindowLayout.LiveWindowStatus.LEFT);
        }
        LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveWindowHelper(RelativeLayout rootView, LiveWindowLayout floatView, AbsFloatViewDelegate.Property property, boolean z, boolean z2, AObjectS320S0100000_29 aObjectS320S0100000_29) {
        super(rootView, floatView, property);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(floatView, "floatView");
        Intrinsics.checkNotNullParameter(property, "property");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = aObjectS320S0100000_29;
        this.LJ = 96;
        floatView.getClass();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.qu7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        floatView.a = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.qu3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        floatView.b = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.qu4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        floatView.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.qup);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        floatView.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        bindMoveWithChildView(floatView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(floatView, new ACListenerS41S0200000_29(floatView, this, 22));
    }
}
