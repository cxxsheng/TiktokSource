package com.tt.miniapp.activity;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.container.ImmersedStatusBarHelper;
import com.tt.miniapp.manager.HostActivityManager;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.util.ActivityUtil;
import com.tt.miniapp.util.BaseNavBarUtils;
import com.tt.miniapphost.process.callback.IpcCallback;
import defpackage.v2;
import java.util.List;

/* loaded from: classes4.dex */
public class OpenSchemaHostStackRelayActivity extends AbsOpenSchemaRelayActivity {
    public int mDelayTime;
    public boolean mFromAppInHostStack;
    public String mFromeUniqueId;
    public IpcCallback mGetSnapshotIpcCallback;
    public volatile boolean mGotSnapshot;
    public String mLaunchFlag;
    public boolean mMovingMiniAppActivity;
    public boolean mTriggerResumeWhenNewShow;
    public Runnable mUpdateSnapshotRunnable;
    public boolean mFirstResume = true;
    public Runnable mAutoShowMiniAppRunnable = new Runnable() { // from class: com.tt.miniapp.activity.OpenSchemaHostStackRelayActivity.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            OpenSchemaHostStackRelayActivity.this.tryShowMiniAppActivity();
        }
    };
    public boolean mFromMiniGame = false;
    public boolean mStatusBarUseDarkResource = true;
    public boolean mAddSecureFlag = false;
    public final Object mWaitSnapshotLock = new Object();

    public boolean com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onStart$___twin___() {
        super.onStart();
    }

    @Override // com.tt.miniapp.activity.AbsOpenSchemaRelayActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // android.app.Activity
    public void onEnterAnimationComplete() {
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_fork_by_sceneContext_onEnterAnimationComplete();
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.tt.miniapp.activity.AbsOpenSchemaRelayActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private boolean isSchemaPageInHostStack() {
        return "newTask".equalsIgnoreCase(this.mLaunchFlag);
    }

    public void com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onStop$___twin___() {
        super.onStop();
        BdpLogger.i("OpenSchemaHostStackRelayActivity", "onStop");
    }

    public void com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_fork_by_sceneContext_onEnterAnimationComplete() {
        super.onEnterAnimationComplete();
        if (this.mTriggerResumeWhenNewShow) {
            BdpLogger.i("OpenSchemaHostStackRelayActivity", "onEnterAnimationComplete tryShowMiniAppActivity mFromAppId:", this.mFromAppId);
            tryShowMiniAppActivity();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BdpLogger.i("OpenSchemaHostStackRelayActivity", "onBackPressed");
        tryShowMiniAppActivity();
    }

    public void finishCurrentActivity() {
        if (isFinishing()) {
            return;
        }
        BdpLogger.i("OpenSchemaHostStackRelayActivity", "finishCurrentActivity mFromAppId:", this.mFromAppId);
        if (ActivityUtil.isTaskSingleActivity(this)) {
            finishAndRemoveTask();
        } else {
            finish();
        }
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BdpLogger.i("OpenSchemaHostStackRelayActivity", "onDestroy");
        if (this.mAddSecureFlag) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 8192);
        }
        IpcCallback ipcCallback = this.mGetSnapshotIpcCallback;
        if (ipcCallback != null) {
            ipcCallback.finishListenIpcCallback();
            this.mGetSnapshotIpcCallback = null;
        }
        HostActivityManager.removeOpenSchemaHostStackRelayActivity(this.mFromAppId);
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        BdpLogger.i("OpenSchemaHostStackRelayActivity", "onPause");
        ThreadUtil.cancelUIRunnable(this.mAutoShowMiniAppRunnable);
        if (isSchemaPageInHostStack()) {
            ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.activity.OpenSchemaHostStackRelayActivity.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    OpenSchemaHostStackRelayActivity.this.finishCurrentActivity();
                }
            }, 300L);
        }
    }

    public void showMiniAppActivityOnFront() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("OpenSchemaHostStackRelayActivity", "showMiniAppActivityOnFront mFromAppId:", this.mFromAppId);
        }
        if (!isSchemaPageInHostStack() && !this.mFromAppInHostStack) {
            this.mMovingMiniAppActivity = ActivityUtil.moveMiniAppActivityToFront(this, this.mFromAppId);
            BdpLogger.i("OpenSchemaHostStackRelayActivity", "moveMiniAppActivityToFront mFromAppId:", this.mFromAppId);
        }
        finishCurrentActivity();
        if (!this.mMovingMiniAppActivity) {
            ActivityUtil.changeToSilentHideActivityAnimation(this);
        }
    }

    public void tryShowMiniAppActivity() {
        if (!this.mMovingMiniAppActivity && !isFinishing()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (ActivityUtil.isActivityAtHostStackTop(this)) {
                showMiniAppActivityOnFront();
            }
            BdpLogger.i("OpenSchemaHostStackRelayActivity", "tryShowMiniAppActivity duration:", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return;
        }
        BdpLogger.i("OpenSchemaHostStackRelayActivity", "tryShowMiniAppActivity mMovingMiniAppActivity || isFinishing()");
    }

    private void configWindow() {
        if (this.mFromMiniGame) {
            requestWindowFeature(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 1024, 1024);
            getWindow().setSoftInputMode(16);
            if (DevicesUtil.hasNotchInScreen(this)) {
                DevicesUtil.setFullScreenWindowLayoutInDisplayCutout(getWindow());
            }
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                getWindow().setAttributes(attributes);
            }
            BaseNavBarUtils.hideNavigation(this);
            ActivityUtil.setFullScreen(this);
            return;
        }
        ImmersedStatusBarHelper immersedStatusBarHelper = new ImmersedStatusBarHelper(this, new ImmersedStatusBarHelper.ImmersedStatusBarConfig());
        immersedStatusBarHelper.setup(true);
        immersedStatusBarHelper.setUseLightStatusBarInternal(this.mStatusBarUseDarkResource);
    }

    private void waitForSnapshot() {
        BdpLogger.i("OpenSchemaHostStackRelayActivity", "waitForSnapshot");
        synchronized (this.mWaitSnapshotLock) {
            if (!this.mGotSnapshot) {
                BdpLogger.i("OpenSchemaHostStackRelayActivity", "waitForSnapshot begin wait");
                try {
                    this.mWaitSnapshotLock.wait(1000L);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.act.ope13", "wafosn", "java/lang/InterruptedException", ProfileManager.VERSION);
                    BdpLogger.e("OpenSchemaHostStackRelayActivity", "waitForSnapshot", e);
                }
                BdpLogger.i("OpenSchemaHostStackRelayActivity", "waitForSnapshot end wait");
            }
        }
    }

    public void com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onResume$___twin___() {
        super.onResume();
        BdpLogger.i("OpenSchemaHostStackRelayActivity", "onResume");
        if (this.mFromMiniGame) {
            try {
                ActivityUtil.setFullScreen(this);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.act.ope13", "com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onResume$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("OpenSchemaHostStackRelayActivity", "setFullScreen", th);
            }
        }
        if (this.mFirstResume) {
            this.mFirstResume = false;
            return;
        }
        this.mTriggerResumeWhenNewShow = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 8192);
        this.mAddSecureFlag = true;
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.activity.OpenSchemaHostStackRelayActivity.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BdpLogger.i("OpenSchemaHostStackRelayActivity", "onResume tryShowMiniAppActivity mFromAppId:", OpenSchemaHostStackRelayActivity.this.mFromAppId);
                OpenSchemaHostStackRelayActivity.this.tryShowMiniAppActivity();
            }
        }, this.mDelayTime);
    }

    public static void com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(OpenSchemaHostStackRelayActivity openSchemaHostStackRelayActivity) {
        com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(openSchemaHostStackRelayActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(openSchemaHostStackRelayActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.act.ope13", "com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(OpenSchemaHostStackRelayActivity openSchemaHostStackRelayActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(openSchemaHostStackRelayActivity);
        openSchemaHostStackRelayActivity.com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(OpenSchemaHostStackRelayActivity openSchemaHostStackRelayActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(openSchemaHostStackRelayActivity);
        openSchemaHostStackRelayActivity.com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onStart$___twin___();
    }

    public static void com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(OpenSchemaHostStackRelayActivity openSchemaHostStackRelayActivity) {
        openSchemaHostStackRelayActivity.com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(openSchemaHostStackRelayActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.act.ope13", "com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        BdpLogger.i("OpenSchemaHostStackRelayActivity", "onCreate");
        this.mLaunchFlag = getIntent().getStringExtra("launch_flag");
        this.mFromeUniqueId = getIntent().getStringExtra("from_unique_id");
        this.mFromAppInHostStack = getIntent().getBooleanExtra("is_from_app_in_host_stack", this.mFromAppInHostStack);
        this.mFromMiniGame = getIntent().getBooleanExtra("is_game", false);
        this.mStatusBarUseDarkResource = getIntent().getBooleanExtra("status_bar_use_dark_resource", this.mStatusBarUseDarkResource);
        this.mDelayTime = getIntent().getIntExtra("delay_time", LivePhotoEditExperiments.DEFAULT);
        HostActivityManager.addOpenSchemaRelayHostStackActivity(this.mFromAppId, this);
        try {
            configWindow();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.act.ope13", "com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("OpenSchemaHostStackRelayActivity", "configWindow", th);
        }
        if (getIntent().getBooleanExtra("ignore_multi_jump", false)) {
            Intent intent = new Intent(this, (Class<?>) OpenSchemaRelayActivity.class);
            intent.putExtra("schema", getIntent().getStringExtra("schema"));
            intent.putExtra(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, getIntent().getStringExtra(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME));
            intent.putExtra("ignore_multi_jump", true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
        } else if (!openSchema()) {
            tryShowMiniAppActivity();
        } else {
            ThreadUtil.runOnUIThread(this.mAutoShowMiniAppRunnable, PageSessionHandleDelay.DEFAULT);
        }
        FrameLayout frameLayout = new FrameLayout(this);
        final View view = new View(this);
        try {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, frameLayout);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.tt.m.act.ope13", "com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, frameLayout);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.tt.m.act.ope13", "com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("OpenSchemaHostStackRelayActivity", "retry setContentView", th2);
            }
            BdpLogger.e("OpenSchemaHostStackRelayActivity", "setContentView", th2);
        }
        frameLayout.addView(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: com.tt.miniapp.activity.OpenSchemaHostStackRelayActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public void com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity$2__onClick$___twin___(View view2) {
                OpenSchemaHostStackRelayActivity openSchemaHostStackRelayActivity = OpenSchemaHostStackRelayActivity.this;
                if (openSchemaHostStackRelayActivity.mTriggerResumeWhenNewShow) {
                    BdpLogger.i("OpenSchemaHostStackRelayActivity", "showMiniAppActivityOnFront by user click mFromAppId:", openSchemaHostStackRelayActivity.mFromAppId);
                    OpenSchemaHostStackRelayActivity.this.showMiniAppActivityOnFront();
                }
            }

            public static void com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass2.getClass().getName());
                    com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                }
            }

            public static void com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view2) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity$2__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.act.OpenSchemaHostStackRelayActivity$2", "com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        final String stringExtra = getIntent().getStringExtra("ss_file_path");
        if (stringExtra != null) {
            BdpLogger.i("OpenSchemaHostStackRelayActivity", "use snapshotFilePath from intent");
            ThreadUtil.runOnWorkThread(new Runnable() { // from class: com.tt.miniapp.activity.OpenSchemaHostStackRelayActivity.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    OpenSchemaHostStackRelayActivity.this.generateSnapShotView(view, stringExtra);
                }
            }, ThreadPools.longIO());
        } else {
            BdpLogger.i("OpenSchemaHostStackRelayActivity", "fetchSnapShot");
            fetchSnapShot(view, this.mFromAppId, this.mFromeUniqueId);
        }
        waitForSnapshot();
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
    }

    public static void com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(OpenSchemaHostStackRelayActivity openSchemaHostStackRelayActivity, Bundle bundle) {
        String name = openSchemaHostStackRelayActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(openSchemaHostStackRelayActivity.getSupportFragmentManager());
        }
        openSchemaHostStackRelayActivity.com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onCreate$___twin___(bundle);
    }

    public void generateSnapShotView(final View view, String str) {
        try {
            BdpLogger.i("OpenSchemaHostStackRelayActivity", "generateSnapShotView");
            final Bitmap bitmapFromFile = SnapshotManager.getBitmapFromFile(str, true);
            if (bitmapFromFile != null) {
                final BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmapFromFile);
                BdpLogger.i("OpenSchemaHostStackRelayActivity", "generate snapshot");
                Runnable runnable = new Runnable() { // from class: com.tt.miniapp.activity.OpenSchemaHostStackRelayActivity.5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        BdpLogger.i("OpenSchemaHostStackRelayActivity", "set snapshot view");
                        if (OpenSchemaHostStackRelayActivity.this.mFromMiniGame) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(bitmapFromFile.getWidth() << 1, bitmapFromFile.getHeight() << 1));
                        }
                        view.setBackground(bitmapDrawable);
                    }
                };
                this.mUpdateSnapshotRunnable = runnable;
                ThreadUtil.runOnUIThreadAtFront(runnable);
                BdpLogger.i("OpenSchemaHostStackRelayActivity", "run updateSnapshotRunnable");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.act.ope13", "gesnasho6v", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("OpenSchemaHostStackRelayActivity", "generateSnapShotView", th);
        }
        synchronized (this.mWaitSnapshotLock) {
            this.mGotSnapshot = true;
            this.mWaitSnapshotLock.notifyAll();
        }
    }

    public static boolean com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(OpenSchemaHostStackRelayActivity openSchemaHostStackRelayActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), openSchemaHostStackRelayActivity.getClass().getName(), null);
        }
        return openSchemaHostStackRelayActivity.com_tt_miniapp_activity_OpenSchemaHostStackRelayActivity__onKeyDown$___twin___(i, keyEvent);
    }

    private void fetchSnapShot(final View view, String str, String str2) {
        if (str == null) {
            BdpLogger.e("OpenSchemaHostStackRelayActivity", "fromAppId == null");
        } else if (MiniAppLaunchInfoPool.getBindLaunchInfo(str) == null) {
            BdpLogger.e("OpenSchemaHostStackRelayActivity", "launchInfo == null");
        } else {
            InnerMiniAppProcessBridge.getSnapshot(str, str2, -1, new IpcBaseCallback<String>() { // from class: com.tt.miniapp.activity.OpenSchemaHostStackRelayActivity.4
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i, String str3, String str4) {
                    if (i == 100) {
                        BdpLogger.i("OpenSchemaHostStackRelayActivity", "getSnapshotIpcCallback");
                        if (str4 == null) {
                            BdpLogger.e("OpenSchemaHostStackRelayActivity", "no ssFilePath in callback");
                            return;
                        } else {
                            OpenSchemaHostStackRelayActivity.this.generateSnapShotView(view, str4);
                            return;
                        }
                    }
                    if (i == 104) {
                        BdpLogger.e("OpenSchemaHostStackRelayActivity", "onConnectError");
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ipc fail, message=");
                    sb.append(str3);
                    BdpLogger.e("OpenSchemaHostStackRelayActivity", StringBuilderCache.release(sb));
                }
            });
        }
    }
}
