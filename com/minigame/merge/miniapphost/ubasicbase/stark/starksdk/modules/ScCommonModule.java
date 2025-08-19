package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C0J76;
import X.C0J7A;
import X.C472780IZd;
import X.C476440IfX;
import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodResponseListener;
import com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.service.protocol.setting.SettingService;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.route.contextservice.RouterService;
import com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IClipboardManager;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.minigame.merge.appbase.service.protocol.report.MonitorReportService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridge;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.scservice.AbsScCommonService;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.ScCommonModule;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS62S1000000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ScCommonModule implements IBridgeModule {
    public final BdpAppContext LIZ;
    public final String LIZIZ;
    public final ConcurrentHashMap<String, JSONObject> LIZJ;
    public final ConcurrentHashMap<String, UNBridgeContext> LIZLLL;
    public final Map<String, Function1<String, Unit>> LJ;

    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    @UNBridgeMethod(sync = true)
    public final String restartMiniProgramSync() {
        BdpLogger.d(this.LIZIZ, "restartMiniProgramSync call success");
        Activity currentActivity = this.LIZ.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.finishAndRemoveTask();
        }
        LaunchAppService.restartApp$default((LaunchAppService) this.LIZ.getService(LaunchAppService.class), false, null, 2, null);
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0InZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpLogger.e(this.a.LIZIZ, "System.exit(0) in restart");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
            }
        }, 100L);
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("state", "success"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.scc", "res12mipro27sy", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "result.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final String getAppInfoSyncForCloud() throws JSONException {
        JSONArray jSONArray;
        boolean teenModeSync;
        JSONObject bdpLog;
        boolean z;
        boolean z2;
        JSONObject jSONObjectLIZLLL;
        JSONArray jSONArrayOptJSONArray;
        int i = 1;
        BdpLogger.d(this.LIZIZ, "getAppInfoSync");
        SandboxAppService sandboxAppService = (SandboxAppService) this.LIZ.getService(SandboxAppService.class);
        boolean zEnableTeenMode = ((PermissionService) this.LIZ.getService(PermissionService.class)).enableTeenMode();
        JSONObject jSONObject = new JSONObject();
        Set<String> apiWhiteList = sandboxAppService.getApiWhiteList();
        JSONArray jSONArray2 = null;
        if (apiWhiteList != null) {
            jSONArray = new JSONArray((Collection) apiWhiteList);
        } else {
            jSONArray = null;
        }
        JSONObject jSONObjectPut = jSONObject.put("whiteList", jSONArray);
        Set<String> apiBlockList = sandboxAppService.getApiBlockList();
        if (apiBlockList != null) {
            jSONArray2 = new JSONArray((Collection) apiBlockList);
        }
        jSONObjectPut.put("blackList", jSONArray2).put("techType", sandboxAppService.getAppTechType()).put("mpVersion", sandboxAppService.getAppVersion());
        if (zEnableTeenMode) {
            try {
                teenModeSync = ((AwemeMainIpcProvider) HostProcessHelper.getProvider(AwemeMainIpcProvider.class)).getTeenModeSync();
            } catch (IpcException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.scc", "getAppInfoSyncForCloud", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                BdpLogger.e("GetAppInfoSyncApiHandler", "getTeenModeInfo ipc fail", e);
                teenModeSync = false;
            }
            jSONObject.put("isTeenMode", teenModeSync);
        }
        SchemaInfo schemeInfo = this.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (bdpLog = schemeInfo.getBdpLog()) != null) {
            String oriLaunchFrom = bdpLog.optString("launch_from");
            String oriLocation = bdpLog.optString("location");
            String str = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("orf -->");
            sb.append(oriLaunchFrom);
            sb.append(", ol-->");
            sb.append(oriLocation);
            BdpLogger.i(str, StringBuilderCache.release(sb));
            Intrinsics.checkNotNullExpressionValue(oriLocation, "oriLocation");
            if (oriLocation.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Intrinsics.checkNotNullExpressionValue(oriLaunchFrom, "oriLaunchFrom");
                if (oriLaunchFrom.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (jSONObjectLIZLLL = C472780IZd.LIZLLL("hg_entrance_info")) != null && (jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("whiteList")) != null && jSONArrayOptJSONArray.length() > 0) {
                    int length = jSONArrayOptJSONArray.length();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                        String strOptString = jSONObjectOptJSONObject.optString("launch_from");
                        String strOptString2 = jSONObjectOptJSONObject.optString("location");
                        String str2 = this.LIZIZ;
                        Object[] objArr = new Object[i];
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("lf -->");
                        sb2.append(strOptString);
                        sb2.append(", sl-->");
                        sb2.append(strOptString2);
                        objArr[0] = StringBuilderCache.release(sb2);
                        BdpLogger.i(str2, objArr);
                        if (Intrinsics.areEqual(strOptString, oriLaunchFrom) && Intrinsics.areEqual(strOptString2, oriLocation)) {
                            jSONObject.put("m_launchFrom", oriLaunchFrom);
                            jSONObject.put("m_location", oriLocation);
                            break;
                        }
                        i2++;
                        i = 1;
                    }
                }
            }
        }
        String str3 = this.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("appInfoSync-->");
        sb3.append(jSONObject);
        BdpLogger.i(str3, StringBuilderCache.release(sb3));
        return C0J76.LIZIZ(jSONObject);
    }

    @UNBridgeMethod
    public final void getClipboardData(@UNBridgeParam final UNBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IClipboardManager.DefaultImpls.getClipboardData$default(((DeviceServiceCn) this.LIZ.getService(DeviceServiceCn.class)).getClipboardManager(), new SimpleDataFetchListener<String>() { // from class: X.0J73
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public final void onCommonError(DataFetchResult<String> operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                context.callBackFailed(-1, operateResult.getErrMsg());
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public final void onSuccess(String str) throws JSONException {
                if (str != null) {
                    context.callBackResult(MapsKt__MapsKt.mutableMapOf(new Pair("data", str)));
                } else {
                    context.callBackFailed(-1, "getClipboardData callback null or empty");
                }
            }
        }, null, 2, null);
    }

    public ScCommonModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = "ScCommonModule";
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new LinkedHashMap();
    }

    @UNBridgeMethod
    public final void addHostEventListener(@UNBridgeParam("event") final String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        HostMethodCtxService hostMethodCtxService = (HostMethodCtxService) this.LIZ.getService(HostMethodCtxService.class);
        String appId = this.LIZ.getAppInfo().getAppId();
        if (appId != null) {
            hostMethodCtxService.addHostEventListener(appId, new IHostEventCallback(methodName) { // from class: X.0J78
                public final /* synthetic */ String LIZ;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(methodName);
                    this.LIZ = methodName;
                }

                @Override // com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback
                public void onEventCallback(JSONObject jSONObject) {
                    HashMap map = new HashMap();
                    map.put("event", this.LIZ);
                    map.put("result", jSONObject);
                    UNBridge.call("OnHostEventCallback", map);
                }
            });
        }
    }

    @UNBridgeMethod
    public final void applyUpdate(@UNBridgeParam UNBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BdpLogger.d(this.LIZIZ, "applyUpdate");
        Application applicationContext = this.LIZ.getApplicationContext();
        String appId = this.LIZ.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        MiniAppMetaLoader.loadUsableLocalMeta(applicationContext, appId, TriggerType.normal).map(new ALambdaS587S0200000_11(this, context, 202)).start();
    }

    @UNBridgeMethod
    public final void getRealNameAuthenticationResult(@UNBridgeParam final UNBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BdpLogger.d(this.LIZIZ, "setVerifiedResultCallBack");
        AbsScCommonService absScCommonService = (AbsScCommonService) this.LIZ.getService(AbsScCommonService.class);
        if (absScCommonService != null) {
            absScCommonService.addVerifiedResultListener(new C0J7A() { // from class: X.0Io4
                @Override // X.C0J7A
                public final void LIZ(boolean z) throws JSONException {
                    String str = this.LIZ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("service.setVerifiedResultCallBack result = ");
                    sb.append(z);
                    BdpLogger.d(str, StringBuilderCache.release(sb));
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("result", z);
                    context.callBackResult(jSONObject);
                }
            });
        } else {
            BdpLogger.e(this.LIZIZ, "ScCommonServiceImpl = null");
        }
    }

    @UNBridgeMethod
    public final void getRoomInfo(@UNBridgeParam UNBridgeContext context) {
        String customField;
        Intrinsics.checkNotNullParameter(context, "context");
        SchemaInfo schemeInfo = this.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (customField = schemeInfo.getCustomField("room_id")) != null) {
            Chain map = new C476440IfX(this.LIZ).fetchRoomInfo(customField).map(new ALambdaS948S0100000_11(context, 484));
            map.runOnCPU();
            if (map.start(null) != null) {
                return;
            }
        }
        context.callBackFailed(21101, "invalid room_id");
    }

    @UNBridgeMethod
    public final void onCheckForUpdate(@UNBridgeParam UNBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = this.LIZJ.get("onCheckForUpdate");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCheckForUpdate ");
        sb.append(jSONObject);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        if (jSONObject != null) {
            context.callBackResult(jSONObject);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        ConcurrentHashMap<String, UNBridgeContext> concurrentHashMap = this.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onCheckForUpdate");
        sb2.append(System.currentTimeMillis());
        concurrentHashMap.put(StringBuilderCache.release(sb2), context);
    }

    @UNBridgeMethod
    public final void onUpdateFailed(@UNBridgeParam UNBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = this.LIZJ.get("onUpdateFailed");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateFailed ");
        sb.append(jSONObject);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        if (jSONObject != null) {
            context.callBackResult(jSONObject);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        ConcurrentHashMap<String, UNBridgeContext> concurrentHashMap = this.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onUpdateFailed");
        sb2.append(System.currentTimeMillis());
        concurrentHashMap.put(StringBuilderCache.release(sb2), context);
    }

    @UNBridgeMethod
    public final void onUpdateReady(@UNBridgeParam UNBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = this.LIZJ.get("onUpdateReady");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateReady ");
        sb.append(jSONObject);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        if (jSONObject != null) {
            context.callBackResult(jSONObject);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        ConcurrentHashMap<String, UNBridgeContext> concurrentHashMap = this.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onUpdateReady");
        sb2.append(System.currentTimeMillis());
        concurrentHashMap.put(StringBuilderCache.release(sb2), context);
    }

    @UNBridgeMethod(sync = true)
    public final String getAppInfoSync(@UNBridgeParam("needSession") boolean z) throws JSONException {
        String platformSession;
        JSONArray jSONArray;
        boolean teenModeSync = false;
        BdpLogger.d(this.LIZIZ, "getAppInfoSync");
        SandboxAppService sandboxAppService = (SandboxAppService) this.LIZ.getService(SandboxAppService.class);
        String appId = sandboxAppService.getAppId();
        if (appId == null) {
            return C0J76.LIZ(21100, "no valid appInfo");
        }
        JSONArray jSONArray2 = null;
        if (z) {
            platformSession = sandboxAppService.getPlatformSession();
        } else {
            platformSession = null;
        }
        boolean zEnableTeenMode = ((PermissionService) this.LIZ.getService(PermissionService.class)).enableTeenMode();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectPut = jSONObject.put("schema", sandboxAppService.getSchema()).put("appId", appId).put("session", platformSession);
        Set<String> apiWhiteList = sandboxAppService.getApiWhiteList();
        if (apiWhiteList != null) {
            jSONArray = new JSONArray((Collection) apiWhiteList);
        } else {
            jSONArray = null;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("whiteList", jSONArray);
        Set<String> apiBlockList = sandboxAppService.getApiBlockList();
        if (apiBlockList != null) {
            jSONArray2 = new JSONArray((Collection) apiBlockList);
        }
        jSONObjectPut2.put("blackList", jSONArray2).put("pkgType", sandboxAppService.getPkgType()).put("techType", sandboxAppService.getAppTechType()).put("mpVersion", sandboxAppService.getAppVersion());
        if (zEnableTeenMode) {
            try {
                teenModeSync = ((AwemeMainIpcProvider) HostProcessHelper.getProvider(AwemeMainIpcProvider.class)).getTeenModeSync();
            } catch (IpcException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.scc", "gappisy", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                Object[] objArr = new Object[2];
                objArr[teenModeSync ? 1 : 0] = "getTeenModeInfo ipc fail";
                objArr[1] = e;
                BdpLogger.e("GetAppInfoSyncApiHandler", objArr);
            }
            jSONObject.put("isTeenMode", teenModeSync);
        }
        return C0J76.LIZIZ(jSONObject);
    }

    @UNBridgeMethod
    public final void reportMetrics(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("data") JSONObject data) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        MonitorReportService monitorReportService = (MonitorReportService) this.LIZ.getService(MonitorReportService.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("metric_data", data);
        monitorReportService.reportStatusRate("mp_metrics", 0, jSONObject);
        context.callBackResult(new HashMap());
    }

    @UNBridgeMethod
    public final void setClipboardData(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("data") String data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        ((DeviceServiceCn) this.LIZ.getService(DeviceServiceCn.class)).getClipboardManager().setClipboardData(data, new SimpleOperateListener() { // from class: X.0J79
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public final void onSuccess() throws JSONException {
                context.callBackResult(new LinkedHashMap());
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public final void onCommonError(BaseOperateResult operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                context.callBackFailed(-1, operateResult.getErrMsg());
            }
        });
    }

    public final void addCacheEvent(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZJ.put(eventName, params);
        ConcurrentHashMap<String, UNBridgeContext> concurrentHashMap = this.LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, UNBridgeContext> entry : concurrentHashMap.entrySet()) {
            if (StringsKt__StringsJVMKt.startsWith$default(entry.getKey(), eventName, false, 2, null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (!linkedHashMap.isEmpty()) {
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Object key = entry2.getKey();
                ((UNBridgeContext) entry2.getValue()).callBackResult(params);
                this.LIZLLL.remove(key);
            }
        }
    }

    @UNBridgeMethod
    public final void openSchema(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("params") JSONObject params) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        PermissionService permissionService = (PermissionService) this.LIZ.getService(PermissionService.class);
        String schema = params.optString("schema", "");
        if (schema != null && schema.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            context.callBackFailed(-1, "schema == null");
            return;
        }
        boolean zOptBoolean = params.optBoolean("isInner", false);
        boolean zOptBoolean2 = params.optBoolean("killCurrentProcess", false);
        boolean zOptBoolean3 = params.optBoolean("forceColdBoot", false);
        int iOptInt = params.optInt("toolbarStyle", 0);
        boolean zOptBoolean4 = params.optBoolean("inCurrentTask", false);
        boolean zOptBoolean5 = params.optBoolean("ignoreMultiJump", false);
        boolean zOptBoolean6 = params.optBoolean("withoutMiddleActivity", false);
        if (!zOptBoolean) {
            Intrinsics.checkNotNullExpressionValue(schema, "schema");
            if (!permissionService.isSafeDomain("schema_host", schema)) {
                context.callBackFailed(-1, "Invalidomain");
                return;
            }
        }
        RouterService routerService = (RouterService) this.LIZ.getService(RouterService.class);
        if (routerService == null) {
            context.callBackFailed(-1, "Host Method Service Not Found");
            return;
        }
        Uri uri = Uri.parse(schema);
        String host = uri.getHost();
        boolean zEquals = TextUtils.equals("microapp", host);
        boolean zEquals2 = TextUtils.equals("microgame", host);
        if (!zEquals && !zEquals2) {
            routerService.openSchema(new RouterService.OpenSchemaEntity(uri, zOptBoolean4, zOptBoolean5, zOptBoolean6, false, false, LivePhotoEditExperiments.DEFAULT), new ExtendOperateListener<OpenSchemaError>() { // from class: X.0J74
                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onSuccess() throws JSONException {
                    context.callBackResult(new HashMap());
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    context.callBackFailed(-1, "onCommonError");
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onBusinessError(Enum r4, ExtendOperateResult operateResult) {
                    OpenSchemaError failType = (OpenSchemaError) r4;
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    if (C0J77.LIZ[failType.ordinal()] == 1) {
                        context.callBackFailed(-1, "callbackHostCannotOpenSchema");
                    } else {
                        context.callBackFailed(-1, "onBusinessError");
                    }
                }
            });
            return;
        }
        if (!zOptBoolean) {
            Intrinsics.checkNotNullExpressionValue(schema, "schema");
            if (!permissionService.isSafeDomain("appids", schema)) {
                context.callBackFailed(-1, "InvalidMiniProgramAppId");
                return;
            }
        }
        Intrinsics.checkNotNullExpressionValue(schema, "schema");
        routerService.openMiniApp(new RouterService.OpenMiniAppEntity(schema, zEquals2, zOptBoolean2, zOptBoolean3, iOptInt));
        context.callBackResult(new HashMap());
    }

    @UNBridgeMethod(sync = true)
    public final String getAppbrandSettingsSync(@UNBridgeParam("fields") List<String> fields, @UNBridgeParam("priority") String priority) throws JSONException {
        JSONObject hostSDKRootSetting;
        JSONObject sDKRootSetting;
        Object settingData;
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(priority, "priority");
        BdpLogger.d(this.LIZIZ, "getAppbrandSettingsSync");
        for (String str : fields) {
            String str2 = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAppbrandSettingsSync field ");
            sb.append(str);
            BdpLogger.d(str2, StringBuilderCache.release(sb));
        }
        String str3 = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getAppbrandSettingsSync priority ");
        sb2.append(priority);
        BdpLogger.d(str3, StringBuilderCache.release(sb2));
        JSONObject jSONObject = new JSONObject();
        SettingService settingService = (SettingService) this.LIZ.getService(SettingService.class);
        if (fields.isEmpty()) {
            return C0J76.LIZ(20000, "param is invalid");
        }
        String str4 = fields.get(0);
        if (Intrinsics.areEqual("sdk", priority)) {
            hostSDKRootSetting = settingService.getSDKRootSetting(str4);
            sDKRootSetting = settingService.getHostSDKRootSetting(str4);
        } else {
            hostSDKRootSetting = settingService.getHostSDKRootSetting(str4);
            sDKRootSetting = settingService.getSDKRootSetting(str4);
        }
        ArrayList arrayList = new ArrayList();
        int size = fields.size();
        for (int i = 1; i < size; i++) {
            if (fields.get(i).length() == 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getAppbrandSettingsSync");
                sb3.append(' ');
                sb3.append("fields");
                sb3.append(" is invalid");
                return C0J76.LIZ(20000, StringBuilderCache.release(sb3));
            }
            arrayList.add(fields.get(i));
        }
        if ((hostSDKRootSetting == null || (settingData = settingService.getSettingData(hostSDKRootSetting, arrayList)) == null) && (sDKRootSetting == null || (settingData = settingService.getSettingData(sDKRootSetting, fields)) == null)) {
            jSONObject.put("result", "fail");
            if (hostSDKRootSetting == null && sDKRootSetting == null) {
                return C0J76.LIZ(21100, "no target field setting data");
            }
            return C0J76.LIZ(21101, "no target field setting data");
        }
        return C0J76.LIZIZ(settingData);
    }

    @UNBridgeMethod
    public final void callHostMethod(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("method") String methodName, @UNBridgeParam("params") JSONObject params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ(false, context, methodName, params);
    }

    @UNBridgeMethod
    public final void callInnerHostMethod(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("method") String methodName, @UNBridgeParam("params") JSONObject params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ(true, context, methodName, params);
    }

    @UNBridgeMethod
    public final void handlePageEventListener(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("eventName") String eventName, @UNBridgeParam("isRegister") boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess(eventName, z, new BdpAwemeService.JsEventCallback() { // from class: X.0J75
            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
            public final void onReceiveJsEvent(String eventName2, JSONObject params) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("eventName=");
                sb.append(eventName2);
                sb.append(" data=");
                sb.append(params);
                BdpLogger.i("HandlePageEventListenerApiHandler", StringBuilderCache.release(sb));
                ScCommonModule scCommonModule = this.LIZ;
                Intrinsics.checkNotNullExpressionValue(eventName2, "eventName");
                Intrinsics.checkNotNullExpressionValue(params, "params");
                scCommonModule.addCacheEvent(eventName2, params);
            }
        });
    }

    @UNBridgeMethod
    public final void registerClipboardOnChange(@UNBridgeParam UNBridgeContext context, boolean z, String listenerId) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listenerId, "listenerId");
        if (z) {
            ALambdaS62S1000000_11 aLambdaS62S1000000_11 = new ALambdaS62S1000000_11(listenerId, 1);
            ((DeviceServiceCn) this.LIZ.getService(DeviceServiceCn.class)).getClipboardManager().registerClipboardContentChangeListener(aLambdaS62S1000000_11, true);
            this.LJ.put(listenerId, aLambdaS62S1000000_11);
            context.callBackResult(MapsKt__MapsKt.emptyMap());
            return;
        }
        Function1<? super String, Unit> function1 = (Function1) ((LinkedHashMap) this.LJ).get(listenerId);
        if (function1 != null) {
            ((DeviceServiceCn) this.LIZ.getService(DeviceServiceCn.class)).getClipboardManager().registerClipboardContentChangeListener(function1, false);
        }
        context.callBackResult(MapsKt__MapsKt.emptyMap());
    }

    public final void LIZ(boolean z, final UNBridgeContext uNBridgeContext, String str, JSONObject jSONObject) {
        HostMethodCtxService hostMethodCtxService = (HostMethodCtxService) this.LIZ.getService(HostMethodCtxService.class);
        if (hostMethodCtxService == null) {
            uNBridgeContext.callBackFailed(-1, "Host Method Service Not Found");
            return;
        }
        if (!z && !hostMethodCtxService.canInvokeHostMethod(str)) {
            uNBridgeContext.callBackFailed(-1, "Can't invoke this method");
            return;
        }
        Activity currentActivity = hostMethodCtxService.getCurrentActivity();
        if (currentActivity == null) {
            uNBridgeContext.callBackFailed(-1, "activity not found");
        } else {
            hostMethodCtxService.callHostMethodAsync(currentActivity, str, jSONObject, new HostMethodResponseListener() { // from class: X.1Bx6
                @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodResponseListener
                public final void onResponse(BdpHostMethodResult bdpHostMethodResult) throws JSONException {
                    if (bdpHostMethodResult == null) {
                        uNBridgeContext.callBackFailed(-1, "no Data Response");
                        return;
                    }
                    HashMap map = new HashMap();
                    if (bdpHostMethodResult.status == 0) {
                        map.put("extraInfo", bdpHostMethodResult.extraInfo);
                        map.put("responseData", bdpHostMethodResult.responseData);
                        uNBridgeContext.callBackResult(map);
                    } else {
                        map.put("extraInfo", bdpHostMethodResult.extraInfo);
                        uNBridgeContext.callBackFailed(bdpHostMethodResult.status, bdpHostMethodResult.extraInfo);
                    }
                }
            });
        }
    }
}
