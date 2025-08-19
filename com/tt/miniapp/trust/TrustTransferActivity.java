package com.tt.miniapp.trust;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.activity.BdpHostTopActivityService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class TrustTransferActivity extends FragmentActivity {
    public static ConcurrentHashMap<String, DistrustedCallback> idCallback = new ConcurrentHashMap<>();

    public boolean com_tt_miniapp_trust_TrustTransferActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_trust_TrustTransferActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_tt_miniapp_trust_TrustTransferActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_trust_TrustTransferActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_trust_TrustTransferActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapp_trust_TrustTransferActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapp_trust_TrustTransferActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_trust_TrustTransferActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void com_tt_miniapp_trust_TrustTransferActivity__onResume$___twin___() {
        super.onResume();
    }

    public void initTranslucentStatusBar() {
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) | 8192);
        }
    }

    public static void com_tt_miniapp_trust_TrustTransferActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(TrustTransferActivity trustTransferActivity) {
        com_tt_miniapp_trust_TrustTransferActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(trustTransferActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(trustTransferActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.tru.TrustTransferActivity", "com_tt_miniapp_trust_TrustTransferActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_trust_TrustTransferActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(TrustTransferActivity trustTransferActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(trustTransferActivity);
        trustTransferActivity.com_tt_miniapp_trust_TrustTransferActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_trust_TrustTransferActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(TrustTransferActivity trustTransferActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(trustTransferActivity);
        trustTransferActivity.com_tt_miniapp_trust_TrustTransferActivity__onStart$___twin___();
    }

    public static void com_tt_miniapp_trust_TrustTransferActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(TrustTransferActivity trustTransferActivity) {
        trustTransferActivity.com_tt_miniapp_trust_TrustTransferActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(trustTransferActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.tru.TrustTransferActivity", "com_tt_miniapp_trust_TrustTransferActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void com_tt_miniapp_trust_TrustTransferActivity__onCreate$___twin___(Bundle bundle) {
        DistrustedCallback distrustedCallback;
        ArrayList arrayList;
        initTranslucentStatusBar();
        overridePendingTransition(R.anim.microapp_i_slide_in_right, 0);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("interceptTaskId");
        String stringExtra2 = intent.getStringExtra("version");
        boolean booleanExtra = intent.getBooleanExtra("is_v3", false);
        int intExtra = intent.getIntExtra("fullscreen_page_trust_level", 0);
        Serializable serializableExtra = intent.getSerializableExtra("fullscreen_page_content");
        String stringExtra3 = intent.getStringExtra("fullscreen_page_mpname");
        SchemaInfo schemaInfo = SchemaInfo.parse(intent.getStringExtra("fullscreen_page_schema"));
        String stringExtra4 = intent.getStringExtra("KEY_ID");
        if (stringExtra4 != null) {
            distrustedCallback = idCallback.get(stringExtra4);
        } else {
            distrustedCallback = null;
        }
        TrustEventHelper.INSTANCE.mpH5ReminderShow(schemaInfo, intExtra, stringExtra3, stringExtra, stringExtra2, booleanExtra);
        super.onCreate(bundle);
        if (serializableExtra instanceof ArrayList) {
            arrayList = (ArrayList) serializableExtra;
        } else {
            arrayList = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, new FullPageDistrustView(this, intExtra, arrayList, schemaInfo, stringExtra3, distrustedCallback, stringExtra, stringExtra2, booleanExtra));
    }

    public static void com_tt_miniapp_trust_TrustTransferActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(TrustTransferActivity trustTransferActivity, Bundle bundle) {
        String name = trustTransferActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(trustTransferActivity.getSupportFragmentManager());
        }
        trustTransferActivity.com_tt_miniapp_trust_TrustTransferActivity__onCreate$___twin___(bundle);
    }

    public static boolean startTransferActivity(Intent intent, DistrustedCallback distrustedCallback) {
        String string = UUID.randomUUID().toString();
        idCallback.put(string, distrustedCallback);
        intent.putExtra("KEY_ID", string);
        Activity hostTopActivity = ((BdpHostTopActivityService) BdpManager.getInst().getService(BdpHostTopActivityService.class)).getHostTopActivity();
        if (hostTopActivity == null) {
            Context application = BdpBaseApp.getApplication();
            if (application != null) {
                intent.setFlags(268435456);
                intent.setClass(application, TrustTransferActivity.class);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application, intent);
                return true;
            }
            return false;
        }
        intent.setClass(hostTopActivity, TrustTransferActivity.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(hostTopActivity, intent);
        return true;
    }

    public static boolean com_tt_miniapp_trust_TrustTransferActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(TrustTransferActivity trustTransferActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), trustTransferActivity.getClass().getName(), null);
        }
        return trustTransferActivity.com_tt_miniapp_trust_TrustTransferActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public static boolean handleAppDistrustedFullScreen(boolean z, DistrustedCallback distrustedCallback, int i, ArrayList<String> arrayList, String str, String str2, String str3, String str4) {
        Intent intent = new Intent();
        intent.putExtra("is_v3", z);
        intent.putExtra("fullscreen_page_trust_level", i);
        if (arrayList != null) {
            intent.putExtra("fullscreen_page_content", arrayList);
        }
        intent.putExtra("fullscreen_page_schema", str);
        intent.putExtra("fullscreen_page_mpname", str2);
        intent.putExtra("interceptTaskId", str3);
        intent.putExtra("version", str4);
        return startTransferActivity(intent, distrustedCallback);
    }
}
