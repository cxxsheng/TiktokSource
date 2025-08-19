package com.ss.android.ugc.aweme.miniapp_impl.bdp.view;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C19868312hi;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.settingservice.IBdpSettingService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.List;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class ShortcutProxyActivity extends AppCompatActivity {

    public static final class a {
    }

    public final void W3() {
        BdpLogger.i("ShortcutProxyActivity", "default open app");
        Intent launchIntentForPackage = ToolUtils.getLaunchIntentForPackage(this, getPackageName());
        if (launchIntentForPackage != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, launchIntentForPackage);
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    public static final class b<O> implements ActivityResultCallback {
        public final /* synthetic */ SchemaInfo LIZ;
        public final /* synthetic */ ShortcutProxyActivity LIZIZ;
        public AsyncContext _async_context;

        public b(SchemaInfo schemaInfo, ShortcutProxyActivity shortcutProxyActivity) {
            this.LIZ = schemaInfo;
            this.LIZIZ = shortcutProxyActivity;
        }

        public final void LIZ() {
            String appId;
            IMonitorDepend monitorDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getMonitorDepend();
            if (monitorDepend != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                SchemaInfo schemaInfo = this.LIZ;
                if (schemaInfo != null) {
                    appId = schemaInfo.getAppId();
                } else {
                    appId = null;
                }
                eventMapBuilderNewBuilder.appendParam("micro_app_id", appId);
                monitorDepend.onEventV3("teen_micro_app_intercept", eventMapBuilderNewBuilder.builder());
            }
            DuxToast.showText(UGFileUtilsKt.getContext(), this.LIZIZ.getString(R.string.__res_0x7f1188fd));
            this.LIZIZ.finish();
        }

        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ();
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.bd.v.sho107", "com_ss_android_ugc_aweme_miniapp_impl_bdp_view_ShortcutProxyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.bd.v.sho107", "com_ss_android_ugc_aweme_miniapp_impl_bdp_view_ShortcutProxyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* loaded from: classes35.dex */
    public static final class c implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ SchemaInfo b;
        public final /* synthetic */ long c;

        public c(SchemaInfo schemaInfo, long j) {
            this.b = schemaInfo;
            this.c = j;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            String string;
            ALambdaS859S0100000_28 aLambdaS859S0100000_28;
            JSONObject miniAppSetting;
            String strOptString;
            String strOptString2;
            JSONObject miniAppSetting2;
            IMiniAppService service = MiniAppServiceProxy.inst().getService();
            ShortcutProxyActivity shortcutProxyActivity = ShortcutProxyActivity.this;
            Uri data = shortcutProxyActivity.getIntent().getData();
            String customField = null;
            if (data != null) {
                string = data.toString();
            } else {
                string = null;
            }
            if (!service.checkMiniAppShortcutEnable(shortcutProxyActivity, string)) {
                BdpLogger.i("ShortcutProxyActivity", "no miniApp shortcut permission");
                BdpAppEvent.Builder builder = BdpAppEvent.builder("micro_app_short_cut_intercept", this.b, null);
                SchemaInfo schemaInfo = this.b;
                if (schemaInfo != null) {
                    customField = schemaInfo.getCustomField("mp_name");
                }
                builder.kv("mp_name", customField);
                builder.build().flush();
            }
            ShortcutProxyActivity shortcutProxyActivity2 = ShortcutProxyActivity.this;
            SchemaInfo schemaInfo2 = this.b;
            long j = this.c;
            shortcutProxyActivity2.getClass();
            try {
                try {
                    try {
                        if (schemaInfo2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("do shortcut open: ");
                            sb.append(schemaInfo2.getAppId());
                            BdpLogger.i("ShortcutProxyActivity", StringBuilderCache.release(sb));
                            JSONObject bdpLog = schemaInfo2.getBdpLog();
                            if (bdpLog == null || (strOptString = bdpLog.optString("launch_from")) == null) {
                                strOptString = "desktop";
                            }
                            if (bdpLog == null || (strOptString2 = bdpLog.optString("location")) == null) {
                                strOptString2 = "short_cut";
                            }
                            String string2 = schemaInfo2.getHost().toString();
                            IMonitorDepend monitorDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getMonitorDepend();
                            if (monitorDepend != null) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", strOptString);
                                eventMapBuilderNewBuilder.appendParam("position", strOptString2);
                                eventMapBuilderNewBuilder.appendParam("mp_id", schemaInfo2.getAppId());
                                eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, schemaInfo2.getScene());
                                eventMapBuilderNewBuilder.appendParam("_param_for_special", string2);
                                monitorDepend.onEventV3("mp_click", eventMapBuilderNewBuilder.builder());
                            }
                            com.ss.android.ugc.aweme.miniapp_distribute.a aVarLIZIZ = MiniAppDistributeService.LJ().LIZIZ(new C19868312hi(schemaInfo2.getScene(), strOptString2, strOptString, "solid_entrance", "desktop", strOptString2, DistributeType.NATIVE));
                            aVarLIZIZ.LIZ = schemaInfo2.toSchema();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("before real open, duration = ");
                            sb2.append(System.currentTimeMillis() - j);
                            BdpLogger.i("ShortcutProxyActivity", StringBuilderCache.release(sb2));
                            aVarLIZIZ.LIZ(shortcutProxyActivity2, new o(shortcutProxyActivity2));
                        } else {
                            shortcutProxyActivity2.W3();
                        }
                        miniAppSetting2 = ((IBdpSettingService) BdpManager.getInst().getService(IBdpSettingService.class)).getMiniAppSetting("bdp_shortcut_config");
                    } catch (Throwable th) {
                        th = th;
                        miniAppSetting = ((IBdpSettingService) BdpManager.getInst().getService(IBdpSettingService.class)).getMiniAppSetting("bdp_shortcut_config");
                        if (miniAppSetting != null && miniAppSetting.optBoolean("enableDefaultFinish")) {
                            BdpPool.postLogic(5000L, new ALambdaS859S0100000_28(shortcutProxyActivity2, 415));
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    miniAppSetting = ((IBdpSettingService) BdpManager.getInst().getService(IBdpSettingService.class)).getMiniAppSetting("bdp_shortcut_config");
                    if (miniAppSetting != null) {
                        BdpPool.postLogic(5000L, new ALambdaS859S0100000_28(shortcutProxyActivity2, 415));
                    }
                    throw th;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.v.sho107", "doShortcutOpen", "java/lang/Exception", ProfileManager.VERSION);
                Object[] objArr = new Object[1];
                objArr[0] = e;
                BdpLogger.e("ShortcutProxyActivity", objArr);
                JSONObject miniAppSetting3 = ((IBdpSettingService) BdpManager.getInst().getService(IBdpSettingService.class)).getMiniAppSetting("bdp_shortcut_config");
                if (miniAppSetting3 != null && miniAppSetting3.optBoolean("enableDefaultFinish")) {
                    aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(shortcutProxyActivity2, 415);
                } else {
                    return;
                }
            }
            if (miniAppSetting2 != null && miniAppSetting2.optBoolean("enableDefaultFinish")) {
                aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(shortcutProxyActivity2, 415);
                BdpPool.postLogic(5000L, aLambdaS859S0100000_28);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        ExportedComposeEntry.onExportedActivityInlet(this);
        String name = ShortcutProxyActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zIsTeenModeOn = TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn();
        SchemaInfo.Companion companion = SchemaInfo.Companion;
        Uri data = getIntent().getData();
        if (data != null) {
            string = data.toString();
        } else {
            string = null;
        }
        SchemaInfo schemaInfo = companion.parse(string);
        BdpLogger.i("ShortcutProxyActivity", " isTeenModeON:", Boolean.valueOf(zIsTeenModeOn));
        if (zIsTeenModeOn) {
            try {
                ActivityResultContracts$StartActivityForResult activityResultContracts$StartActivityForResult = new ActivityResultContracts$StartActivityForResult();
                b bVar = new b(schemaInfo, this);
                CallbackContextCarrier.captureAndSet(bVar);
                registerForActivityResult(activityResultContracts$StartActivityForResult, bVar).launch(ToolUtils.getLaunchIntentForPackage(this, getPackageName()));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.v.sho107", "com_ss_android_ugc_aweme_miniapp_impl_bdp_view_ShortcutProxyActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ShortcutProxyActivity", e);
                finish();
                return;
            }
        }
        BdpPool.execute(new c(schemaInfo, jCurrentTimeMillis));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShortcutProxyActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
