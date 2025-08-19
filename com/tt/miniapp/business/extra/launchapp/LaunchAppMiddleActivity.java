package com.tt.miniapp.business.extra.launchapp;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAppJumpService;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.bdp.serviceapi.hostimpl.router.helper.OpenMarketHelper;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpOpenMarketCallback;
import com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.util.ToolUtils;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes3.dex */
public final class LaunchAppMiddleActivity extends AppCompatActivity {
    public static final Companion Companion = new Companion();
    public String mExceptionStack;

    public static final class Companion {
    }

    public boolean com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity__onStart$___twin___() {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
    }

    public static void com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(LaunchAppMiddleActivity launchAppMiddleActivity) {
        com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(launchAppMiddleActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(launchAppMiddleActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.bu.ext15.lau6.lau13", "com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(LaunchAppMiddleActivity launchAppMiddleActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(launchAppMiddleActivity);
        launchAppMiddleActivity.com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(LaunchAppMiddleActivity launchAppMiddleActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(launchAppMiddleActivity);
        launchAppMiddleActivity.com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity__onStart$___twin___();
    }

    public static void com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(LaunchAppMiddleActivity launchAppMiddleActivity) {
        launchAppMiddleActivity.com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(launchAppMiddleActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.bu.ext15.lau6.lau13", "com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("LaunchAppMiddleActivity intent null", new Object[0]);
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("bdp_launch_app_scheme");
        if (stringExtra == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("LaunchAppMiddleActivity intent KEY_SCHEME null", new Object[0]);
                return;
            }
            return;
        }
        Uri uri = Uri.parse(stringExtra);
        String stringExtra2 = intent.getStringExtra("bdp_launch_app_package_ame");
        if (stringExtra2 == null) {
            stringExtra2 = OpenMarketHelper.getMarketPackage(uri);
        }
        AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromUri = ProcessIpcUtil.generateAsyncIpcHandlerFromUri(uri);
        Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("miniapp_schema", getIntent().getStringExtra("bdp_miniapp_schema")));
        if (StringsKt__StringsJVMKt.startsWith$default(stringExtra, "market://details", false, 2, null) && stringExtra2 != null) {
            openMarket(asyncIpcHandlerGenerateAsyncIpcHandlerFromUri, stringExtra2, mapMapOf);
            return;
        }
        int iLaunchApp = launchApp(stringExtra, stringExtra2, mapMapOf);
        if (asyncIpcHandlerGenerateAsyncIpcHandlerFromUri != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("result", iLaunchApp);
            if (iLaunchApp == 3 && !TextUtils.isEmpty(this.mExceptionStack)) {
                bundle2.putString(BgAudioManagerClient.API_CALLBACK_ERRMSG, this.mExceptionStack);
            }
            asyncIpcHandlerGenerateAsyncIpcHandlerFromUri.callback(bundle2);
        } else {
            DebugUtil.outputError("LaunchAppMiddleActivity", "asyncIpcHandler ==null");
        }
        finish();
    }

    public static void com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(LaunchAppMiddleActivity launchAppMiddleActivity, Bundle bundle) {
        String name = launchAppMiddleActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(launchAppMiddleActivity.getSupportFragmentManager());
        }
        launchAppMiddleActivity.com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity__onCreate$___twin___(bundle);
    }

    public static boolean com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(LaunchAppMiddleActivity launchAppMiddleActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), launchAppMiddleActivity.getClass().getName(), null);
        }
        return launchAppMiddleActivity.com_tt_miniapp_business_extra_launchapp_LaunchAppMiddleActivity__onKeyDown$___twin___(i, keyEvent);
    }

    private final void openMarket(final AsyncIpcHandler asyncIpcHandler, String str, final Map<String, String> map) {
        if (asyncIpcHandler == null) {
            DebugUtil.outputError("LaunchAppMiddleActivity", "asyncIpcHandler ==null");
        }
        ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openMarket(this, str, new BdpOpenMarketCallback() { // from class: com.tt.miniapp.business.extra.launchapp.LaunchAppMiddleActivity.openMarket.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpOpenMarketCallback
            public void onFail(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                AsyncIpcHandler asyncIpcHandler2 = asyncIpcHandler;
                if (asyncIpcHandler2 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("result", 4);
                    bundle.putString(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
                    asyncIpcHandler2.callback(bundle);
                }
                this.finish();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpOpenMarketCallback
            public void startActivity(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).injectRouteOutParamIntent("16451330", "openMarket", intent);
                ((BdpBpeaAppJumpService) BdpManager.getInst().getService(BdpBpeaAppJumpService.class)).startActivity(context, intent, "bpea-miniapp_launchApp_startActivity", map);
                AsyncIpcHandler asyncIpcHandler2 = asyncIpcHandler;
                if (asyncIpcHandler2 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("result", 1);
                    asyncIpcHandler2.callback(bundle);
                }
                this.finish();
            }
        });
    }

    private final int launchApp(String str, String str2, Map<String, String> map) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.putExtra("start_only_for_android", true);
            intent.addFlags(268435456);
            intent.setData(Uri.parse(str));
            if (str2 != null) {
                intent.setPackage(str2);
            }
            if (ToolUtils.hasPermissionQueryAllPackages(getApplicationContext()) && getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == null) {
                return 2;
            }
            ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).injectRouteOutParamIntent("16451330", "launchApp", intent);
            ((BdpBpeaAppJumpService) BdpManager.getInst().getService(BdpBpeaAppJumpService.class)).startActivity((Activity) this, intent, "bpea-miniapp_launchApp_startActivity", (Map<String, ? extends Object>) map);
            return 1;
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.bu.ext15.lau6.lau13", "lauapp", "java/lang/RuntimeException", ProfileManager.VERSION);
            BdpLogger.e("LaunchAppMiddleActivity", e);
            return 2;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.bu.ext15.lau6.lau13", "lauapp", "java/lang/Exception", ProfileManager.VERSION);
            this.mExceptionStack = StackUtil.getStackInfoFromThrowable(e2, 0, 5);
            return 3;
        }
    }
}
