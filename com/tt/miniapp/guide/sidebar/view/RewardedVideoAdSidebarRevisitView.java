package com.tt.miniapp.guide.sidebar.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpAnimationConfig;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitHelper;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes34.dex */
public final class RewardedVideoAdSidebarRevisitView extends FrameLayout {
    public final FrameLayout animContainer;
    public BdpAnimationView animView;
    public final View btnClose;
    public final TextView btnConfirm;
    public OnViewClickListener clickListener;

    public interface OnViewClickListener {
        void onAnimFailed();

        void onClickClose();

        void onClickConfirm(String str);
    }

    public static void com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView_fork_by_sceneContext_setId(RewardedVideoAdSidebarRevisitView rewardedVideoAdSidebarRevisitView, int i) {
        rewardedVideoAdSidebarRevisitView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(rewardedVideoAdSidebarRevisitView, "com.tt.miniapp.guide.sidebar.view.RewardedVideoAdSidebarRevisitView.<init>()");
    }

    public boolean com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final void destroy() {
        ViewGroup viewGroup;
        BdpAnimationView bdpAnimationView = this.animView;
        if (bdpAnimationView != null) {
            bdpAnimationView.stop();
        }
        setVisibility(8);
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
    }

    public final boolean handleBackPressed() {
        if (getVisibility() == 0) {
            OnViewClickListener onViewClickListener = this.clickListener;
            if (onViewClickListener != null) {
                onViewClickListener.onClickClose();
                return true;
            }
            return true;
        }
        return false;
    }

    public final void show(OnViewClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.animContainer);
        this.clickListener = listener;
        String resUrl = RewardVideoAdSidebarRevisitHelper.INSTANCE.getResUrl();
        if (resUrl != null && !StringsKt__StringsKt.isBlank(resUrl)) {
            BdpAnimationConfig bdpAnimationConfig = new BdpAnimationConfig(BdpAnimationConfig.ResMode.URL, resUrl, null, false, BdpAnimationConfig.LifecycleListener.EMPTY, new ALambdaS887S0100000_3(listener, 1030));
            BdpAnimationService bdpAnimationService = (BdpAnimationService) BdpManager.getInst().getService(BdpAnimationService.class);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            BdpAnimationView bdpAnimationViewCreateBdpAnimationView = bdpAnimationService.createBdpAnimationView(context, bdpAnimationConfig);
            this.animView = bdpAnimationViewCreateBdpAnimationView;
            if (bdpAnimationViewCreateBdpAnimationView != null) {
                bdpAnimationViewCreateBdpAnimationView.setRepeatCount(-1);
                bdpAnimationViewCreateBdpAnimationView.setScaleType(ImageView.ScaleType.FIT_START);
                this.animContainer.addView(bdpAnimationViewCreateBdpAnimationView, -1, -1);
                bdpAnimationViewCreateBdpAnimationView.start();
            }
            setVisibility(0);
            return;
        }
        listener.onAnimFailed();
    }

    public static boolean com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RewardedVideoAdSidebarRevisitView rewardedVideoAdSidebarRevisitView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(rewardedVideoAdSidebarRevisitView.com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, rewardedVideoAdSidebarRevisitView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.gu.si.v.RewardedVideoAdSidebarRevisitView", "com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardedVideoAdSidebarRevisitView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d252a, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2o1_res_0x7f0aba69);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.tv_mic…_sidebar_revisit_confirm)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.btnConfirm = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i1__res_0x7f0a3df1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.fl_mic…pp_sidebar_revisit_close)");
        this.btnClose = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView_fork_by_sceneContext_setId(this, R.id.q6o);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i19);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.fl_mic…r_revisit_anim_container)");
        this.animContainer = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        textView.setText(RewardVideoAdSidebarRevisitHelper.INSTANCE.getButtonText());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.guide.sidebar.view.RewardedVideoAdSidebarRevisitView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$1__onClick$___twin___(View view) {
                OnViewClickListener onViewClickListener = RewardedVideoAdSidebarRevisitView.this.clickListener;
                if (onViewClickListener != null) {
                    onViewClickListener.onClickConfirm(RewardVideoAdSidebarRevisitHelper.INSTANCE.getButtonSchema());
                }
            }

            public static void com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.si.v.RewardedVideoAdSidebarRevisitView$1", "com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.tt.miniapp.guide.sidebar.view.RewardedVideoAdSidebarRevisitView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$2__onClick$___twin___(View view) {
                OnViewClickListener onViewClickListener = RewardedVideoAdSidebarRevisitView.this.clickListener;
                if (onViewClickListener != null) {
                    onViewClickListener.onClickClose();
                }
            }

            public static void com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.si.v.RewardedVideoAdSidebarRevisitView$2", "com_tt_miniapp_guide_sidebar_view_RewardedVideoAdSidebarRevisitView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
