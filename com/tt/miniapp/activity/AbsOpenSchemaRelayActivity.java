package com.tt.miniapp.activity;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import com.tt.miniapphost.util.ProcessIpcUtil;
import com.tt.miniapphost.util.UIUtils;
import com.tt.miniapphost.view.BaseActivity;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class AbsOpenSchemaRelayActivity extends BaseActivity {
    public static final String PARAMS_CLASS_NAME = "class_name";
    public String mFromAppId;

    public void com_tt_miniapp_activity_AbsOpenSchemaRelayActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_activity_AbsOpenSchemaRelayActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_activity_AbsOpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public boolean openSchema() {
        int i;
        boolean z;
        String stringExtra = getIntent().getStringExtra("schema");
        if (TextUtils.isEmpty(stringExtra)) {
            BdpLogger.e("AbsOpenSchemaRelayActivity", "openSchema schema: schema is empty!");
            return false;
        }
        AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromUri = ProcessIpcUtil.generateAsyncIpcHandlerFromUri(Uri.parse(stringExtra));
        if (((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(this, stringExtra, this.mFromAppId)) {
            if (((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).isEnableOpenSchemaAnimation()) {
                overridePendingTransition(UIUtils.getSlideInAnimation(), R.anim.microapp_i_stay_out);
            }
            z = true;
            i = 0;
        } else {
            i = 1;
            z = false;
        }
        if (asyncIpcHandlerGenerateAsyncIpcHandlerFromUri != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("openSchemaResult", z);
            bundle.putInt("openSchemaFailType", i);
            asyncIpcHandlerGenerateAsyncIpcHandlerFromUri.callback(bundle);
        } else {
            DebugUtil.outputError("AbsOpenSchemaRelayActivity", "asyncIpcHandler ==null");
        }
        BdpLogger.i("AbsOpenSchemaRelayActivity", "openSchema schema:", stringExtra, "openSchemaSuccess:", Boolean.valueOf(z));
        return z;
    }

    public void com_tt_miniapp_activity_AbsOpenSchemaRelayActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        this.mFromAppId = getIntent().getStringExtra("from_app_id");
    }

    public static void com_tt_miniapp_activity_AbsOpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AbsOpenSchemaRelayActivity absOpenSchemaRelayActivity) {
        absOpenSchemaRelayActivity.com_tt_miniapp_activity_AbsOpenSchemaRelayActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(absOpenSchemaRelayActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.act.AbsOpenSchemaRelayActivity", "com_tt_miniapp_activity_AbsOpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_activity_AbsOpenSchemaRelayActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(AbsOpenSchemaRelayActivity absOpenSchemaRelayActivity, Bundle bundle) {
        String name = absOpenSchemaRelayActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(absOpenSchemaRelayActivity.getSupportFragmentManager());
        }
        absOpenSchemaRelayActivity.com_tt_miniapp_activity_AbsOpenSchemaRelayActivity__onCreate$___twin___(bundle);
    }
}
