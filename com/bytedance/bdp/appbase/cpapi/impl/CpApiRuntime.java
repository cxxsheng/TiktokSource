package com.bytedance.bdp.appbase.cpapi.impl;

import X.C495240JNn;
import X.C495290JNs;
import X.C495340JNx;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.cpapi.impl.common.helper.CpApiMonitorHelper;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.permission.BdpApiPermissionService;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionUtils;
import com.bytedance.bdp.appbase.service.protocol.permission.SafeCheckService;
import com.bytedance.bdp.bdpbase.core.BdpApiOptAb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CpApiRuntime implements IApiRuntime {
    public final BdpAppContext LIZ;
    public final String LIZIZ;
    public final C495240JNn LIZJ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
    public final String getType() {
        return "CP_API";
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime
    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
    public final int getRuntimeId() {
        return IApiRuntime.DefaultImpls.getRuntimeId(this);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0JNw] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0JNo] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0JNn] */
    public CpApiRuntime(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = "CpApiRuntime";
        final C495340JNx c495340JNx = new C495340JNx(this);
        final C495290JNs c495290JNs = new C495290JNs(this, new AbsApiPreHandler(this, c495340JNx) { // from class: X.0JNw
            public final Lazy LIZ;
            public final Lazy LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, c495340JNx);
                Intrinsics.checkNotNullParameter(this, "apiRuntime");
                this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 249));
                this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 250));
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler
            public final ApiInvokeResult preHandleApi(ApiInvokeInfo apiInvokeInfo, AbsApiHandler apiHandler) {
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                Intrinsics.checkNotNullParameter(apiHandler, "apiHandler");
                if ((apiHandler.getApiInfoEntity().getLoginStatusInfoEntity().getDependHostLogin() || apiHandler.getApiInfoEntity().getLoginStatusInfoEntity().getDependPlatformLogin()) && !((HostInfoService) this.LIZ.getValue()).getHostAppUserInfo().isLogin()) {
                    if (apiHandler instanceof AbsAsyncApiHandler) {
                        ((AbsAsyncApiHandler) apiHandler).callbackHostNotLoginError();
                        return ApiInvokeResult.ASYNC_HANDLE;
                    }
                    return new ApiInvokeResult(true, CallbackDataHelper.buildHostNotLogin(apiInvokeInfo.getApiName()));
                }
                if (apiHandler.getApiInfoEntity().getLoginStatusInfoEntity().getDependPlatformLogin()) {
                    String platformSession = ((SandboxAppService) this.LIZIZ.getValue()).getPlatformSession();
                    if (platformSession == null || platformSession.length() == 0) {
                        if (apiHandler instanceof AbsAsyncApiHandler) {
                            ((AbsAsyncApiHandler) apiHandler).callbackPlatformNotLoginError();
                            return ApiInvokeResult.ASYNC_HANDLE;
                        }
                        return new ApiInvokeResult(true, CallbackDataHelper.buildPlatformNotLogin(apiInvokeInfo.getApiName()));
                    }
                    return null;
                }
                return null;
            }
        });
        final ?? r3 = new AbsApiPreHandler(this, c495290JNs) { // from class: X.0JNo
            public final SafeCheckService LIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, c495290JNs);
                Intrinsics.checkNotNullParameter(this, "apiRuntime");
                this.LIZ = (SafeCheckService) this.getAppContext().getService(SafeCheckService.class);
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler
            public final ApiInvokeResult preHandleApi(ApiInvokeInfo apiInvokeInfo, AbsApiHandler apiHandler) {
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                Intrinsics.checkNotNullParameter(apiHandler, "apiHandler");
                if (Intrinsics.areEqual(apiInvokeInfo.getString("__from___"), "bullet")) {
                    return null;
                }
                String api = apiHandler.getApiInfoEntity().getApi();
                if (this.LIZ.isInJsbCheckBlockListOpt(api)) {
                    if (apiHandler instanceof AbsAsyncApiHandler) {
                        ((AbsAsyncApiHandler) apiHandler).callbackPlatformAuthDeny();
                        return ApiInvokeResult.ASYNC_HANDLE;
                    }
                    return new ApiInvokeResult(true, apiHandler.buildPlatformAuthDeny());
                }
                String string = apiInvokeInfo.getString("_from");
                String string2 = apiInvokeInfo.getString("_pluginName");
                BdpAppContext appContext = getContext();
                Lazy lazy = PermissionUtils.LIZ;
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                Intrinsics.checkNotNullParameter(api, "api");
                if (!((BdpApiPermissionService) PermissionUtils.LIZ.getValue()).isApiInBlockList(appContext, api, string, string2)) {
                    return null;
                }
                if (apiHandler instanceof AbsAsyncApiHandler) {
                    ((AbsAsyncApiHandler) apiHandler).callbackPlatformAuthDeny();
                    return ApiInvokeResult.ASYNC_HANDLE;
                }
                return new ApiInvokeResult(true, apiHandler.buildPlatformAuthDeny());
            }
        };
        this.LIZJ = new AbsApiPreHandler(this, r3) { // from class: X.0JNn
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, r3);
                Intrinsics.checkNotNullParameter(this, "apiRuntime");
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler
            public final ApiInvokeResult preHandleApi(ApiInvokeInfo apiInvokeInfo, AbsApiHandler apiHandler) {
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                Intrinsics.checkNotNullParameter(apiHandler, "apiHandler");
                String strLIZ = C488940Izh.LIZ(getApiRuntime().getAppContext(), apiInvokeInfo.getApiName());
                if (Intrinsics.areEqual(strLIZ, BuiltinFetcher.BUILTIN_DIR)) {
                    if (apiHandler instanceof AbsAsyncApiHandler) {
                        ((AbsAsyncApiHandler) apiHandler).callbackMethodDeprecated();
                        return ApiInvokeResult.ASYNC_HANDLE;
                    }
                    return new ApiInvokeResult(true, CallbackDataHelper.buildMethodDeprecated(apiInvokeInfo.getApiName()));
                }
                if (Intrinsics.areEqual(strLIZ, "warning_offline")) {
                    BdpLogger.w("ApiOfflinePreHandler", apiInvokeInfo.getApiName(), "will be deprecated");
                    return null;
                }
                return null;
            }
        };
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
    public final ApiInvokeResult handleApiInvoke(final ApiInvokeInfo apiInvokeInfo) {
        AbsApiHandler absApiHandlerFetchApiHandler;
        ApiCallbackData syncApiCallbackData;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        for (AppBaseModule appBaseModule : this.LIZ.m371getRegisteredAppBaseModules()) {
            if ((appBaseModule instanceof AppBaseCpApiModule) && (absApiHandlerFetchApiHandler = ((AppBaseCpApiModule) appBaseModule).getApiHandlerFetcher().fetchApiHandler(this, apiInvokeInfo)) != null) {
                if (!absApiHandlerFetchApiHandler.getApiInfoEntity().syncCall) {
                    apiInvokeInfo.setAsyncApiCallbackListener(new ApiInvokeInfo.AsyncApiCallbackListener() { // from class: X.0JNk
                        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo.AsyncApiCallbackListener
                        public final void onAsyncApiCallback(ApiCallbackData apiCallbackData) {
                            Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
                            if (apiCallbackData.isFail()) {
                                CpApiMonitorHelper.INSTANCE.monitorInvokeApiFailed(this.LIZ.LIZ, apiInvokeInfo.getApiName(), apiCallbackData.toString());
                            }
                        }
                    });
                }
                try {
                    ApiInvokeResult apiInvokeResultLIZ = LIZ(absApiHandlerFetchApiHandler, apiInvokeInfo);
                    if (apiInvokeResultLIZ.isHandle() && (syncApiCallbackData = apiInvokeResultLIZ.getSyncApiCallbackData()) != null && syncApiCallbackData.isFail()) {
                        CpApiMonitorHelper.INSTANCE.monitorInvokeApiFailed(this.LIZ, apiInvokeInfo.getApiName(), syncApiCallbackData.toString());
                        return apiInvokeResultLIZ;
                    }
                    return apiInvokeResultLIZ;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.app.cp.im.cpa1", "hapiinv1", "java/lang/Throwable", ProfileManager.VERSION);
                    CpApiMonitorHelper.INSTANCE.reportApiException(this.LIZ, apiInvokeInfo.getApiName(), th);
                    return new ApiInvokeResult(true, absApiHandlerFetchApiHandler.buildNativeException(th));
                }
            }
        }
        return ApiInvokeResult.NOT_HANDLE;
    }

    public final ApiInvokeResult LIZ(final AbsApiHandler absApiHandler, final ApiInvokeInfo apiInvokeInfo) {
        ApiInvokeResult apiInvokeResultTriggerPreHandleApi;
        BdpAppContextLogger log = this.LIZ.getLog();
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#handleApiInvoke apiName=");
        sb.append(apiInvokeInfo.getApiName());
        log.i(str, StringBuilderCache.release(sb));
        absApiHandler.setApiInvokeInfo(apiInvokeInfo);
        apiInvokeInfo.setAsync(!absApiHandler.getApiInfoEntity().syncCall);
        final C495240JNn c495240JNn = this.LIZJ;
        if (!absApiHandler.getApiInfoEntity().syncCall) {
            if (apiInvokeInfo.triggerAsyncApiHandle(absApiHandler.getApiInfoEntity(), new Runnable() { // from class: X.0JNl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!BdpApiOptAb.noPreHandle(apiInvokeInfo.getApiName()) && c495240JNn.triggerPreHandleApi(apiInvokeInfo, absApiHandler) != null) {
                        BdpLogger.i(this.LIZIZ, "preHandled apiName:", apiInvokeInfo.getApiName());
                    } else {
                        absApiHandler.handleApiInvoke(apiInvokeInfo);
                    }
                }
            })) {
                return ApiInvokeResult.ASYNC_HANDLE;
            }
            return ApiInvokeResult.NOT_HANDLE;
        }
        if (!BdpApiOptAb.noPreHandle(apiInvokeInfo.getApiName()) && (apiInvokeResultTriggerPreHandleApi = c495240JNn.triggerPreHandleApi(apiInvokeInfo, absApiHandler)) != null) {
            BdpLogger.i(this.LIZIZ, "preHandled apiName:", apiInvokeInfo.getApiName());
            return apiInvokeResultTriggerPreHandleApi;
        }
        return absApiHandler.handleApiInvoke(apiInvokeInfo);
    }
}
