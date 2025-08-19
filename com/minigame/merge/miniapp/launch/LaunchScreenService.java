package com.minigame.merge.miniapp.launch;

import X.C0IZ9;
import X.C0JI2;
import X.C0JI5;
import X.C473260IaP;
import X.C493760JHv;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.launch.LaunchScreenService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LaunchScreenService extends ContextService<BdpAppContext> {
    public static final C493760JHv Companion = new Object() { // from class: X.0JHv
    };

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
    }

    public final boolean isActivityResumed() {
        if (getAppContext().getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchScreenService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0JHw] */
    public final void getConfigAndLaunch(final IAppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        final Application context = getAppContext().getApplicationContext();
        final ?? r1 = new C0JI5() { // from class: X.0JHw
            @Override // X.C0JI5
            public final void LIZ(C0JI2 c0ji2) {
                if (c0ji2 != null && c0ji2.LIZ) {
                    if (TextUtils.isEmpty(c0ji2.LIZIZ)) {
                        BdpLogger.i("LaunchScreenAfterShareService", "jump_url is empty,return ");
                        return;
                    } else {
                        BdpPool.postMain(new ALambdaS536S0200000_11(this.LIZ, c0ji2, 88));
                        return;
                    }
                }
                BdpLogger.i("LaunchScreenAfterShareService", "request fail,return ");
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        BdpPool.execute(new Runnable() { // from class: X.0JHy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String deviceId = HostAppInfoUtil.getHostInfo().getDeviceId(appInfo.getAppId());
                String appId = HostAppInfoUtil.getHostInfo().getAppId();
                C483410Iqm.LIZ().getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://i.snssdk.com/ttgame/mgplatform/activity/");
                sb.append("jump_config?device_platform=android&app_id=");
                sb.append(appInfo.getAppId());
                sb.append("&aid=");
                sb.append(appId);
                sb.append("&debug_id=123456&device_id=");
                sb.append(deviceId);
                BdpNetResponse bdpNetResponseLIZ = C0JI1.LIZ(context, StringBuilderCache.release(sb));
                if (bdpNetResponseLIZ.isSuccessful()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get launch config success ");
                    sb2.append(bdpNetResponseLIZ.getCode());
                    BdpLogger.i("ShareLaunchConfigHelper", StringBuilderCache.release(sb2));
                    JSONObject jSONObject = new JSONObject(bdpNetResponseLIZ.stringBody());
                    int iOptInt = jSONObject.optInt("status_code");
                    String strOptString = jSONObject.optString("message");
                    if (iOptInt != 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("get launch config fail ");
                        sb3.append(iOptInt);
                        sb3.append("   message: ");
                        sb3.append(strOptString);
                        BdpLogger.i("ShareLaunchConfigHelper", StringBuilderCache.release(sb3));
                        r1.LIZ(null);
                        return;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject == null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("get launch config fail ");
                        sb4.append(iOptInt);
                        sb4.append("   message: ");
                        sb4.append(strOptString);
                        BdpLogger.i("ShareLaunchConfigHelper", StringBuilderCache.release(sb4));
                        r1.LIZ(null);
                        return;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("get launch config successful!  ");
                    sb5.append(jSONObjectOptJSONObject);
                    BdpLogger.i("ShareLaunchConfigHelper", StringBuilderCache.release(sb5));
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("open");
                    String jumpUrl = jSONObjectOptJSONObject.optString("jump_url");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("url_type");
                    int iOptInt3 = jSONObjectOptJSONObject.optInt("delay_second");
                    C0JI5 c0ji5 = r1;
                    Intrinsics.checkNotNullExpressionValue(jumpUrl, "jumpUrl");
                    c0ji5.LIZ(new C0JI2(zOptBoolean, jumpUrl, iOptInt2, iOptInt3, 48));
                    return;
                }
                C0JI5 c0ji52 = r1;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("request fail , ");
                sb6.append(bdpNetResponseLIZ.getMessage());
                StringBuilderCache.release(sb6);
                c0ji52.LIZ(null);
            }
        });
    }

    public final void launchScreen(final C0JI2 result, final boolean z) {
        boolean z2;
        final LifecycleOwner lifecycleOwner;
        float f;
        String str;
        final boolean zIsGame;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZJ == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = result.LIZLLL;
        if (i <= 0) {
            i = 0;
        }
        long j = i * 1000;
        ComponentCallbacks2 currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) currentActivity;
        } else {
            lifecycleOwner = null;
        }
        if (result.LIZJ == 3) {
            return;
        }
        if (z2) {
            BdpPool.postMain(lifecycleOwner, j, new Runnable() { // from class: X.0JHu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!this.a.isActivityResumed()) {
                        return;
                    }
                    Activity currentActivity2 = this.a.getAppContext().getCurrentActivity();
                    if (currentActivity2 != null) {
                        ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(currentActivity2, result.LIZIZ, "", true);
                    }
                    if (!z) {
                        Application context = this.a.getAppContext().getApplicationContext();
                        IAppInfo appInfo = this.a.getAppContext().getAppInfo();
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
                        BdpPool.execute(new RunnableC493780JHx(context, appInfo));
                    }
                    this.a.reportEvent(null, result.LIZIZ, "h5", z);
                }
            });
            return;
        }
        final boolean zIsLandScape = getAppContext().getAppInfo().isLandScape();
        final MiniAppLaunchConfig miniAppLaunchConfig = new MiniAppLaunchConfig();
        boolean zIsLandScape2 = getAppContext().getAppInfo().isLandScape();
        miniAppLaunchConfig.setHideStatusBarWhenFloat(true);
        miniAppLaunchConfig.setHideCapsuleButtonWhenFloat(true);
        if (zIsLandScape2) {
            f = 1.0f;
        } else {
            f = 0.7f;
        }
        miniAppLaunchConfig.setContainerViewInitHeightRate(f);
        miniAppLaunchConfig.setEnableContainerViewScrollInContainer(false);
        miniAppLaunchConfig.setCloseOnTouchOutside(true);
        SchemaInfo.Builder builder = new SchemaInfo.Builder(result.LIZIZ);
        if (z) {
            str = "cp_ads";
        } else {
            str = "screen_record";
        }
        builder.bdpLogLocation(str);
        builder.bdpLogLaunchFrom("in_mp");
        builder.bdpLogEntranceForm("in_mp");
        builder.scene("021009");
        final SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            zIsGame = schemaInfoBuild.isGame();
        } else {
            zIsGame = false;
        }
        final String appId = getAppContext().getAppInfo().getAppId();
        BdpPool.postMain(lifecycleOwner, j, new Runnable() { // from class: X.0JHs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String jsonString;
                String appId2;
                Activity currentActivity2;
                if (!this.a.isActivityResumed()) {
                    return;
                }
                if (this.a.getAppContext().getAppInfo().isLandScape() && (currentActivity2 = this.a.getAppContext().getCurrentActivity()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(currentActivity2, 1);
                }
                SchemaInfo schemaInfo = schemaInfoBuild;
                String str2 = appId;
                Boolean boolValueOf = Boolean.valueOf(zIsGame);
                MiniAppLaunchConfig miniAppLaunchConfig2 = miniAppLaunchConfig;
                String schema = schemaInfo.toSchema();
                if (miniAppLaunchConfig2 == null) {
                    jsonString = null;
                } else {
                    jsonString = miniAppLaunchConfig2.toJsonString();
                }
                BdpPool.execute(BdpTask.TaskType.IO, new RunnableC483950Ire(schema, str2, boolValueOf, jsonString));
                if (zIsLandScape) {
                    LifecycleOwner lifecycleOwner2 = lifecycleOwner;
                    final LaunchScreenService launchScreenService = this.a;
                    BdpPool.postMain(lifecycleOwner2, 1000L, new Runnable() { // from class: X.0JHt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Activity currentActivity3;
                            Activity currentActivity4;
                            if (launchScreenService.isActivityResumed() && (currentActivity3 = launchScreenService.getAppContext().getCurrentActivity()) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(currentActivity3) == 1 && (currentActivity4 = launchScreenService.getAppContext().getCurrentActivity()) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(currentActivity4, 0);
                            }
                        }
                    });
                }
                LaunchScreenService launchScreenService2 = this.a;
                SchemaInfo schemaInfo2 = schemaInfoBuild;
                if (schemaInfo2 == null || (appId2 = schemaInfo2.getAppId()) == null) {
                    appId2 = "";
                }
                launchScreenService2.reportEvent(schemaInfo2, appId2, "micro_program", z);
                if (!z) {
                    Application context = this.a.getAppContext().getApplicationContext();
                    IAppInfo appInfo = this.a.getAppContext().getAppInfo();
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(appInfo, "appInfo");
                    BdpPool.execute(new RunnableC493780JHx(context, appInfo));
                }
            }
        });
    }

    public final void reportEvent(SchemaInfo schemaInfo, String targetId, String targetType, boolean z) {
        if (z) {
            BdpAppContext appContext = getAppContext();
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(targetId, "targetId");
            Intrinsics.checkNotNullParameter(targetType, "targetType");
            SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
            if (schemeInfo != null) {
                schemeInfo.isGame();
            }
            String appId = appContext.getAppInfo().getAppId();
            String appName = appContext.getAppInfo().getAppName();
            C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_cp_ads_click", appContext, schemaInfo, null);
            c473260IaPLIZ.LIZ.kv("_param_for_special", "micro_game");
            c473260IaPLIZ.LIZ.kv("mp_id", appId);
            c473260IaPLIZ.LIZ.kv("mp_name", appName);
            c473260IaPLIZ.LIZ.kv("target_id", targetId);
            c473260IaPLIZ.LIZ.kv("target_type", targetType);
            c473260IaPLIZ.LIZ();
            return;
        }
        BdpAppContext appContext2 = getAppContext();
        Intrinsics.checkNotNullParameter(appContext2, "appContext");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(targetType, "targetType");
        SchemaInfo schemeInfo2 = appContext2.getAppInfo().getSchemeInfo();
        if (schemeInfo2 != null) {
            schemeInfo2.isGame();
        }
        String appId2 = appContext2.getAppInfo().getAppId();
        String appName2 = appContext2.getAppInfo().getAppName();
        C473260IaP c473260IaPLIZ2 = C0IZ9.LIZ("mp_screen_record_jump", appContext2, schemaInfo, null);
        c473260IaPLIZ2.LIZ.kv("_param_for_special", "micro_game");
        c473260IaPLIZ2.LIZ.kv("mp_id", appId2);
        c473260IaPLIZ2.LIZ.kv("mp_name", appName2);
        c473260IaPLIZ2.LIZ.kv("target_id", targetId);
        c473260IaPLIZ2.LIZ.kv("target_type", targetType);
        c473260IaPLIZ2.LIZ();
    }
}
