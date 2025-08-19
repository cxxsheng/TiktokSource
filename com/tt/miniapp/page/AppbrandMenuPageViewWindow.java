package com.tt.miniapp.page;

import X.C0XNL;
import android.app.Activity;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.titlemenu.item.MenuPage;
import com.tt.miniapp.view.lift.LiftLayout;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class AppbrandMenuPageViewWindow extends AppbrandViewWindowBase {
    public int bgColor;
    public final StateChangeListenerImpl listener;
    public final MenuPage menuPage;
    public final BdpAppContext miniAppContext;

    public boolean com_tt_miniapp_page_AppbrandMenuPageViewWindow__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public AppbrandSinglePage getCurrentPage() {
        return null;
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public boolean isStackTopPage() {
        return false;
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase, com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_AppbrandMenuPageViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public void sendOnAppRoute(String str) {
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewStop() {
        super.onViewStop();
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public int getShadowHeight() {
        return this.menuPage.getShadowHeight();
    }

    private void setDisableLift() {
        setMEnableLiftLayout(false);
        this.menuPage.setEnableLift(false);
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase, com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public boolean isDragEnabled() {
        if (!this.mPageAnimationFinish) {
            return false;
        }
        return super.isDragEnabled();
    }

    public class StateChangeListenerImpl implements LiftLayout.StateChangeListener {
        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onDraggingEnd() {
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onDraggingStart() {
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onHalDragging(int i, int i2) {
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onClose() {
            BdpAppContext bdpAppContext = AppbrandMenuPageViewWindow.this.miniAppContext;
            if (bdpAppContext != null) {
                ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).tryFinishApp(101);
            }
        }

        public StateChangeListenerImpl() {
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onFullScreen(int i) {
            String schema;
            AppbrandMenuPageViewWindow.this.setMCurrentState(0);
            AppbrandMenuPageViewWindow.this.updateStateInAllStacksViewWindow();
            AppbrandMenuPageViewWindow.this.menuPage.setState(0);
            MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) AppbrandMenuPageViewWindow.this.miniAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
            if (AppbrandMenuPageViewWindow.this.getMEnableLiftLayout() && miniAppLaunchConfig.isLaunchWithFloatStyle()) {
                BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
                Activity currentActivity = AppbrandMenuPageViewWindow.this.miniAppContext.getCurrentActivity();
                if (currentActivity == null) {
                    DebugUtil.logOrThrow("AppbrandMenuPageViewWindow", "activity is null when showLiveWindowView");
                    return;
                }
                if (bdpMiniAppService == null) {
                    return;
                }
                SchemaInfo schemeInfo = AppbrandMenuPageViewWindow.this.miniAppContext.getAppInfo().getSchemeInfo();
                if (schemeInfo == null) {
                    schema = "";
                } else {
                    schema = schemeInfo.toSchema();
                }
                bdpMiniAppService.showLiveWindowView(currentActivity, schema);
                bdpMiniAppService.pauseFeedPlayerAndCancelPlayTiming();
            }
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onHalfScreen(int i) {
            String schema;
            AppbrandMenuPageViewWindow.this.setMCurrentState(-4);
            AppbrandMenuPageViewWindow.this.updateStateInAllStacksViewWindow();
            AppbrandMenuPageViewWindow.this.menuPage.setState(-4);
            MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) AppbrandMenuPageViewWindow.this.miniAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
            if (AppbrandMenuPageViewWindow.this.getMEnableLiftLayout() && miniAppLaunchConfig.isLaunchWithFloatStyle()) {
                BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
                Activity currentActivity = AppbrandMenuPageViewWindow.this.miniAppContext.getCurrentActivity();
                if (currentActivity == null) {
                    DebugUtil.logOrThrow("AppbrandMenuPageViewWindow", "activity is null when dismissLiveWindowView");
                    return;
                }
                if (bdpMiniAppService == null) {
                    return;
                }
                SchemaInfo schemeInfo = AppbrandMenuPageViewWindow.this.miniAppContext.getAppInfo().getSchemeInfo();
                if (schemeInfo == null) {
                    schema = "";
                } else {
                    schema = schemeInfo.toSchema();
                }
                bdpMiniAppService.dismissLiveWindowView(currentActivity, schema, false);
            }
        }
    }

    private boolean isNeedPageFullScreen() {
        if (getMForceIgnoreFullScreen()) {
            return false;
        }
        return ((MiniAppStatusService) this.miniAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isSecondPageJumpFullScreen();
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onDestroy() {
        int i;
        this.menuPage.onDestroy();
        Activity currentActivity = this.miniAppContext.getCurrentActivity();
        if ((currentActivity instanceof WindowAdapterActivity) && (i = this.bgColor) != -1) {
            ((WindowAdapterActivity) currentActivity).setAppBackgroundColor(i);
            this.bgColor = -1;
        }
    }

    public void updateStateInAllStacksViewWindow() {
        final List<AppbrandViewWindowBase> allStacksViewList = ((MiniAppViewService) this.miniAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getAllStacksViewList();
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.page.AppbrandMenuPageViewWindow.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Iterator it = allStacksViewList.iterator();
                while (it.hasNext()) {
                    ((AppbrandViewWindowBase) it.next()).setCurrentState(AppbrandMenuPageViewWindow.this.getCurrentState());
                }
            }
        });
    }

    public void loadAndSetupMenuItemView() {
        String schema;
        MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) this.miniAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
        this.menuPage.setupConfig();
        setDisableLift();
        if (isNeedPageFullScreen() && miniAppLaunchConfig.isLaunchWithFloatStyle()) {
            BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
            Activity currentActivity = this.miniAppContext.getCurrentActivity();
            if (currentActivity == null) {
                DebugUtil.logOrThrow("AppbrandMenuPageViewWindow", "activity is null when showLiveWindowView");
            } else if (bdpMiniAppService != null) {
                SchemaInfo schemeInfo = this.miniAppContext.getAppInfo().getSchemeInfo();
                if (schemeInfo == null) {
                    schema = "";
                } else {
                    schema = schemeInfo.toSchema();
                }
                bdpMiniAppService.showLiveWindowView(currentActivity, schema);
                bdpMiniAppService.pauseFeedPlayerAndCancelPlayTiming();
            }
        }
        this.menuPage.setStateChangeListener(this.listener);
        addView(this.menuPage);
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase, com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewPause(int i) {
        super.onViewPause(i);
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public void setCurrentState(int i) {
        if (!isNeedPageFullScreen()) {
            super.setCurrentState(i);
            this.menuPage.setState(i);
        }
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase, com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewResume(int i) {
        super.onViewResume(i);
        Activity currentActivity = this.miniAppContext.getCurrentActivity();
        if ((currentActivity instanceof WindowAdapterActivity) && this.bgColor == -1) {
            WindowAdapterActivity windowAdapterActivity = (WindowAdapterActivity) currentActivity;
            this.bgColor = windowAdapterActivity.getBGColor();
            int defaultBGColor = windowAdapterActivity.getDefaultBGColor();
            int i2 = this.bgColor;
            if (i2 != -1 && i2 != defaultBGColor) {
                windowAdapterActivity.setAppBackgroundColor(defaultBGColor);
            } else {
                this.bgColor = -1;
            }
        }
    }

    public AppbrandMenuPageViewWindow(MiniAppContext miniAppContext, MenuPage menuPage) {
        super(miniAppContext);
        this.listener = new StateChangeListenerImpl();
        this.bgColor = -1;
        this.miniAppContext = miniAppContext;
        this.menuPage = menuPage;
    }

    public static boolean com_tt_miniapp_page_AppbrandMenuPageViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppbrandMenuPageViewWindow appbrandMenuPageViewWindow, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appbrandMenuPageViewWindow.com_tt_miniapp_page_AppbrandMenuPageViewWindow__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appbrandMenuPageViewWindow);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandMenuPageViewWindow", "com_tt_miniapp_page_AppbrandMenuPageViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
