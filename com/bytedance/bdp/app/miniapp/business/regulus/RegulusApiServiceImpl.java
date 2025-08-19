package com.bytedance.bdp.app.miniapp.business.regulus;

import X.C474760Icp;
import X.C477680IhX;
import X.C477710Iha;
import X.C477790Ihi;
import X.C477810Ihk;
import X.C477820Ihl;
import X.InterfaceC475130IdQ;
import com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.business.regulus.ability.RegulusFeatureManager;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ForeBackStrategyInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.LoginStatusInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.TaskConfig;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.bdp.appbase.strategy.ipc.MainStrategyProvider;
import com.bytedance.bdp.appbase.strategy.ipc.TaskResultIpcWrapper;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.impl.miniapp.handler.regulus.GetNativeFeaturesApiHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.Event;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RegulusApiServiceImpl implements IRegulusApiService {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(57));

    @Override // com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService
    public final Map<String, AbsApiHandler> getAllApiHandler(final IApiRuntimeBase apiRuntime) {
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        if (!RegulusManager.LIZIZ().LIZ) {
            return null;
        }
        HashMap map = new HashMap();
        PermissionInfoEntity permissionInfoEntity = PermissionInfoEntity.DEFAULT;
        ForeBackStrategyInfoEntity foreBackStrategyInfoEntity = ForeBackStrategyInfoEntity.DEFAULT;
        LoginStatusInfoEntity loginStatusInfoEntity = LoginStatusInfoEntity.DEFAULT;
        map.put("getNativeFeatures", new GetNativeFeaturesApiHandler(apiRuntime, new ApiInfoEntity("getNativeFeatures", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity)));
        map.put("getSnapshot", new C477790Ihi(apiRuntime, new ApiInfoEntity("getSnapshot", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity)));
        map.put("runPitayaTask", new C474760Icp(apiRuntime, new ApiInfoEntity("runPitayaTask", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity)));
        final ApiInfoEntity apiInfoEntity = new ApiInfoEntity("dispatchResult", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        map.put("dispatchResult", new AbsAsyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.0Idv
            public final void LIZ(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("param ");
                sb.append(str);
                sb.append(" is required");
                callbackFail(StringBuilderCache.release(sb), 20000, 99, "D");
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                boolean zBooleanValue;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                Object param = apiInvokeInfo.getParam("ruleId", String.class);
                if (param instanceof String) {
                    String str = (String) param;
                    Object param2 = apiInvokeInfo.getParam("mpId", String.class);
                    if (param2 instanceof String) {
                        String str2 = (String) param2;
                        Object param3 = apiInvokeInfo.getParam("pageUrl", String.class);
                        if (param3 instanceof String) {
                            String str3 = (String) param3;
                            new JSONObject();
                            Object param4 = apiInvokeInfo.getParam("params", JSONObject.class);
                            if (param4 instanceof JSONObject) {
                                JSONObject jSONObject = (JSONObject) param4;
                                Object param5 = apiInvokeInfo.getParam("needReport", Boolean.TYPE);
                                if (param5 instanceof Boolean) {
                                    zBooleanValue = ((Boolean) param5).booleanValue();
                                } else {
                                    zBooleanValue = true;
                                }
                                ((IRegulusApiService) BdpManager.getInst().getService(IRegulusApiService.class)).dispatchResult(str, str2, str3, jSONObject, zBooleanValue);
                                callbackOk();
                                return;
                            }
                            LIZ("params");
                            return;
                        }
                        LIZ("pageUrl");
                        return;
                    }
                    LIZ("mpId");
                    return;
                }
                LIZ("ruleId");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(apiRuntime, apiInfoEntity);
                Intrinsics.checkNotNullParameter(apiRuntime, "sandboxAppApiRuntime");
                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
            }
        });
        final ApiInfoEntity apiInfoEntity2 = new ApiInfoEntity("logUsage", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        map.put("logUsage", new AbsAsyncApiHandler(apiRuntime, apiInfoEntity2) { // from class: X.0Ihg
            public final void LIZ(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("param ");
                sb.append(str);
                sb.append(" is required");
                callbackFail(StringBuilderCache.release(sb), 20000, 99, "D");
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                String str;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                Object param = apiInvokeInfo.getParam("ruleId", String.class);
                if (param instanceof String) {
                    String str2 = (String) param;
                    Object param2 = apiInvokeInfo.getParam("mpId", String.class);
                    if (param2 instanceof String) {
                        String str3 = (String) param2;
                        Object param3 = apiInvokeInfo.getParam("timing", String.class);
                        if (param3 instanceof String) {
                            String time = (String) param3;
                            RegulusManager.Timing.Companion.getClass();
                            Intrinsics.checkNotNullParameter(time, "time");
                            for (RegulusManager.Timing timing : RegulusManager.Timing.values()) {
                                if (StringsKt__StringsJVMKt.equals(timing.getTime(), time, true)) {
                                    String time2 = timing.getTime();
                                    Object param4 = apiInvokeInfo.getParam("pageUrl", String.class);
                                    if (param4 instanceof String) {
                                        String str4 = (String) param4;
                                        Object param5 = apiInvokeInfo.getParam("success", Boolean.TYPE);
                                        if (param5 instanceof Boolean) {
                                            boolean zBooleanValue = ((Boolean) param5).booleanValue();
                                            Object param6 = apiInvokeInfo.getParam("startTime", Long.TYPE);
                                            if (param6 instanceof Long) {
                                                long jLongValue = ((Number) param6).longValue();
                                                Object param7 = apiInvokeInfo.getParam("error", String.class);
                                                if (param7 instanceof String) {
                                                    str = (String) param7;
                                                } else {
                                                    str = "";
                                                }
                                                ((IRegulusApiService) BdpManager.getInst().getService(IRegulusApiService.class)).logUsage(str2, time2, str3, str4, zBooleanValue, jLongValue, str);
                                                callbackOk();
                                                return;
                                            }
                                            LIZ("startTime");
                                            return;
                                        }
                                        LIZ("success");
                                        return;
                                    }
                                    LIZ("pageUrl");
                                    return;
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("invalid param ");
                            sb.append("timing");
                            sb.append(' ');
                            sb.append(time);
                            callbackFail(StringBuilderCache.release(sb), 21100, 1, "D");
                            return;
                        }
                        LIZ("timing");
                        return;
                    }
                    LIZ("mpId");
                    return;
                }
                LIZ("ruleId");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(apiRuntime, apiInfoEntity2);
                Intrinsics.checkNotNullParameter(apiRuntime, "sandboxAppApiRuntime");
                Intrinsics.checkNotNullParameter(apiInfoEntity2, "apiInfoEntity");
            }
        });
        map.put("textCheck", new C477810Ihk(apiRuntime, new ApiInfoEntity("textCheck", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity)));
        map.put("textMask", new C477820Ihl(apiRuntime, new ApiInfoEntity("textMask", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity)));
        return map;
    }

    @Override // com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService
    public final Object getNativeFeatures(String str, String str2, List<? extends IRegulusApiService.RegulusFeature> list, Continuation<? super JSONObject> continuation) {
        return RegulusFeatureManager.LIZ.LIZJ(str, str2, list, continuation);
    }

    @Override // com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService
    public final void getSnapshot(String mpId, String pageUrl, float f, InterfaceC475130IdQ<String> callback) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RegulusFeatureManager regulusFeatureManager = RegulusFeatureManager.LIZ;
        RegulusFeatureManager.LIZLLL(mpId, pageUrl, f, callback);
    }

    @Override // com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService
    public final void runPitayaTask(TaskConfig taskConfig, JSONObject jSONObject, Map<String, String> imgData, final TaskResultCallback callback) {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(imgData, "imgData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<String> list = RegulusManager.LIZIZ().LIZJ;
        if (list != null && list.contains(taskConfig.getKey())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("model ");
            sb.append(taskConfig.getKey());
            sb.append(" is disabled");
            callback.onResult(false, new StrategyError("BDP", -1, -1, StringBuilderCache.release(sb), null), null, null, null);
            return;
        }
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mainStrategyServiceProvider>(...)");
        ((MainStrategyProvider) value).executeModel(taskConfig, jSONObject, imgData, new IpcBaseCallback<TaskResultIpcWrapper>() { // from class: com.bytedance.bdp.app.miniapp.business.regulus.RegulusApiServiceImpl.runPitayaTask.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, TaskResultIpcWrapper taskResultIpcWrapper) {
                if (i == 100 && taskResultIpcWrapper != null) {
                    callback.onResult(taskResultIpcWrapper.getSuccess(), taskResultIpcWrapper.getError(), taskResultIpcWrapper.getOutputData(), taskResultIpcWrapper.getExtraParams(), taskResultIpcWrapper.getPackageInfo());
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("runPitayaTask ipc fail, message: ");
                sb2.append(str);
                String strRelease = StringBuilderCache.release(sb2);
                BdpLogger.e("RegulusApiService", strRelease);
                callback.onResult(false, new StrategyError("BDP", -1, -1, strRelease, null), null, null, null);
            }
        });
    }

    @Override // com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService
    public final void dispatchResult(String ruleId, String mpId, String pageUrl, JSONObject params, boolean z) {
        Intrinsics.checkNotNullParameter(ruleId, "ruleId");
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(params, "params");
        C477680IhX c477680IhX = RegulusManager.LIZ;
        C477710Iha c477710Iha = RegulusManager.LIZJ.get(ruleId);
        if (c477710Iha == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatchResult: rule not found, ruleId = ");
            sb.append(ruleId);
            BdpLogger.w("RegulusApiService", StringBuilderCache.release(sb));
        }
        if (z) {
            String str = null;
            Event.Builder builder = Event.builder("mp_regulus_result", AppContextManager.getAppContextByAppId(mpId), null, null);
            builder.kv("rule_id", ruleId);
            if (c477710Iha != null) {
                str = c477710Iha.LIZJ;
            }
            builder.kv("rule_version", str);
            builder.kv("page_url", pageUrl);
            builder.kv("params", params);
            builder.flush();
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService
    public final void logUsage(String ruleId, String timing, String mpId, String pageUrl, boolean z, long j, String str) {
        MetaInfo metaInfo;
        String str2;
        String str3;
        String str4;
        IAppInfo appInfo;
        Intrinsics.checkNotNullParameter(ruleId, "ruleId");
        Intrinsics.checkNotNullParameter(timing, "timing");
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        C477680IhX c477680IhX = RegulusManager.LIZ;
        C477710Iha c477710Iha = RegulusManager.LIZJ.get(ruleId);
        if (c477710Iha == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("logUsage: rule not found, ruleId = ");
            sb.append(ruleId);
            BdpLogger.w("RegulusApiService", StringBuilderCache.release(sb));
        }
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(mpId);
        String str5 = null;
        if (appContextByAppId != null && (appInfo = appContextByAppId.getAppInfo()) != null) {
            metaInfo = appInfo.getMetaInfo();
        } else {
            metaInfo = null;
        }
        Event.Builder builder = Event.builder("mp_regulus_metric", null, null, null);
        if (metaInfo != null) {
            str2 = metaInfo.appId;
        } else {
            str2 = null;
        }
        builder.kv("mp_id", str2);
        if (metaInfo != null) {
            str3 = metaInfo.version;
        } else {
            str3 = null;
        }
        builder.kv("mp_version", str3);
        if (metaInfo != null) {
            str4 = metaInfo.appName;
        } else {
            str4 = null;
        }
        builder.kv("mp_name", str4);
        builder.kv("stage", "execute");
        builder.kv("rule_id", ruleId);
        if (c477710Iha != null) {
            str5 = c477710Iha.LIZJ;
        }
        builder.kv("rule_version", str5);
        builder.kv("timing", timing);
        builder.kv("page_url", pageUrl);
        builder.kv("duration", Long.valueOf(jCurrentTimeMillis));
        builder.kv("success", Boolean.valueOf(z));
        builder.kv("error", str);
        builder.flush();
    }
}
