package com.ss.android.socialbase.appdownloader.view;

import X.C1261510ip8;
import X.C1261570ipE;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes53.dex */
public class MultiProcessJumpUnknownSourceActivity extends JumpUnknownSourceActivity {
    public boolean com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.ss.android.socialbase.appdownloader.view.JumpUnknownSourceActivity, android.app.Activity
    public void onResume() {
        com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.ss.android.socialbase.appdownloader.view.JumpUnknownSourceActivity, android.app.Activity
    public void onStop() {
        com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(MultiProcessJumpUnknownSourceActivity multiProcessJumpUnknownSourceActivity) {
        com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(multiProcessJumpUnknownSourceActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(multiProcessJumpUnknownSourceActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.v.MultiProcessJumpUnknownSourceActivity", "com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(MultiProcessJumpUnknownSourceActivity multiProcessJumpUnknownSourceActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(multiProcessJumpUnknownSourceActivity);
        multiProcessJumpUnknownSourceActivity.com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity__onResume$___twin___();
    }

    public static void com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(MultiProcessJumpUnknownSourceActivity multiProcessJumpUnknownSourceActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(multiProcessJumpUnknownSourceActivity);
        multiProcessJumpUnknownSourceActivity.com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity__onStart$___twin___();
    }

    public static void com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(MultiProcessJumpUnknownSourceActivity multiProcessJumpUnknownSourceActivity) {
        multiProcessJumpUnknownSourceActivity.com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(multiProcessJumpUnknownSourceActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.v.MultiProcessJumpUnknownSourceActivity", "com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static boolean com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(MultiProcessJumpUnknownSourceActivity multiProcessJumpUnknownSourceActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), multiProcessJumpUnknownSourceActivity.getClass().getName(), null);
        }
        return multiProcessJumpUnknownSourceActivity.com_ss_android_socialbase_appdownloader_view_MultiProcessJumpUnknownSourceActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
