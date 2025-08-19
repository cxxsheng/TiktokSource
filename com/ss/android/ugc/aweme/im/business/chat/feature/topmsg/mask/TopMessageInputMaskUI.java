package com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.mask;

import X.C1708080uRP;
import X.InterfaceC1728110uxi;
import Y.AUListenerS218S0100000_34;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.FloatingBarCloseEvent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class TopMessageInputMaskUI extends RipsUI<TopMessageChatMaskLogic, C1708080uRP> implements TopMessageInputMaskApi {
    public View thisView;
    public FrameLayout topMessageInputMaskFl;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1b64;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final View getThisView() {
        View view = this.thisView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("thisView");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.mask.TopMessageInputMaskApi
    public void resetMaskLayoutParams() {
        if (getViewInstalled()) {
            FrameLayout frameLayout = this.topMessageInputMaskFl;
            FrameLayout frameLayout2 = null;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topMessageInputMaskFl");
                frameLayout = null;
            }
            frameLayout.getBackground().mutate().setAlpha(0);
            FrameLayout frameLayout3 = this.topMessageInputMaskFl;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topMessageInputMaskFl");
            } else {
                frameLayout2 = frameLayout3;
            }
            frameLayout2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.mask.TopMessageInputMaskApi
    public void showAsTransparent() {
        if (getViewInstalled()) {
            FrameLayout frameLayout = this.topMessageInputMaskFl;
            FrameLayout frameLayout2 = null;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topMessageInputMaskFl");
                frameLayout = null;
            }
            frameLayout.getBackground().mutate().setAlpha(0);
            FrameLayout frameLayout3 = this.topMessageInputMaskFl;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topMessageInputMaskFl");
            } else {
                frameLayout2 = frameLayout3;
            }
            frameLayout2.setVisibility(0);
        }
    }

    public final void setThisView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.thisView = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopMessageInputMaskUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.High, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        setThisView(super.onCreateView(parent));
        return getThisView();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.mask.TopMessageInputMaskApi
    public Animator getMaskAlphaAnimator(final boolean z) {
        int i;
        if (!getViewInstalled()) {
            return null;
        }
        int i2 = 97;
        if (z) {
            i = 97;
            i2 = 0;
        } else {
            i = 0;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS218S0100000_34(this, 4));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0ujL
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
                if (z) {
                    FrameLayout frameLayout = this.topMessageInputMaskFl;
                    if (frameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topMessageInputMaskFl");
                        frameLayout = null;
                    }
                    frameLayout.setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z) {
                    FrameLayout frameLayout = this.topMessageInputMaskFl;
                    if (frameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topMessageInputMaskFl");
                        frameLayout = null;
                    }
                    frameLayout.setVisibility(0);
                }
            }
        });
        return valueAnimatorOfInt;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._0zp_res_0x7f0aaf85);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.topMessageInputMaskFl = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topMessageInputMaskFl");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: X.05FP
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C05FP.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C05FP c05fp, View view) {
                String simpleName;
                c05fp.getClass();
                EventBusWrapper.post(new C05FQ());
                EventBusWrapper.post(new FloatingBarCloseEvent());
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c05fp.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.topmsg.mas.TopMessageInputMaskUI$onViewCreated$1", "com_ss_android_ugc_aweme_im_business_chat_feature_topmsg_mask_TopMessageInputMaskUI$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
