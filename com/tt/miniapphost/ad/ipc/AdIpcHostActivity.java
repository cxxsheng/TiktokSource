package com.tt.miniapphost.ad.ipc;

import X.C0JH0;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19E0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge;
import com.tt.miniapp.util.ActivityUtil;
import com.tt.miniapp.util.BaseNavBarUtils;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import com.tt.miniapphost.util.ProcessIpcUtil;
import defpackage.v2;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AdIpcHostActivity extends Activity {
    public String mFromAppId;
    public String mFromUniqueId;
    public int mId;
    public Runnable mUpdateSnapshotRunnable;
    public int action = -1;
    public final Object mMeasureLock = new Object();
    public boolean mAddSecureFlag = false;
    public boolean mFirstResume = true;
    public boolean mTriggerResumeWhenNewShow = false;
    public boolean mMovingMiniAppActivity = false;
    public Boolean mIsInHostStck = Boolean.FALSE;

    public boolean com_tt_miniapphost_ad_ipc_AdIpcHostActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapphost_ad_ipc_AdIpcHostActivity__onStart$___twin___() {
        super.onStart();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private void showMiniAppIfNeed() {
        if (!TextUtils.isEmpty(this.mFromAppId)) {
            if (!this.mIsInHostStck.booleanValue()) {
                showMiniAppActivityOnFront();
            }
            this.mFromAppId = null;
        }
    }

    public void com_tt_miniapphost_ad_ipc_AdIpcHostActivity__onStop$___twin___() {
        super.onStop();
        BdpLogger.i("AdIpcHostActivity", "onStop");
        BdpPool.cancelRunnable(this.mUpdateSnapshotRunnable);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        BdpLogger.i("AdIpcHostActivity", "onBackPressed");
        showMiniAppIfNeed();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        BdpLogger.i("AdIpcHostActivity", "onPause");
    }

    private void getDataFromIntent() {
        this.mFromAppId = getIntent().getStringExtra("from_app_id");
        this.mFromUniqueId = getIntent().getStringExtra("from_unique_id");
        this.mId = getIntent().getIntExtra("id", -1);
        this.mIsInHostStck = Boolean.valueOf(getIntent().getBooleanExtra("isInHostStack", false));
    }

    public void com_tt_miniapphost_ad_ipc_AdIpcHostActivity__onResume$___twin___() {
        super.onResume();
        BdpLogger.i("AdIpcHostActivity", "onResume");
        ActivityUtil.setFullScreen(this);
        if (this.mFirstResume) {
            this.mFirstResume = false;
            return;
        }
        this.mTriggerResumeWhenNewShow = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 8192);
        this.mAddSecureFlag = true;
        finishCurrentActivity();
        showMiniAppIfNeed();
    }

    public void finishCurrentActivity() {
        if (isFinishing()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishCurrentActivity mFromAppId:");
        sb.append(this.mFromAppId);
        BdpLogger.i("AdIpcHostActivity", StringBuilderCache.release(sb));
        if (ActivityUtil.isTaskSingleActivity(this)) {
            finishAndRemoveTask();
        } else {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BdpLogger.i("AdIpcHostActivity", "onDestroy");
        if (this.mAddSecureFlag) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 8192);
        }
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
    }

    private void configWindow() {
        try {
            requestWindowFeature(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 1024, 1024);
            getWindow().setSoftInputMode(16);
            if (DevicesUtil.hasNotchInScreen(this)) {
                DevicesUtil.setFullScreenWindowLayoutInDisplayCutout(getWindow());
            }
            BaseNavBarUtils.hideNavigation(this);
            ActivityUtil.setFullScreen(this);
        } catch (AndroidRuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ip.adi4", "conwi", "android/util/AndroidRuntimeException", ProfileManager.VERSION);
            BdpLogger.e("AdIpcHostActivity", e.getMessage());
        }
    }

    private void showMiniAppActivityOnFront() {
        if (this.mMovingMiniAppActivity) {
            BdpLogger.i("AdIpcHostActivity", "showMiniAppActivityOnFront mMovingMiniAppActivity");
            return;
        }
        this.mMovingMiniAppActivity = ActivityUtil.moveMiniAppActivityToFront(this, this.mFromAppId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showMiniAppActivityOnFront mMovingMiniAppActivity:");
        sb.append(this.mMovingMiniAppActivity);
        sb.append(",mFromAppId:");
        sb.append(this.mFromAppId);
        BdpLogger.i("AdIpcHostActivity", StringBuilderCache.release(sb));
        if (!this.mMovingMiniAppActivity) {
            ActivityUtil.changeToSilentHideActivityAnimation(this);
        }
    }

    public void forceMeasureContentView(final View view) {
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcHostActivity.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(AdIpcHostActivity.this.getWindow());
                view.measure(View.MeasureSpec.makeMeasureSpec(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredHeight(), Integer.MIN_VALUE));
                synchronized (AdIpcHostActivity.this.mMeasureLock) {
                    AdIpcHostActivity.this.mMeasureLock.notifyAll();
                }
            }
        });
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.mFirstResume = true;
        getDataFromIntent();
        doSomethingForIntent(intent);
    }

    public static void com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AdIpcHostActivity adIpcHostActivity) {
        com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(adIpcHostActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(adIpcHostActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.ad.ip.adi4", "com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(AdIpcHostActivity adIpcHostActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(adIpcHostActivity);
        adIpcHostActivity.com_tt_miniapphost_ad_ipc_AdIpcHostActivity__onResume$___twin___();
    }

    public static void com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(AdIpcHostActivity adIpcHostActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(adIpcHostActivity);
        adIpcHostActivity.com_tt_miniapphost_ad_ipc_AdIpcHostActivity__onStart$___twin___();
    }

    public void doSomethingForIntent(Intent intent) {
        int intExtra = intent.getIntExtra("key.action", -1);
        this.action = intExtra;
        if (intExtra == 1) {
            doOpenLiveLandPage(intent);
        }
        generateSnapShotView(this.mFromAppId, this.mFromUniqueId, this.mId);
    }

    public static void com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(AdIpcHostActivity adIpcHostActivity) {
        adIpcHostActivity.com_tt_miniapphost_ad_ipc_AdIpcHostActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(adIpcHostActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.min1.ad.ip.adi4", "com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
        INVOKESPECIAL_com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        getDataFromIntent();
        configWindow();
        doSomethingForIntent(intent);
    }

    private void doOpenLiveLandPage(Intent intent) {
        String stringExtra = intent.getStringExtra("key.data");
        try {
            JSONObject jSONObject = new JSONObject(intent.getStringExtra("key.ad.live.data"));
            JSONObject jSONObject2 = new JSONObject(stringExtra);
            C19E0 c19e0 = C0JH0.LIZ;
            c19e0.getClass();
            c19e0.openLive(this, new LiveAd(jSONObject), jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ip.adi4", "dooplivlan1pag", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("AdIpcHostActivity", e);
        }
        AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent);
        if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("key.result", true);
            asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent.callback(bundle);
        }
    }

    public static void INVOKESPECIAL_com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ip.adi4", "INVOKESPECIAL_com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    private void generateSnapShotView(String str, String str2, int i) {
        final View view = new View(this);
        view.setBackgroundColor(0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.tt.miniapphost.ad.ipc.AdIpcHostActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_tt_miniapphost_ad_ipc_AdIpcHostActivity$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public void com_tt_miniapphost_ad_ipc_AdIpcHostActivity$2__onClick$___twin___(View view2) {
                if (AdIpcHostActivity.this.mTriggerResumeWhenNewShow) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("点击快照视图跳回小程序页面 mFromAppId:");
                    sb.append(AdIpcHostActivity.this.mFromAppId);
                    BdpLogger.i("AdIpcHostActivity", StringBuilderCache.release(sb));
                    AdIpcHostActivity.this.finishCurrentActivity();
                }
            }

            public static void com_tt_miniapphost_ad_ipc_AdIpcHostActivity$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapphost_ad_ipc_AdIpcHostActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass2.getClass().getName());
                    com_tt_miniapphost_ad_ipc_AdIpcHostActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                }
            }

            public static void com_tt_miniapphost_ad_ipc_AdIpcHostActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view2) {
                String simpleName;
                anonymousClass2.com_tt_miniapphost_ad_ipc_AdIpcHostActivity$2__onClick$___twin___(view2);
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
                    CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ip.AdIpcHostActivity$2", "com_tt_miniapphost_ad_ipc_AdIpcHostActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        InnerMiniAppProcessBridge.getSnapshot(str, str2, i, new IpcBaseCallback<String>() { // from class: com.tt.miniapphost.ad.ipc.AdIpcHostActivity.3
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i2, String str3, String str4) {
                if (i2 == 100) {
                    BdpLogger.i("AdIpcHostActivity", "收到小程序进程快照回调");
                    if (TextUtils.isEmpty(str4)) {
                        BdpLogger.e("AdIpcHostActivity", "小程序进程快照回调中不包含快照信息");
                        return;
                    }
                    try {
                        if (view.getHeight() == 0) {
                            synchronized (AdIpcHostActivity.this.mMeasureLock) {
                                AdIpcHostActivity.this.forceMeasureContentView(view);
                                AdIpcHostActivity.this.mMeasureLock.wait();
                            }
                        }
                        final BitmapDrawable snapshotDrawableFromFile = SnapshotManager.getSnapshotDrawableFromFile(AdIpcHostActivity.this.getResources(), str4, view.getWidth(), view.getHeight());
                        BdpLogger.i("AdIpcHostActivity", "生成快照视图");
                        AdIpcHostActivity.this.mUpdateSnapshotRunnable = new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcHostActivity.3.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                BdpLogger.i("AdIpcHostActivity", "设置页面快照");
                                view.setBackground(snapshotDrawableFromFile);
                            }
                        };
                        BdpPool.runOnMain(AdIpcHostActivity.this.mUpdateSnapshotRunnable);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ip.AdIpcHostActivity$3", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setSnapshotAsBackground ");
                        sb.append(e);
                        BdpLogger.e("AdIpcHostActivity", StringBuilderCache.release(sb));
                        return;
                    }
                }
                if (i2 == 104) {
                    BdpLogger.e("AdIpcHostActivity", "onConnectError");
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ipc fail, message=");
                sb2.append(str3);
                BdpLogger.e("AdIpcHostActivity", StringBuilderCache.release(sb2));
            }
        });
    }

    public static boolean com_tt_miniapphost_ad_ipc_AdIpcHostActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(AdIpcHostActivity adIpcHostActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), adIpcHostActivity.getClass().getName(), null);
        }
        return adIpcHostActivity.com_tt_miniapphost_ad_ipc_AdIpcHostActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public static void startLive(Context context, final String str, final String str2, final String str3, String str4, int i, Boolean bool) {
        if (context == null && (context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()) == null) {
            AdEventServiceImpl.videoOpenLiveResult(null, "fail", "activity == null", str3, str, str2);
            return;
        }
        IpcCallback ipcCallback = new IpcCallback() { // from class: com.tt.miniapphost.ad.ipc.AdIpcHostActivity.1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public void onIpcCallback(Bundle bundle) {
                if (bundle != null && bundle.getBoolean("key.result")) {
                    AdEventServiceImpl.videoOpenLiveResult(null, "success", null, str3, null, null);
                } else {
                    AdEventServiceImpl.videoOpenLiveResult(null, "fail", "cross process", str3, str, str2);
                }
            }
        };
        Intent intent = new Intent(context, (Class<?>) AdIpcHostActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("key.action", 1);
        intent.putExtra("from_app_id", str3);
        intent.putExtra("from_unique_id", str4);
        intent.putExtra("id", i);
        intent.putExtra("isInHostStack", bool);
        intent.putExtra("key.ad.live.data", str);
        intent.putExtra("key.data", str2);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, ipcCallback);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
