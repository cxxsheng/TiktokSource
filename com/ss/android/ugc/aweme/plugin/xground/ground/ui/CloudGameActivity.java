package com.ss.android.ugc.aweme.plugin.xground.ground.ui;

import X.AbstractActivityC1298700jn7;
import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.content.res.Configuration;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.plugin.xground.ground.ui.CloudGameActivity;
import com.ss.android.ugc.aweme.plugin.xground.ground.ui.CloudGameStackHoldActivity;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGamePlayer;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CloudGameActivity extends AbstractActivityC1298700jn7 {
    public static final /* synthetic */ int e = 0;

    @Override // X.AbstractActivityC1298700jn7
    public final void Y3() {
        CloudGamePlayer cloudGamePlayer = this.b;
        if (cloudGamePlayer != null) {
            cloudGamePlayer.reEnterCloudGame();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        CloudGamePlayer cloudGamePlayer = this.b;
        if (cloudGamePlayer != null && cloudGamePlayer.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC1298700jn7, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.xg.gro4.ui.CloudGameActivity", "com_ss_android_ugc_aweme_plugin_xground_ground_ui_CloudGameActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.plu.xg.gro4.ui.CloudGameActivity", "com_ss_android_ugc_aweme_plugin_xground_ground_ui_CloudGameActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        W3(intent);
    }

    @Override // X.AbstractActivityC1298700jn7
    public final void Z3(CloudGameInfo cloudGameInfo) {
        Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
        CloudGamePlayer cloudGamePlayer = this.b;
        if (cloudGamePlayer != null) {
            cloudGamePlayer.showReserveView(cloudGameInfo);
        }
    }

    @Override // X.AbstractActivityC1298700jn7
    public final void a4(CloudGameInfo cloudGameInfo) {
        Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
        CloudGamePlayer cloudGamePlayer = this.b;
        if (cloudGamePlayer != null) {
            cloudGamePlayer.resetCloudGameInfo(cloudGameInfo);
        }
    }

    @Override // X.AbstractActivityC1298700jn7
    public final void X3(final CloudGameInfo cloudGameInfo) {
        Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
        super.X3(cloudGameInfo);
        CloudGamePlayer cloudGamePlayer = this.b;
        if (cloudGamePlayer != null) {
            cloudGamePlayer.unBindHost();
        }
        CloudGamePlayer cloudGamePlayerCreateCloudGamePlayer = XGroundPlayerService.Companion.get().createCloudGamePlayer(this, cloudGameInfo);
        if (cloudGamePlayerCreateCloudGamePlayer != null) {
            cloudGamePlayerCreateCloudGamePlayer.bindHost(new CloudGamePlayer.Host() { // from class: X.0jn9
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGamePlayer.Host
                public final void reserveGame(CloudGameInfo cloudGameInfo2) {
                    this.LIZ.c = cloudGameInfo2;
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGamePlayer.Host
                public final void reStart(CloudGameInfo cloudGameInfo2) {
                    if (cloudGameInfo2 == null) {
                        this.LIZ.X3(cloudGameInfo);
                    } else {
                        this.LIZ.X3(cloudGameInfo2);
                    }
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGamePlayer.Host
                public final void exitGame(boolean z) {
                    if (z) {
                        this.LIZ.finish();
                        return;
                    }
                    CloudGameActivity cloudGameActivity = this.LIZ;
                    cloudGameActivity.getClass();
                    try {
                        Intent intent = new Intent(cloudGameActivity, (Class<?>) CloudGameStackHoldActivity.class);
                        intent.addFlags(268435456);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(cloudGameActivity, intent);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.plu.xg.gro4.ui.CloudGameActivity", "restorePreviousStack", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        cloudGameActivity.finish();
                    }
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, cloudGamePlayerCreateCloudGamePlayer.getView());
        } else {
            cloudGamePlayerCreateCloudGamePlayer = null;
        }
        this.b = cloudGamePlayerCreateCloudGamePlayer;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.plu.xg.gro4.ui.CloudGameActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_plugin_xground_ground_ui_CloudGameActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        CloudGamePlayer cloudGamePlayer = this.b;
        if (cloudGamePlayer != null) {
            cloudGamePlayer.onConfigurationChanged(newConfig);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CloudGameActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
