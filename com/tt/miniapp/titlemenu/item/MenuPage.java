package com.tt.miniapp.titlemenu.item;

import X.C0XNL;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.guide.ReenterGuideHelper;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.view.lift.LiftLayout;
import com.tt.miniapp.view.refresh.SwipeSizeDetectLayout;
import defpackage.v2;

/* loaded from: classes4.dex */
public class MenuPage extends LinearLayout {
    public final BdpAppContext bdpAppContext;
    public LiftLayout liftLayout;
    public SwipeSizeDetectLayout mRefreshLayout;
    public ViewGroup targetView;

    public boolean com_tt_miniapp_titlemenu_item_MenuPage__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void onDestroy() {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_titlemenu_item_MenuPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public int getShadowHeight() {
        return this.liftLayout.getShadowHeight();
    }

    public void initMenuItemView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d251e, this);
        this.liftLayout = (LiftLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nll);
        this.targetView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.np__res_0x7f0a5c0b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.item.MenuPage.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_item_MenuPage$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_titlemenu_item_MenuPage$1__onClick$___twin___(View view) {
                if (((MiniAppStatusService) MenuPage.this.bdpAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().getCloseOnTouchOutside()) {
                    MenuPage menuPage = MenuPage.this;
                    menuPage.exitApp(menuPage.bdpAppContext, ExitReason.X_SCREEN_TOUCH_OUTSIDE_AREA, "menu page");
                }
            }

            public static void com_tt_miniapp_titlemenu_item_MenuPage$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_item_MenuPage$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_titlemenu_item_MenuPage$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_item_MenuPage$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_titlemenu_item_MenuPage$1__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.it.MenuPage$1", "com_tt_miniapp_titlemenu_item_MenuPage$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        SwipeSizeDetectLayout swipeSizeDetectLayout = (SwipeSizeDetectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q80);
        this.mRefreshLayout = swipeSizeDetectLayout;
        swipeSizeDetectLayout.setRefreshEnabled(false);
        this.mRefreshLayout.setEnabled(false);
    }

    public void setupConfig() {
        MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) this.bdpAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
        this.liftLayout.setRoundRadius(miniAppLaunchConfig.getTopRadiusWhenFloat());
        this.liftLayout.setHalfScreenRate(miniAppLaunchConfig.getContainerViewInitHeightRate());
        this.liftLayout.setCapsuleButtonType(0);
        this.liftLayout.setHideStatusBarWhenHalf(miniAppLaunchConfig.getHideStatusBarWhenFloat());
        this.liftLayout.setDragDownWhenHalfState(miniAppLaunchConfig.isDragDownWhenHalfState());
        this.liftLayout.setDragUpWhenHalState(miniAppLaunchConfig.isDragUpWhenHalState());
        this.liftLayout.invalidateConfig();
    }

    public void addHeader(BdpTitleBar bdpTitleBar) {
        this.liftLayout.addHeader(bdpTitleBar);
    }

    public void setEnableLift(boolean z) {
        LiftLayout liftLayout = this.liftLayout;
        if (liftLayout != null) {
            liftLayout.setEnableLift(z);
        }
    }

    public void setState(int i) {
        this.liftLayout.setState(i);
    }

    public void setStateChangeListener(LiftLayout.StateChangeListener stateChangeListener) {
        this.liftLayout.setStateChangeListener(stateChangeListener);
    }

    public MenuPage(BdpAppContext bdpAppContext) {
        super(bdpAppContext.getApplicationContext());
        this.bdpAppContext = bdpAppContext;
        initMenuItemView();
    }

    public void onBackPressed(int i) {
        ((MiniAppViewService) this.bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().onBackPressed(i, ExitReason.OTHERS, "");
    }

    public static boolean com_tt_miniapp_titlemenu_item_MenuPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MenuPage menuPage, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(menuPage.com_tt_miniapp_titlemenu_item_MenuPage__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, menuPage);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tit2.it.MenuPage", "com_tt_miniapp_titlemenu_item_MenuPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void exitApp(BdpAppContext bdpAppContext, ExitReason exitReason, String str) {
        exitInternal(this.bdpAppContext, ExitReason.X_SCREEN_TOUCH_OUTSIDE_AREA, "menu page");
    }

    private void exitInternal(BdpAppContext bdpAppContext, ExitReason exitReason, String str) {
        ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).setStopReason("click_close_btn");
        if (((ApiPermissionManager) bdpAppContext.getService(ApiPermissionManager.class)).onBackPressed(2, exitReason, str) || ((ReenterGuideHelper) bdpAppContext.getService(ReenterGuideHelper.class)).onBackPressed(2, exitReason, str)) {
            return;
        }
        ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).tryFinishApp(2, exitReason, str);
    }
}
