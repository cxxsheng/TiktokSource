package com.tt.miniapp.activity;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;

/* loaded from: classes4.dex */
public class OpenSchemaRelayActivity extends AbsOpenSchemaRelayActivity {
    public Runnable mAutoShowMiniAppRunnable = new Runnable() { // from class: com.tt.miniapp.activity.OpenSchemaRelayActivity.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            BdpLogger.i("OpenSchemaRelayActivity", "AutoShowMiniApp");
            if (!OpenSchemaRelayActivity.this.isFinishing()) {
                OpenSchemaRelayActivity.this.finish();
            }
        }
    };
    public boolean mIgnoreMultiJump;

    public boolean com_tt_miniapp_activity_OpenSchemaRelayActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_activity_OpenSchemaRelayActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_tt_miniapp_activity_OpenSchemaRelayActivity__onStart$___twin___() {
        super.onStart();
    }

    @Override // com.tt.miniapp.activity.AbsOpenSchemaRelayActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_activity_OpenSchemaRelayActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_activity_OpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapp_activity_OpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapp_activity_OpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.tt.miniapp.activity.AbsOpenSchemaRelayActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_activity_OpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void com_tt_miniapp_activity_OpenSchemaRelayActivity__onStop$___twin___() {
        super.onStop();
        BdpLogger.i("OpenSchemaRelayActivity", "onStop");
        if (!isFinishing()) {
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        BdpLogger.i("OpenSchemaRelayActivity", "onPause");
        if (this.mIgnoreMultiJump) {
            BdpPool.cancelRunnable(this.mAutoShowMiniAppRunnable);
            BdpPool.postMain(this, 1000L, this.mAutoShowMiniAppRunnable);
        }
    }

    public static void com_tt_miniapp_activity_OpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(OpenSchemaRelayActivity openSchemaRelayActivity) {
        com_tt_miniapp_activity_OpenSchemaRelayActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(openSchemaRelayActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(openSchemaRelayActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.act.OpenSchemaRelayActivity", "com_tt_miniapp_activity_OpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_activity_OpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(OpenSchemaRelayActivity openSchemaRelayActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(openSchemaRelayActivity);
        openSchemaRelayActivity.com_tt_miniapp_activity_OpenSchemaRelayActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_activity_OpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(OpenSchemaRelayActivity openSchemaRelayActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(openSchemaRelayActivity);
        openSchemaRelayActivity.com_tt_miniapp_activity_OpenSchemaRelayActivity__onStart$___twin___();
    }

    public static void com_tt_miniapp_activity_OpenSchemaRelayActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(OpenSchemaRelayActivity openSchemaRelayActivity) {
        openSchemaRelayActivity.com_tt_miniapp_activity_OpenSchemaRelayActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(openSchemaRelayActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.act.OpenSchemaRelayActivity", "com_tt_miniapp_activity_OpenSchemaRelayActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void com_tt_miniapp_activity_OpenSchemaRelayActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        BdpLogger.i("OpenSchemaRelayActivity", "onCreate");
        this.mIgnoreMultiJump = getIntent().getBooleanExtra("ignore_multi_jump", false);
        boolean zOpenSchema = openSchema();
        if (this.mIgnoreMultiJump && zOpenSchema) {
            View view = new View(this);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.tt.miniapp.activity.OpenSchemaRelayActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    com_tt_miniapp_activity_OpenSchemaRelayActivity$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                }

                public void com_tt_miniapp_activity_OpenSchemaRelayActivity$2__onClick$___twin___(View view2) {
                    BdpLogger.i("OpenSchemaRelayActivity", "finish RelayActivity by user click mFromAppId:");
                    if (!OpenSchemaRelayActivity.this.isFinishing()) {
                        OpenSchemaRelayActivity.this.finish();
                    }
                }

                public static void com_tt_miniapp_activity_OpenSchemaRelayActivity$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_activity_OpenSchemaRelayActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                    } else {
                        OperateMonitor.onClick(view2, anonymousClass2.getClass().getName());
                        com_tt_miniapp_activity_OpenSchemaRelayActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                    }
                }

                public static void com_tt_miniapp_activity_OpenSchemaRelayActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view2) {
                    String simpleName;
                    anonymousClass2.com_tt_miniapp_activity_OpenSchemaRelayActivity$2__onClick$___twin___(view2);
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.act.OpenSchemaRelayActivity$2", "com_tt_miniapp_activity_OpenSchemaRelayActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            BdpPool.postMain(PageSessionHandleDelay.DEFAULT, this.mAutoShowMiniAppRunnable);
            return;
        }
        finish();
    }

    public static void com_tt_miniapp_activity_OpenSchemaRelayActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(OpenSchemaRelayActivity openSchemaRelayActivity, Bundle bundle) {
        String name = openSchemaRelayActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(openSchemaRelayActivity.getSupportFragmentManager());
        }
        openSchemaRelayActivity.com_tt_miniapp_activity_OpenSchemaRelayActivity__onCreate$___twin___(bundle);
    }

    public static boolean com_tt_miniapp_activity_OpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(OpenSchemaRelayActivity openSchemaRelayActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), openSchemaRelayActivity.getClass().getName(), null);
        }
        return openSchemaRelayActivity.com_tt_miniapp_activity_OpenSchemaRelayActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
