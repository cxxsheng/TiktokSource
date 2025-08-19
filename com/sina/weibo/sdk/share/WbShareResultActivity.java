package com.sina.weibo.sdk.share;

import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.sina.weibo.sdk.utils.LogUtil;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes3.dex */
public class WbShareResultActivity extends BaseActivity {
    public boolean com_sina_weibo_sdk_share_WbShareResultActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_sina_weibo_sdk_share_WbShareResultActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_sina_weibo_sdk_share_WbShareResultActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_sina_weibo_sdk_share_WbShareResultActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_sina_weibo_sdk_share_WbShareResultActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_sina_weibo_sdk_share_WbShareResultActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_sina_weibo_sdk_share_WbShareResultActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.sina.weibo.sdk.share.BaseActivity, android.app.Activity
    public void onStop() {
        com_sina_weibo_sdk_share_WbShareResultActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_sina_weibo_sdk_share_WbShareResultActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(WbShareResultActivity wbShareResultActivity) {
        wbShareResultActivity.com_sina_weibo_sdk_share_WbShareResultActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(wbShareResultActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_sina_weibo_sdk_share_WbShareResultActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(WbShareResultActivity wbShareResultActivity) {
        com_sina_weibo_sdk_share_WbShareResultActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(wbShareResultActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(wbShareResultActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_sina_weibo_sdk_share_WbShareResultActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(WbShareResultActivity wbShareResultActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(wbShareResultActivity);
        wbShareResultActivity.com_sina_weibo_sdk_share_WbShareResultActivity__onResume$___twin___();
    }

    public static void com_sina_weibo_sdk_share_WbShareResultActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(WbShareResultActivity wbShareResultActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(wbShareResultActivity);
        wbShareResultActivity.com_sina_weibo_sdk_share_WbShareResultActivity__onStart$___twin___();
    }

    @Override // com.sina.weibo.sdk.share.BaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchFieldException, SecurityException {
        Intent intent;
        ExportedComposeEntry.onExportedActivityInlet(this);
        super.onCreate(bundle);
        LogUtil.i("Share", "startShareResultActivity");
        try {
            intent = getIntent();
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (intent.getIntExtra("startFlag", -1) == 0) {
            finish();
            return;
        }
        if ("com.sina.weibo.sdk.action.ACTION_SDK_REQ_ACTIVITY".equals(intent.getAction())) {
            intent.setClass(this, WbShareTransActivity.class);
        } else {
            intent.setClass(this, WbShareToStoryActivity.class);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
        finish();
    }

    public static boolean com_sina_weibo_sdk_share_WbShareResultActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(WbShareResultActivity wbShareResultActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), wbShareResultActivity.getClass().getName(), null);
        }
        return wbShareResultActivity.com_sina_weibo_sdk_share_WbShareResultActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
