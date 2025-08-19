package com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view;

import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShortcutProxyActivity extends AppCompatActivity {
    public final void X3() {
        Intent launchIntentForPackage = ToolUtils.getLaunchIntentForPackage(this, getPackageName());
        if (launchIntentForPackage != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, launchIntentForPackage);
        }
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.bd.v.sho107", "com_ss_android_ugc_aweme_minigame_impl_merge_bdp_view_ShortcutProxyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min3.me.bd.v.sho107", "com_ss_android_ugc_aweme_minigame_impl_merge_bdp_view_ShortcutProxyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ALambdaS866S0100000_35 aLambdaS866S0100000_35;
        String string;
        ExportedComposeEntry.onExportedActivityInlet(this);
        String name = ShortcutProxyActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        try {
            try {
                SchemaInfo.Companion companion = SchemaInfo.Companion;
                Uri data = getIntent().getData();
                if (data != null) {
                    string = data.toString();
                } else {
                    string = null;
                }
                SchemaInfo schemaInfo = companion.parse(string);
                if (schemaInfo != null) {
                    SchemaInfo schemaInfoW3 = W3(schemaInfo);
                    if (schemaInfoW3 != null) {
                        schemaInfo = schemaInfoW3;
                    }
                    IMergeMiniGameService service = MiniGameServiceProxy.inst().getService();
                    String string2 = schemaInfo.toString();
                    if (string2 == null) {
                        string2 = schemaInfo.toSchema();
                    }
                    if (!service.openMiniApp(this, string2, (ExtraParams) null)) {
                        X3();
                    }
                } else {
                    X3();
                }
                aLambdaS866S0100000_35 = new ALambdaS866S0100000_35(this, 268);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.v.sho107", "com_ss_android_ugc_aweme_minigame_impl_merge_bdp_view_ShortcutProxyActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("ShortcutProxyActivity", e);
                aLambdaS866S0100000_35 = new ALambdaS866S0100000_35(this, 268);
            }
            BdpPool.postMain(2000L, aLambdaS866S0100000_35);
        } catch (Throwable th) {
            BdpPool.postMain(2000L, new ALambdaS866S0100000_35(this, 268));
            throw th;
        }
    }

    public static SchemaInfo W3(SchemaInfo schemaInfo) throws JSONException {
        String strOptString;
        String strOptString2;
        String str;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String queryParameter;
        JSONObject bdpLog = schemaInfo.getBdpLog();
        if (bdpLog == null || (strOptString = bdpLog.optString("launch_from")) == null) {
            strOptString = "desktop";
        }
        if (bdpLog == null || (strOptString2 = bdpLog.optString("location")) == null) {
            strOptString2 = "short_cut";
        }
        if (schemaInfo.getHost() == SchemaInfo.Host.MICROAPP) {
            str = "micro_app";
        } else {
            str = "micro_game";
        }
        IMonitorDepend monitorDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getMonitorDepend();
        if (monitorDepend != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", strOptString);
            eventMapBuilderNewBuilder.appendParam("position", strOptString2);
            eventMapBuilderNewBuilder.appendParam("mp_id", schemaInfo.getAppId());
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, schemaInfo.getScene());
            eventMapBuilderNewBuilder.appendParam("_param_for_special", str);
            monitorDepend.onEventV3("mp_click", eventMapBuilderNewBuilder.builder());
        }
        JSONObject extra = schemaInfo.getExtra();
        if (extra != null && (jSONObjectOptJSONObject = extra.optJSONObject("event_extra")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("miniapk_extra")) != null) {
            long jOptLong = jSONObjectOptJSONObject2.optLong("launch_time", 0L);
            if (jOptLong > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (monitorDepend != null) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("launch_from", schemaInfo.getLaunchFrom());
                    eventMapBuilderNewBuilder2.appendParam("mp_id", schemaInfo.getAppId());
                    eventMapBuilderNewBuilder2.appendParam(Scene.SCENE_SERVICE, schemaInfo.getScene());
                    eventMapBuilderNewBuilder2.appendParam("location", schemaInfo.getLocation());
                    eventMapBuilderNewBuilder2.appendParam("_param_for_special", str);
                    eventMapBuilderNewBuilder2.appendParam("client_time", jCurrentTimeMillis);
                    eventMapBuilderNewBuilder2.appendParam("duration", jCurrentTimeMillis - jOptLong);
                    eventMapBuilderNewBuilder2.appendParam(Constants.APP_ID, HostAppInfoUtil.getInstance().getAppId());
                    eventMapBuilderNewBuilder2.appendParam("result_type", "success");
                    eventMapBuilderNewBuilder2.appendParam("miniapk_extra", jSONObjectOptJSONObject2);
                    monitorDepend.onEventV3("mp_miniapk_launch_host", eventMapBuilderNewBuilder2.builder());
                }
                jSONObjectOptJSONObject2.put("launch_time", jCurrentTimeMillis);
                Uri uri = schemaInfo.toUri();
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                Set<String> queryParameterNames = schemaInfo.toUri().getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str2 : queryParameterNames) {
                    if (Intrinsics.areEqual(MiPushMessage.KEY_EXTRA, str2)) {
                        queryParameter = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(extra);
                        Intrinsics.checkNotNullExpressionValue(queryParameter, "toString(...)");
                    } else {
                        queryParameter = uri.getQueryParameter(str2);
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                    }
                    builderClearQuery.appendQueryParameter(str2, queryParameter);
                }
                Uri uriBuild = builderClearQuery.build();
                if (uriBuild != null) {
                    return SchemaInfo.Companion.parse(uriBuild.toString());
                }
                return null;
            }
        }
        return null;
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
