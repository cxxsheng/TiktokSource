package com.xiaomi.mipush.sdk;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;

/* loaded from: classes53.dex */
public class BridgeActivity extends Activity {
    public boolean com_xiaomi_mipush_sdk_BridgeActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_xiaomi_mipush_sdk_BridgeActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_xiaomi_mipush_sdk_BridgeActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_xiaomi_mipush_sdk_BridgeActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_xiaomi_mipush_sdk_BridgeActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_xiaomi_mipush_sdk_BridgeActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_xiaomi_mipush_sdk_BridgeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void com_xiaomi_mipush_sdk_BridgeActivity__onResume$___twin___() {
        Intent intent;
        super.onResume();
        try {
            try {
                Intent intent2 = getIntent();
                if (intent2 != null && (intent = (Intent) intent2.getParcelableExtra("mipush_serviceIntent")) != null) {
                    PushMessageHandler.a(getApplicationContext(), intent);
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        } finally {
            finish();
        }
    }

    public static void com_xiaomi_mipush_sdk_BridgeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(BridgeActivity bridgeActivity) {
        bridgeActivity.com_xiaomi_mipush_sdk_BridgeActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(bridgeActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_xiaomi_mipush_sdk_BridgeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(BridgeActivity bridgeActivity) {
        com_xiaomi_mipush_sdk_BridgeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(bridgeActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(bridgeActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_xiaomi_mipush_sdk_BridgeActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(BridgeActivity bridgeActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(bridgeActivity);
        bridgeActivity.com_xiaomi_mipush_sdk_BridgeActivity__onResume$___twin___();
    }

    public static void com_xiaomi_mipush_sdk_BridgeActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(BridgeActivity bridgeActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(bridgeActivity);
        bridgeActivity.com_xiaomi_mipush_sdk_BridgeActivity__onStart$___twin___();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        INVOKESPECIAL_com_xiaomi_mipush_sdk_BridgeActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = 1;
        attributes.width = 1;
        attributes.gravity = 51;
        window.setAttributes(attributes);
    }

    public static void INVOKESPECIAL_com_xiaomi_mipush_sdk_BridgeActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException unused) {
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static boolean com_xiaomi_mipush_sdk_BridgeActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(BridgeActivity bridgeActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), bridgeActivity.getClass().getName(), null);
        }
        return bridgeActivity.com_xiaomi_mipush_sdk_BridgeActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
