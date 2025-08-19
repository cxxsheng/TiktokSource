package com.tt.miniapp.tmatest;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TmaTestActivity extends Activity {
    public static final Companion Companion = new Companion();

    public boolean com_tt_miniapp_tmatest_TmaTestActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_tmatest_TmaTestActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_tt_miniapp_tmatest_TmaTestActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_tt_miniapp_tmatest_TmaTestActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_tt_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_tt_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_tt_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private final void waitSecondsAndFinish() {
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.tmatest.TmaTestActivity.waitSecondsAndFinish.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TmaTestActivity.this.finish();
            }
        }, PageSessionHandleDelay.DEFAULT);
    }

    public static void com_tt_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(TmaTestActivity tmaTestActivity) {
        com_tt_miniapp_tmatest_TmaTestActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(tmaTestActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(tmaTestActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.tma.tma10", "com_tt_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(TmaTestActivity tmaTestActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(tmaTestActivity);
        tmaTestActivity.com_tt_miniapp_tmatest_TmaTestActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(TmaTestActivity tmaTestActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(tmaTestActivity);
        tmaTestActivity.com_tt_miniapp_tmatest_TmaTestActivity__onStart$___twin___();
    }

    public static void com_tt_miniapp_tmatest_TmaTestActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(TmaTestActivity tmaTestActivity) {
        tmaTestActivity.com_tt_miniapp_tmatest_TmaTestActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(tmaTestActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.tma.tma10", "com_tt_miniapp_tmatest_TmaTestActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        INVOKESPECIAL_com_tt_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0172);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("message");
        if (stringExtra != null && stringExtra.length() != 0) {
            ToastManager.Companion.getGlobalInstance().showToast(this, stringExtra, 1L);
            waitSecondsAndFinish();
        } else {
            finish();
        }
    }

    public static final class Companion {
        public final void showToast(Context context, String message) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(message, "message");
            try {
                Intent intent = new Intent(context, (Class<?>) TmaTestActivity.class);
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.putExtra("message", message);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tma.tma5", "stoa", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void INVOKESPECIAL_com_tt_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tma.tma10", "INVOKESPECIAL_com_tt_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static boolean com_tt_miniapp_tmatest_TmaTestActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(TmaTestActivity tmaTestActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), tmaTestActivity.getClass().getName(), null);
        }
        return tmaTestActivity.com_tt_miniapp_tmatest_TmaTestActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
