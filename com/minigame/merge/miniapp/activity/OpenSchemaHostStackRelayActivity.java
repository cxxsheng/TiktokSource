package com.minigame.merge.miniapp.activity;

import X.AbstractActivityC490530J5k;
import X.C0J9N;
import X.C0J9P;
import X.C0J9Q;
import X.C0J9U;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C483320Iqd;
import X.C486280IvP;
import X.C489540J1p;
import X.C491450J8y;
import X.C491500J9d;
import X.C492520JDb;
import X.C492540JDd;
import X.C492770JEa;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS301S0100000_10;
import Y.AObjectS736S0100000_11;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpOpenSchemaTimelineManageService;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.minigame.merge.miniapp.game.live.IBdpLiveAuthService;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes4.dex */
public class OpenSchemaHostStackRelayActivity extends AbstractActivityC490530J5k {
    public static final /* synthetic */ int u = 0;
    public volatile boolean c;
    public boolean d;
    public boolean f;
    public boolean g;
    public String h;
    public String i;
    public String j;
    public int k;
    public String q;
    public boolean e = true;
    public final C0J9N l = new Runnable() { // from class: X.0J9N
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.tryShowMiniAppActivity();
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public boolean f8289m = false;
    public boolean n = true;
    public boolean o = false;
    public final Object p = new Object();
    public boolean r = false;
    public boolean s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8290t = false;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "onBackPressed");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "onPause");
        C0J9N c0j9n = this.l;
        if (c0j9n != null) {
            BdpPool.cancelRunnable(c0j9n);
        }
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        super.onEnterAnimationComplete();
        if (this.d) {
            AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "onEnterAnimationComplete tryShowMiniAppActivity mFromAppId:", this.i);
        }
        SceneContextTracker.pop(zPush);
    }

    public final void configWindow() {
        if (this.f8289m) {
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
            C489540J1p.LIZ(this, null);
            C491450J8y.LJIIIIZZ(this);
            return;
        }
        C492540JDd c492540JDd = new C492540JDd(this, new C492520JDb());
        c492540JDd.LIZIZ(true);
        c492540JDd.LIZ(this.n);
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "onDestroy");
        if (this.o) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 8192);
        }
        if (this.s && this.f8290t) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 0);
        }
        Activity activityLIZIZ = C486280IvP.LIZIZ();
        if (activityLIZIZ != null && "BdpTransferActivity".equals(activityLIZIZ.getClass().getSimpleName())) {
            activityLIZIZ.finish();
        }
        C486280IvP.LIZIZ.remove(this.i);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "onResume");
        if (this.f8289m) {
            try {
                C491450J8y.LJIIIIZZ(this);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.act.ope13", "com_minigame_merge_miniapp_activity_OpenSchemaHostStackRelayActivity__onResume$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("OpenSchemaHostStackRelayActivity", "setFullScreen", th);
            }
        }
        if (this.e) {
            this.e = false;
            return;
        }
        this.d = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 8192);
        this.o = true;
        C0J9U.LIZJ(new Runnable() { // from class: X.0J9M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "onResume tryShowMiniAppActivity mFromAppId:", this.a.i);
                this.a.tryShowMiniAppActivity();
            }
        }, this.k);
    }

    @Override // X.AbstractActivityC490530J5k, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "onStop");
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.act.ope13", "com_minigame_merge_miniapp_activity_OpenSchemaHostStackRelayActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.act.ope13", "com_minigame_merge_miniapp_activity_OpenSchemaHostStackRelayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void showMiniAppActivityOnFront() {
        AppBrandLogger.d("OpenSchemaHostStackRelayActivity", "showMiniAppActivityOnFront mFromAppId:", this.i);
        if (!"newTask".equalsIgnoreCase(this.h) && !this.g) {
            this.f = C491450J8y.LJI(this, this.i);
            AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "moveMiniAppActivityToFront mFromAppId:", this.i);
        }
        if (!isFinishing()) {
            AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "finishCurrentActivity mFromAppId:", this.i);
            if (C491450J8y.LJ(this)) {
                finishAndRemoveTask();
            } else {
                finish();
            }
        }
        if (!this.f) {
            C491450J8y.LIZ(this);
        }
    }

    public final void tryShowMiniAppActivity() {
        BdpLogger.i("OpenSchemaHostStackRelayActivity", Log.getStackTraceString(new Throwable()));
        if (!this.f && !isFinishing()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this == C486280IvP.LIZIZ() || C491450J8y.LIZLLL(this)) {
                showMiniAppActivityOnFront();
            }
            AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "tryShowMiniAppActivity duration:", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return;
        }
        AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "tryShowMiniAppActivity mMovingMiniAppActivity || isFinishing()");
    }

    @Override // X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        String queryParameter;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "onCreate");
        this.h = getIntent().getStringExtra("launch_flag");
        this.i = getIntent().getStringExtra("from_app_id");
        this.j = getIntent().getStringExtra("from_unique_id");
        this.g = getIntent().getBooleanExtra("is_from_app_in_host_stack", this.g);
        this.f8289m = getIntent().getBooleanExtra("is_game", false);
        this.n = getIntent().getBooleanExtra("status_bar_use_dark_resource", this.n);
        this.k = getIntent().getIntExtra("delay_time", LivePhotoEditExperiments.DEFAULT);
        this.q = getIntent().getStringExtra("open_exciting_web_url");
        this.r = getIntent().getBooleanExtra("open_e_c_page", false);
        String str2 = this.i;
        AppBrandLogger.i("HostActivityManager", "addOpenSchemaRelayHostStackActivity appId:", str2);
        C486280IvP.LIZ(str2);
        C486280IvP.LIZIZ.put(str2, new WeakReference<>(this));
        String stringExtra = getIntent().getStringExtra("schema");
        if (stringExtra != null && (queryParameter = Uri.parse(stringExtra).getQueryParameter("container_event_extra_id")) != null) {
            ((BdpOpenSchemaTimelineManageService) BdpManager.getInst().getService(BdpOpenSchemaTimelineManageService.class)).addTimelineData(this.i, queryParameter, "mg_android_open_schema_host_stack_relay_activity_oncreate", System.currentTimeMillis());
        }
        try {
            configWindow();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.act.ope13", "com_minigame_merge_miniapp_activity_OpenSchemaHostStackRelayActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("OpenSchemaHostStackRelayActivity", "configWindow", th);
        }
        String stringExtra2 = getIntent().getStringExtra("intent_type");
        this.f8290t = getIntent().getBooleanExtra("is_landScape", false);
        boolean booleanExtra = getIntent().getBooleanExtra("need_turn_to_portrait", false);
        this.s = booleanExtra;
        if ((!booleanExtra || !this.f8290t) && this.f8290t) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 0);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        if (getIntent().getBooleanExtra("ignore_multi_jump", false)) {
            Intent intent = new Intent(this, (Class<?>) OpenSchemaRelayActivity.class);
            intent.putExtra("schema", getIntent().getStringExtra("schema"));
            intent.putExtra(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, getIntent().getStringExtra(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME));
            intent.putExtra("ignore_multi_jump", true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
        } else if (this.r && (str = this.q) != null) {
            if (!TextUtils.isEmpty(str)) {
                AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromUri = ProcessIpcUtil.generateAsyncIpcHandlerFromUri(Uri.parse(this.q));
                C0J9P iECLandingPageExecutor = ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).getIECLandingPageExecutor();
                if (iECLandingPageExecutor != null) {
                    iECLandingPageExecutor.LIZIZ();
                    if (iECLandingPageExecutor.LIZ(this, this.q, new C0J9Q(this, asyncIpcHandlerGenerateAsyncIpcHandlerFromUri))) {
                        BdpLogger.d("OpenSchemaHostStackRelayActivity", "openExcitingLandingPage success.");
                        if (asyncIpcHandlerGenerateAsyncIpcHandlerFromUri != null) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("miniGameOpenSchemaResult", "success");
                            asyncIpcHandlerGenerateAsyncIpcHandlerFromUri.callback(bundle2);
                        }
                    }
                }
                BdpLogger.d("OpenSchemaHostStackRelayActivity", "openExcitingLandingPage fail.");
                if (asyncIpcHandlerGenerateAsyncIpcHandlerFromUri != null) {
                    asyncIpcHandlerGenerateAsyncIpcHandlerFromUri.callback(null);
                }
                tryShowMiniAppActivity();
            } else {
                tryShowMiniAppActivity();
            }
        } else if ("intent_type_game_live".equals(stringExtra2)) {
            Intent intent2 = getIntent();
            AppBrandLogger.i("GLive.server.activity", "openGameLiveAuthH5");
            AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent2);
            IBdpLiveAuthService iBdpLiveAuthService = (IBdpLiveAuthService) BdpManager.getInst().getService(IBdpLiveAuthService.class);
            if (iBdpLiveAuthService == null) {
                AppBrandLogger.e("GLive.server.activity", "openGameLiveAuthH5: service is null");
                if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent != null) {
                    asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent.callback(new Bundle(), true);
                }
                tryShowMiniAppActivity();
            } else {
                iBdpLiveAuthService.authorize(Boolean.valueOf(intent2.getBooleanExtra("live_auth_sync", false)), this, new AObjectS301S0100000_10(asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent, 0));
            }
        } else {
            W3(new AObjectS736S0100000_11(this, 0));
        }
        FrameLayout frameLayout = new FrameLayout(this);
        try {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, frameLayout);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.act.ope13", "com_minigame_merge_miniapp_activity_OpenSchemaHostStackRelayActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, frameLayout);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.mi.me.m.act.ope13", "com_minigame_merge_miniapp_activity_OpenSchemaHostStackRelayActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("OpenSchemaHostStackRelayActivity", "retry setContentView", th2);
            }
            BdpLogger.e("OpenSchemaHostStackRelayActivity", "setContentView", th2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS43S0100000_6(this, 361));
        if (this.s && this.f8290t) {
            frameLayout.addView(new C492770JEa(this, getIntent().getStringExtra("from_app_name"), getIntent().getStringExtra("from_app_icon")));
            return;
        }
        final View view = new View(this);
        frameLayout.addView(view);
        final String stringExtra3 = getIntent().getStringExtra("ss_file_path");
        if (stringExtra3 != null) {
            AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "use snapshotFilePath from intent");
            C0J9U.LJFF(new Runnable() { // from class: X.0J9O
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.generateSnapShotView(view, stringExtra3);
                }
            }, ThreadPools.longIO(), true);
        } else {
            AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "fetchSnapShot");
            String str3 = this.i;
            String str4 = this.j;
            LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(str3);
            if (launchInfoLJIIIIZZ == null) {
                AppBrandLogger.e("OpenSchemaHostStackRelayActivity", "processInfo == null");
            } else {
                C483320Iqd.LIZ(launchInfoLJIIIIZZ.getProcessMonitor().processIdentity, str3, str4, new IpcBaseCallback<String>() { // from class: com.minigame.merge.miniapp.activity.OpenSchemaHostStackRelayActivity.5
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str5, String str6) {
                        if (i == 100) {
                            AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "getSnapshotIpcCallback");
                            if (str6 == null) {
                                AppBrandLogger.e("OpenSchemaHostStackRelayActivity", "no ssFilePath in callback");
                                return;
                            } else {
                                OpenSchemaHostStackRelayActivity.this.generateSnapShotView(view, str6);
                                return;
                            }
                        }
                        if (i == 104) {
                            BdpLogger.e("OpenSchemaHostStackRelayActivity", "onConnectError");
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ipc fail, message=");
                        sb.append(str5);
                        BdpLogger.e("OpenSchemaHostStackRelayActivity", StringBuilderCache.release(sb));
                    }
                });
            }
        }
        AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "waitForSnapshot");
        synchronized (this.p) {
            if (!this.c) {
                AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "waitForSnapshot begin wait");
                try {
                    this.p.wait(1000L);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.act.ope13", "wafosn", "java/lang/InterruptedException", ProfileManager.VERSION);
                    AppBrandLogger.eWithThrowable("OpenSchemaHostStackRelayActivity", "waitForSnapshot", e);
                }
                AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "waitForSnapshot end wait");
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void generateSnapShotView(final View view, String str) {
        try {
            AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "generateSnapShotView");
            final Bitmap bitmapLIZLLL = C491500J9d.LIZLLL(str, true);
            if (bitmapLIZLLL != null) {
                final BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmapLIZLLL);
                AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "generate snapshot");
                C0J9U.LJ(new Runnable() { // from class: X.0J9L
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "set snapshot view");
                        int width = bitmapLIZLLL.getWidth();
                        int height = bitmapLIZLLL.getHeight();
                        if (this.d.f8289m) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(width, height));
                        }
                        view.setBackground(bitmapDrawable);
                    }
                });
                AppBrandLogger.i("OpenSchemaHostStackRelayActivity", "run updateSnapshotRunnable");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.act.ope13", "gesnasho6v", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("OpenSchemaHostStackRelayActivity", "generateSnapShotView", th);
        }
        synchronized (this.p) {
            this.c = true;
            this.p.notifyAll();
        }
    }
}
