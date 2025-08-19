package com.ss.android.socialbase.appdownloader.view;

import X.C1261510ip8;
import X.C1261570ipE;
import android.content.res.Resources;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes53.dex */
public class MultiProcessDownloadTaskDeleteActivity extends DownloadTaskDeleteActivity {
    public boolean com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity__onResume$___twin___() throws Resources.NotFoundException {
        super.onResume();
    }

    public void com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity, android.app.Activity
    public void onResume() throws Resources.NotFoundException {
        com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity, android.app.Activity
    public void onStop() {
        com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(MultiProcessDownloadTaskDeleteActivity multiProcessDownloadTaskDeleteActivity) {
        com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(multiProcessDownloadTaskDeleteActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(multiProcessDownloadTaskDeleteActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.v.MultiProcessDownloadTaskDeleteActivity", "com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(MultiProcessDownloadTaskDeleteActivity multiProcessDownloadTaskDeleteActivity) throws Resources.NotFoundException {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(multiProcessDownloadTaskDeleteActivity);
        multiProcessDownloadTaskDeleteActivity.com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity__onResume$___twin___();
    }

    public static void com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(MultiProcessDownloadTaskDeleteActivity multiProcessDownloadTaskDeleteActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(multiProcessDownloadTaskDeleteActivity);
        multiProcessDownloadTaskDeleteActivity.com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity__onStart$___twin___();
    }

    public static void com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(MultiProcessDownloadTaskDeleteActivity multiProcessDownloadTaskDeleteActivity) {
        multiProcessDownloadTaskDeleteActivity.com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(multiProcessDownloadTaskDeleteActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.v.MultiProcessDownloadTaskDeleteActivity", "com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static boolean com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(MultiProcessDownloadTaskDeleteActivity multiProcessDownloadTaskDeleteActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), multiProcessDownloadTaskDeleteActivity.getClass().getName(), null);
        }
        return multiProcessDownloadTaskDeleteActivity.com_ss_android_socialbase_appdownloader_view_MultiProcessDownloadTaskDeleteActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
