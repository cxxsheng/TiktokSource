package com.tt.miniapp.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.view.swipeback.SwipeBackActivity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class TriggerMiniAppOnStopBaseActivity extends SwipeBackActivity {
    public BdpAppContext mAppContext;

    public void com_tt_miniapp_activity_TriggerMiniAppOnStopBaseActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_activity_TriggerMiniAppOnStopBaseActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_activity_TriggerMiniAppOnStopBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public Object getAppContextOrAppContextUniqueId() {
        return this.mAppContext;
    }

    @Override // com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && !((ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)).isBackground()) {
            if (bdpAppContext instanceof MiniAppContext) {
                ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getBdpAppView().onStop();
            }
            ((ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)).enterBackground();
            ((ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)).triggerActivityOnStop();
        }
    }

    public static void com_tt_miniapp_activity_TriggerMiniAppOnStopBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(TriggerMiniAppOnStopBaseActivity triggerMiniAppOnStopBaseActivity) {
        triggerMiniAppOnStopBaseActivity.com_tt_miniapp_activity_TriggerMiniAppOnStopBaseActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(triggerMiniAppOnStopBaseActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.act.TriggerMiniAppOnStopBaseActivity", "com_tt_miniapp_activity_TriggerMiniAppOnStopBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        String stringExtra;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        Intent intent = getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("key_unique_id");
        } else {
            stringExtra = null;
        }
        outState.putString("key_unique_id", stringExtra);
    }

    public void com_tt_miniapp_activity_TriggerMiniAppOnStopBaseActivity__onCreate$___twin___(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        String str = "";
        if (bundle != null) {
            String string = bundle.getString("key_unique_id");
            if (string == null) {
                string = "";
            }
            this.mAppContext = AppContextManager.getAppContextByUniqueId(string);
        }
        if (this.mAppContext == null) {
            Intent intent = getIntent();
            if (intent != null && (stringExtra = intent.getStringExtra("key_unique_id")) != null) {
                str = stringExtra;
            }
            this.mAppContext = AppContextManager.getAppContextByUniqueId(str);
        }
    }

    public static void com_tt_miniapp_activity_TriggerMiniAppOnStopBaseActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(TriggerMiniAppOnStopBaseActivity triggerMiniAppOnStopBaseActivity, Bundle bundle) {
        String name = triggerMiniAppOnStopBaseActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(triggerMiniAppOnStopBaseActivity.getSupportFragmentManager());
        }
        triggerMiniAppOnStopBaseActivity.com_tt_miniapp_activity_TriggerMiniAppOnStopBaseActivity__onCreate$___twin___(bundle);
    }
}
