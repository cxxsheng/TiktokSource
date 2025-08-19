package com.bytedance.bdp.app.miniapp.anniex.lynxmodule;

import X.C1516520pSR;
import X.C1C23;
import X.C1C24;
import X.C497620JWr;
import Y.ACallableS418S0100000_31;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.jsbridge.JSModule;
import com.lynx.jsbridge.LynxContextModule;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.tt.miniapp.event.ApiInvokeEventHelper;
import com.tt.miniapp.msg.MiniAppApiInvokeParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class BdpApiLynxModule extends LynxContextModule {
    public static final C1C24 Companion = new Object() { // from class: X.1C24
    };
    public BdpAppContext bdpAppContext;
    public String invokeType;
    public final LynxContext lynxContext;
    public final C1C23 lynxModelEnv;
    public final IAsyncApiHandleScheduler mAsyncApiHandleExecutor;
    public final IApiRuntimeBase mSendDataToOtherRuntime;
    public final Object param;

    public final LynxContext getLynxContext() {
        return this.lynxContext;
    }

    public final Object getParam() {
        return this.param;
    }

    private final void callbackResponse(Callback callback, JSONObject jSONObject) {
        JavaOnlyMap javaOnlyMapLIZIZ = C1516520pSR.LIZIZ(jSONObject);
        if (callback != null) {
            callback.invoke(javaOnlyMapLIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpApiLynxModule(LynxContext lynxContext, Object param) {
        super(lynxContext);
        Intrinsics.checkNotNullParameter(lynxContext, "lynxContext");
        Intrinsics.checkNotNullParameter(param, "param");
        this.lynxContext = lynxContext;
        this.param = param;
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type com.bytedance.bdp.app.miniapp.anniex.lynxmodule.BdpApiLynxModule.LynxModelEnv");
        C1C23 c1c23 = (C1C23) param;
        this.lynxModelEnv = c1c23;
        this.bdpAppContext = c1c23.LIZ;
        this.invokeType = c1c23.LIZIZ;
        this.mAsyncApiHandleExecutor = new IAsyncApiHandleScheduler() { // from class: X.0JNq
            public final GroupConfig LIZ = BdpTask.Companion.produceGroup(1);

            /* JADX WARN: Removed duplicated region for block: B:19:0x0055 A[ADDED_TO_REGION, REMOVE] */
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void scheduleHandle(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity r5, java.lang.Runnable r6) {
                /*
                    r4 = this;
                    java.lang.String r0 = "apiInfoEntity"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "asyncApiHandleRunnable"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.bytedance.bdp.appbase.base.bdptask.BdpTask$Builder r3 = new com.bytedance.bdp.appbase.base.bdptask.BdpTask$Builder
                    r3.<init>()
                    java.lang.String r2 = r5.getScheduler()
                    int r1 = r2.hashCode()
                    r0 = -902265784(0xffffffffca388448, float:-3023122.0)
                    if (r1 == r0) goto L47
                    r0 = 3343801(0x3305b9, float:4.685663E-39)
                    if (r1 == r0) goto L3b
                    r0 = 3446812(0x34981c, float:4.830012E-39)
                    if (r1 != r0) goto L55
                    java.lang.String r0 = "pool"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L55
                    r3.onOWN()
                L31:
                    r3.runnable(r6)
                    r3.nonCancel()
                    r3.start()
                    return
                L3b:
                    java.lang.String r0 = "main"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L55
                    r3.onMain()
                    goto L31
                L47:
                    java.lang.String r0 = "single"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L55
                    com.bytedance.bdp.appbase.base.bdptask.GroupConfig r0 = r4.LIZ
                    r3.group(r0)
                    goto L31
                L55:
                    r3.onOWN()
                    goto L31
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C495270JNq.scheduleHandle(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity, java.lang.Runnable):void");
            }
        };
        this.mSendDataToOtherRuntime = new IApiRuntimeBase() { // from class: X.0JP5
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
            public final int getRuntimeId() {
                return 0;
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
            public final String getType() {
                return "ANNIE";
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
            public final ApiInvokeResult handleApiInvoke(ApiInvokeInfo invokeApiInfo) {
                Intrinsics.checkNotNullParameter(invokeApiInfo, "invokeApiInfo");
                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                javaOnlyArray.pushString(invokeApiInfo.getApiName());
                JavaOnlyMap javaOnlyMapLIZIZ = C1516520pSR.LIZIZ(invokeApiInfo.getJsonParams().toJson());
                JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
                javaOnlyArray2.pushMap(javaOnlyMapLIZIZ);
                javaOnlyArray.pushArray(javaOnlyArray2);
                JSModule jSModule = this.LIZ.getLynxContext().getJSModule("BDLynxAPIModule");
                if (jSModule != null) {
                    jSModule.fire("emit", javaOnlyArray);
                }
                return ApiInvokeResult.ASYNC_HANDLE;
            }
        };
    }

    @LynxMethod
    public final WritableMap invokeSync(String apiName, ReadableMap readableMap) {
        JSONObject jSONObject;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/bdp/app/miniapp/anniex/lynxmodule/BdpApiLynxModule", "invokeSync", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;)Lcom/lynx/react/bridge/WritableMap;"}, apiName, readableMap)) {
            return new JavaOnlyMap();
        }
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke apiName=");
        sb.append(apiName);
        BdpLogger.i("BdpApiLynxModule", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        ApiInvokeInfo.Builder builderCreate = ApiInvokeInfo.Builder.Companion.create(this.mSendDataToOtherRuntime, apiName, new MiniAppApiInvokeParam(new ACallableS418S0100000_31(readableMap, 2)));
        builderCreate.asyncApiConfig(this.mAsyncApiHandleExecutor, new C497620JWr(null));
        ApiInvokeInfo apiInvokeInfoBuild = builderCreate.build();
        ApiInvokeResult apiInvokeResultHandleApiInvoke = ((AnnieContainerContextService) this.bdpAppContext.getService(AnnieContainerContextService.class)).getSApiRuntime().handleApiInvoke(apiInvokeInfoBuild);
        if (!apiInvokeResultHandleApiInvoke.isHandle()) {
            apiInvokeResultHandleApiInvoke = ((CpApiService) this.bdpAppContext.getService(CpApiService.class)).getApiRuntime().handleApiInvoke(apiInvokeInfoBuild);
        }
        if (apiInvokeResultHandleApiInvoke.isHandle()) {
            ApiCallbackData syncApiCallbackData = apiInvokeResultHandleApiInvoke.getSyncApiCallbackData();
            ApiInvokeEventHelper apiInvokeEventHelper = ApiInvokeEventHelper.INSTANCE;
            BdpAppContext bdpAppContext = this.bdpAppContext;
            String apiName2 = apiInvokeInfoBuild.getApiName();
            boolean zIsAsync = apiInvokeInfoBuild.isAsync();
            String str = this.invokeType;
            long backFgTs = apiInvokeInfoBuild.getBackFgTs();
            if (syncApiCallbackData == null || (jSONObject = syncApiCallbackData.getCallbackDataJson()) == null) {
                jSONObject = new JSONObject();
            }
            apiInvokeEventHelper.mpApiInvoke(bdpAppContext, apiName2, zIsAsync, str, jCurrentTimeMillis, backFgTs, jSONObject);
            if (syncApiCallbackData == null) {
                JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                lynxBridgeHook.hookReturn(javaOnlyMap);
                return javaOnlyMap;
            }
            JavaOnlyMap javaOnlyMapLIZIZ = C1516520pSR.LIZIZ(syncApiCallbackData.getCallbackDataJson());
            lynxBridgeHook.hookReturn(javaOnlyMapLIZIZ);
            return javaOnlyMapLIZIZ;
        }
        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.Companion.createFail(apiName, "api is not exist", 0).build();
        ApiInvokeEventHelper.INSTANCE.mpApiInvoke(this.bdpAppContext, apiInvokeInfoBuild.getApiName(), apiInvokeInfoBuild.isAsync(), this.invokeType, jCurrentTimeMillis, apiInvokeInfoBuild.getBackFgTs(), apiCallbackDataBuild.getCallbackDataJson());
        JavaOnlyMap javaOnlyMapLIZIZ2 = C1516520pSR.LIZIZ(apiCallbackDataBuild.getCallbackDataJson());
        lynxBridgeHook.hookReturn(javaOnlyMapLIZIZ2);
        return javaOnlyMapLIZIZ2;
    }

    @LynxMethod
    public final void invoke(String apiName, ReadableMap readableMap, Callback callback) {
        JSONObject jSONObject;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/bdp/app/miniapp/anniex/lynxmodule/BdpApiLynxModule", "invoke", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, apiName, readableMap, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke apiName=");
        sb.append(apiName);
        BdpLogger.i("BdpApiLynxModule", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        ApiInvokeInfo.Builder builderCreate = ApiInvokeInfo.Builder.Companion.create(this.mSendDataToOtherRuntime, apiName, new MiniAppApiInvokeParam(new ACallableS418S0100000_31(readableMap, 1)));
        builderCreate.asyncApiConfig(this.mAsyncApiHandleExecutor, new C497620JWr(callback));
        ApiInvokeInfo apiInvokeInfoBuild = builderCreate.build();
        ApiInvokeResult apiInvokeResultHandleApiInvoke = ((AnnieContainerContextService) this.bdpAppContext.getService(AnnieContainerContextService.class)).getSApiRuntime().handleApiInvoke(apiInvokeInfoBuild);
        if (!apiInvokeResultHandleApiInvoke.isHandle()) {
            apiInvokeResultHandleApiInvoke = ((CpApiService) this.bdpAppContext.getService(CpApiService.class)).getApiRuntime().handleApiInvoke(apiInvokeInfoBuild);
        }
        if (apiInvokeResultHandleApiInvoke.isHandle()) {
            ApiCallbackData syncApiCallbackData = apiInvokeResultHandleApiInvoke.getSyncApiCallbackData();
            ApiInvokeEventHelper apiInvokeEventHelper = ApiInvokeEventHelper.INSTANCE;
            BdpAppContext bdpAppContext = this.bdpAppContext;
            String apiName2 = apiInvokeInfoBuild.getApiName();
            boolean zIsAsync = apiInvokeInfoBuild.isAsync();
            String str = this.invokeType;
            long backFgTs = apiInvokeInfoBuild.getBackFgTs();
            if (syncApiCallbackData == null || (jSONObject = syncApiCallbackData.getCallbackDataJson()) == null) {
                jSONObject = new JSONObject();
            }
            apiInvokeEventHelper.mpApiInvoke(bdpAppContext, apiName2, zIsAsync, str, jCurrentTimeMillis, backFgTs, jSONObject);
            if (syncApiCallbackData != null) {
                callbackResponse(callback, syncApiCallbackData.getCallbackDataJson());
                lynxBridgeHook.hookReturn(null);
                return;
            } else {
                lynxBridgeHook.hookReturn(null);
                return;
            }
        }
        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.Companion.createFail(apiName, "api is not exist", 0).build();
        ApiInvokeEventHelper.INSTANCE.mpApiInvoke(this.bdpAppContext, apiInvokeInfoBuild.getApiName(), apiInvokeInfoBuild.isAsync(), this.invokeType, jCurrentTimeMillis, apiInvokeInfoBuild.getBackFgTs(), apiCallbackDataBuild.getCallbackDataJson());
        callbackResponse(callback, apiCallbackDataBuild.getCallbackDataJson());
        lynxBridgeHook.hookReturn(null);
    }
}
