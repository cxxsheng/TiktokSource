package com.bytedance.android.xrtc.notification;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1306860k0H;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.xrsdk.api.model.SecurityCallInfo;
import com.bytedance.android.xrsdk.api.sdk.EndCallReason;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;

/* loaded from: classes22.dex */
public final class XrtcNotificationHostActivity extends AppCompatActivity {
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.xrt.no.xrt11", "com_bytedance_android_xrtc_notification_XrtcNotificationHostActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.xrt.no.xrt11", "com_bytedance_android_xrtc_notification_XrtcNotificationHostActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Intent intent;
        SecurityCallInfo securityCallInfo;
        String name = XrtcNotificationHostActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d4577);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow())) | 1024 | 256);
        getWindow().setStatusBarColor(0);
        new C1306860k0H(findViewById(android.R.id.content));
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        xrALogGlobal.LJFF("_XrtcNotificationHostActivity", "onCreate", true);
        Intent intent2 = getIntent();
        if (intent2 != null && (securityCallInfo = (SecurityCallInfo) intent2.getParcelableExtra("notification_target_securityCall")) != null) {
            String roomId = securityCallInfo.getRoomId();
            String schema = securityCallInfo.getSchema();
            IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
            if (iXrtcSdkServiceLJ != null) {
                iXrtcSdkServiceLJ.LJJJJIZL(EndCallReason.REASON_SECURITY_CALL_PICKUP.getValue(), roomId);
            }
            SmartRouter.buildRoute(this, schema).open();
            finish();
        }
        Intent intent3 = getIntent();
        if (intent3 != null && (intent = (Intent) intent3.getParcelableExtra("notification_target_intent")) != null) {
            ALambdaS501S0200000_28 aLambdaS501S0200000_28 = new ALambdaS501S0200000_28(this, intent, 2);
            ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(this, 13);
            xrALogGlobal.LJFF("_XrtcNotificationHostActivity", "checkExitWatchLiveForNotification", true);
            IXrtcSdkService iXrtcSdkServiceLJ2 = XrtcSdkProxy.LJ();
            if (iXrtcSdkServiceLJ2 != null) {
                iXrtcSdkServiceLJ2.LJJIJL(new ALambdaS859S0100000_28(aLambdaS859S0100000_28, (Function0<Unit>) 12), new ALambdaS912S0100000_28(aLambdaS501S0200000_28, (Function1<? super Bundle, Unit>) 5));
                return;
            }
            return;
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), XrtcNotificationHostActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
