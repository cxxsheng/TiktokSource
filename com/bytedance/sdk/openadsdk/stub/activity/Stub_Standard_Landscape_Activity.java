package com.bytedance.sdk.openadsdk.stub.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.activity.GenerateProxyActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes14.dex */
public class Stub_Standard_Landscape_Activity extends GenerateProxyActivity {
    public boolean com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity__onResume$___twin___() {
        super.onResume();
    }

    public void com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity__onStart$___twin___() {
        super.onStart();
    }

    public void com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.bytedance.pangle.activity.GenerateProxyActivity, com.bytedance.pangle.activity.b
    public String getPluginPkgName() {
        return "com.byted.pangle";
    }

    @Override // com.bytedance.pangle.activity.GenerateProxyActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.bytedance.pangle.activity.GenerateProxyActivity, android.app.Activity
    public void onResume() {
        com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.bytedance.pangle.activity.GenerateProxyActivity, android.app.Activity
    public void onStart() {
        com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.bytedance.pangle.activity.GenerateProxyActivity, android.app.Activity
    public void onStop() {
        com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(Stub_Standard_Landscape_Activity stub_Standard_Landscape_Activity) {
        com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(stub_Standard_Landscape_Activity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(stub_Standard_Landscape_Activity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.stub.act.Stub_Standard_Landscape_Activity", "com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(Stub_Standard_Landscape_Activity stub_Standard_Landscape_Activity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(stub_Standard_Landscape_Activity);
        stub_Standard_Landscape_Activity.com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity__onResume$___twin___();
    }

    public static void com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(Stub_Standard_Landscape_Activity stub_Standard_Landscape_Activity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(stub_Standard_Landscape_Activity);
        stub_Standard_Landscape_Activity.com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity__onStart$___twin___();
    }

    public static void com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(Stub_Standard_Landscape_Activity stub_Standard_Landscape_Activity) {
        stub_Standard_Landscape_Activity.com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(stub_Standard_Landscape_Activity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.stub.act.Stub_Standard_Landscape_Activity", "com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static boolean com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(Stub_Standard_Landscape_Activity stub_Standard_Landscape_Activity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), stub_Standard_Landscape_Activity.getClass().getName(), null);
        }
        return stub_Standard_Landscape_Activity.com_bytedance_sdk_openadsdk_stub_activity_Stub_Standard_Landscape_Activity__onKeyDown$___twin___(i, keyEvent);
    }
}
