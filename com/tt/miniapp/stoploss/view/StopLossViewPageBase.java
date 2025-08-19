package com.tt.miniapp.stoploss.view;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.page.PageLiftDelegate;
import com.tt.miniapp.view.lift.LiftLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StopLossViewPageBase extends LiftLayout {
    public static final Companion Companion = new Companion();
    public final Context mContext;
    public StopLossViewPage stopLossPage;

    public static final class Companion {
    }

    public static void android_view_ViewGroup_fork_by_sceneContext_setId(ViewGroup viewGroup, int i) {
        viewGroup.setId(i);
        SceneContextHookUtil.setViewInvokePoint(viewGroup, "com.tt.miniapp.stoploss.view.StopLossViewPageBase.updateView$miniapp_basic_release()");
    }

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.tt.miniapp.stoploss.view.StopLossViewPageBase.updateView$miniapp_basic_release()");
    }

    public static void android_widget_ImageView_fork_by_sceneContext_setId(ImageView imageView, int i) {
        imageView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.tt.miniapp.stoploss.view.StopLossViewPageBase.updateView$miniapp_basic_release()");
    }

    @Override // com.tt.miniapp.view.lift.LiftLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_stoploss_view_StopLossViewPageBase_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final BdpTitleBar getTitleBar$miniapp_basic_release() {
        return this.bdpTitleBar;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        StopLossViewPage stopLossViewPage = this.stopLossPage;
        if (stopLossViewPage != null) {
            stopLossViewPage.closeInternal$miniapp_basic_release();
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StopLossViewPageBase(Context mContext) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
    }

    public boolean com_tt_miniapp_stoploss_view_StopLossViewPageBase__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            performClick();
        }
        return true;
    }

    @Override // com.tt.miniapp.view.lift.LiftLayout
    public /* bridge */ /* synthetic */ boolean stopLossForceFullHalfScreen(Boolean bool) {
        return stopLossForceFullHalfScreen(bool.booleanValue());
    }

    public boolean stopLossForceFullHalfScreen(boolean z) {
        if (z) {
            if (super.getState() == -4) {
                StopLossViewPage stopLossViewPage = this.stopLossPage;
                if (stopLossViewPage != null) {
                    stopLossViewPage.hideFloatingCapsuleButton();
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public static boolean com_tt_miniapp_stoploss_view_StopLossViewPageBase_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(StopLossViewPageBase stopLossViewPageBase, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(stopLossViewPageBase.com_tt_miniapp_stoploss_view_StopLossViewPageBase__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, stopLossViewPageBase);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.sto33.v.StopLossViewPageBase", "com_tt_miniapp_stoploss_view_StopLossViewPageBase_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setupConfig$miniapp_basic_release(BdpAppContext appContext, boolean z) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
        Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null) {
            numValueOf = Integer.valueOf(topNormalViewWindow.getCurrentState());
        } else {
            numValueOf = null;
        }
        boolean z2 = true;
        if (!z && numValueOf != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setState: ");
            sb.append(numValueOf);
            BdpLogger.i("StopLossService", StringBuilderCache.release(sb));
            super.setState(numValueOf.intValue());
            BdpTitleBar bdpTitleBar = this.bdpTitleBar;
            if (numValueOf.intValue() != 0) {
                z2 = false;
            }
            bdpTitleBar.setLeftViewRightViewVisibilityWithAnim(z2);
        } else if (!miniAppLaunchConfig.isLaunchWithFloatStyle()) {
            BdpLogger.i("StopLossService", "setExpandedState");
            this.bdpTitleBar.setLeftViewRightViewVisibilityWithAnim(true);
            super.setState(0);
        } else {
            BdpLogger.i("StopLossService", "setHalfExpandedState");
            this.bdpTitleBar.setLeftViewRightViewVisibilityWithAnim(false);
            super.setState(-4);
        }
        super.setEnableLift(false);
        PageLiftDelegate.setupConfig(miniAppLaunchConfig, this);
    }

    public final void updateView$miniapp_basic_release(View targetView, BdpTitleBar titleBar, StopLossViewPage stopLossPage) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(titleBar, "titleBar");
        Intrinsics.checkNotNullParameter(stopLossPage, "stopLossPage");
        this.stopLossPage = stopLossPage;
        this.mTargetView = targetView;
        UIUtils.removeParentView(targetView);
        View view = this.mTargetView;
        if (view != null) {
            android_view_View_fork_by_sceneContext_setId(view, View.generateViewId());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new RelativeLayout.LayoutParams(-1, -1));
            addView(view, 0, view.getLayoutParams());
        }
        if (this.mHeaderView == null) {
            this.mHeaderView = new FrameLayout(getContext());
        }
        UIUtils.removeParentView(this.mHeaderView);
        ViewGroup viewGroup = this.mHeaderView;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            viewGroup.addView(titleBar);
            this.bdpTitleBar = titleBar;
            if (viewGroup.getChildCount() >= 1 && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0) instanceof BdpTitleBar)) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.bytedance.bdp.appbase.titlebar.BdpTitleBar");
                this.bdpTitleBar = (BdpTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
            android_view_ViewGroup_fork_by_sceneContext_setId(viewGroup, View.generateViewId());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            View view2 = this.mTargetView;
            if (view2 != null) {
                layoutParams.addRule(6, view2.getId());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            addView(viewGroup, 1, viewGroup.getLayoutParams());
        }
        ImageView imageView = new ImageView(getContext());
        android_widget_ImageView_fork_by_sceneContext_setId(imageView, View.generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        if (this.mTargetView != null) {
            layoutParams2.addRule(21);
        }
        layoutParams2.setMargins(0, imageView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0707cc), imageView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0707cb), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.mCapsuleButton = imageView;
        addView(imageView, 2, imageView.getLayoutParams());
    }
}
