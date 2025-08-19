package com.ss.android.downloadlib.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes22.dex */
public class JumpKllkActivity extends TTDelegateActivity {
    public boolean com_ss_android_downloadlib_activity_JumpKllkActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_downloadlib_activity_JumpKllkActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_ss_android_downloadlib_activity_JumpKllkActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_downloadlib_activity_JumpKllkActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_downloadlib_activity_JumpKllkActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_ss_android_downloadlib_activity_JumpKllkActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_ss_android_downloadlib_activity_JumpKllkActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.ss.android.downloadlib.activity.TTDelegateActivity, android.app.Activity
    public void onStop() {
        com_ss_android_downloadlib_activity_JumpKllkActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        AppDownloadUtils.safeFinish(this);
    }

    @Override // com.ss.android.downloadlib.activity.TTDelegateActivity
    public void handleIntent() {
        Intent intent = getIntent();
        if (intent == null) {
            TTDownloaderMonitor.inst().monitorDataError("handleIntent is null");
            AppDownloadUtils.safeFinish(this);
            return;
        }
        String stringExtra = intent.getStringExtra("p");
        long longExtra = intent.getLongExtra("id", 0L);
        if (TextUtils.isEmpty(stringExtra) || longExtra == 0) {
            TTDownloaderMonitor.inst().monitorDataError("getPackage or id is null");
            AppDownloadUtils.safeFinish(this);
        }
        intent.getBooleanExtra("dl", false);
        intent.getStringExtra("bk");
        if (GlobalInfo.getDownloadSettings().optInt("ab", 0) == 1) {
            return;
        }
        AppDownloadUtils.safeFinish(this);
    }

    public static void com_ss_android_downloadlib_activity_JumpKllkActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(JumpKllkActivity jumpKllkActivity) {
        com_ss_android_downloadlib_activity_JumpKllkActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(jumpKllkActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(jumpKllkActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.act.JumpKllkActivity", "com_ss_android_downloadlib_activity_JumpKllkActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_downloadlib_activity_JumpKllkActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(JumpKllkActivity jumpKllkActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(jumpKllkActivity);
        jumpKllkActivity.com_ss_android_downloadlib_activity_JumpKllkActivity__onResume$___twin___();
    }

    public static void com_ss_android_downloadlib_activity_JumpKllkActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(JumpKllkActivity jumpKllkActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(jumpKllkActivity);
        jumpKllkActivity.com_ss_android_downloadlib_activity_JumpKllkActivity__onStart$___twin___();
    }

    public static void com_ss_android_downloadlib_activity_JumpKllkActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(JumpKllkActivity jumpKllkActivity) {
        jumpKllkActivity.com_ss_android_downloadlib_activity_JumpKllkActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(jumpKllkActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.act.JumpKllkActivity", "com_ss_android_downloadlib_activity_JumpKllkActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static boolean com_ss_android_downloadlib_activity_JumpKllkActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(JumpKllkActivity jumpKllkActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), jumpKllkActivity.getClass().getName(), null);
        }
        return jumpKllkActivity.com_ss_android_downloadlib_activity_JumpKllkActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
