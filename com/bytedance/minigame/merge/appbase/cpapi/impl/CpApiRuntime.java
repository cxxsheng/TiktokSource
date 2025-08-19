package com.bytedance.minigame.merge.appbase.cpapi.impl;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.helper.CpApiMonitorHelper;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.ApiPermissionPreHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.AppPermissionPreHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.ForeBackgroundPreHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.LoginStatusPreHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CpApiRuntime implements IApiRuntime {
    public final String TAG;
    public final BdpAppContext context;
    public AbsApiPreHandler mApiPreHandler;
    public final AbsApiPreHandler mInternalApiPreHandler;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
    public String getType() {
        return "CP_API";
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime
    public BdpAppContext getAppContext() {
        return this.context;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
    public int getRuntimeId() {
        return IApiRuntime.DefaultImpls.getRuntimeId(this);
    }

    public CpApiRuntime(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.TAG = "CpApiRuntime";
        ApiPermissionPreHandler apiPermissionPreHandler = new ApiPermissionPreHandler(this, new ForeBackgroundPreHandler(this, new LoginStatusPreHandler(this, new AppPermissionPreHandler(this, null))));
        this.mInternalApiPreHandler = apiPermissionPreHandler;
        this.mApiPreHandler = apiPermissionPreHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setCustomizeApiPreHandler(com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler[] r4) {
        /*
            r3 = this;
            r2 = 0
            if (r4 == 0) goto L23
            java.util.Iterator r1 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r4)
        L7:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r1.next()
            com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler r0 = (com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler) r0
            if (r2 != 0) goto L17
            r2 = r0
            goto L7
        L17:
            r2.addApiPreHandlerAtLast(r0)
            goto L7
        L1b:
            if (r2 == 0) goto L23
            com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler r0 = r3.mInternalApiPreHandler
            r2.addApiPreHandlerAtLast(r0)
            goto L25
        L23:
            com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler r2 = r3.mInternalApiPreHandler
        L25:
            r3.mApiPreHandler = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.cpapi.impl.CpApiRuntime.setCustomizeApiPreHandler(com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler[]):void");
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
    public ApiInvokeResult handleApiInvoke(final ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData syncApiCallbackData;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AbsApiHandler absApiHandlerFetchApiHandler = null;
        for (AppBaseModule appBaseModule : this.context.m371getRegisteredAppBaseModules()) {
            if ((appBaseModule instanceof AppBaseCpApiModule) && (absApiHandlerFetchApiHandler = ((AppBaseCpApiModule) appBaseModule).getApiHandlerFetcher().fetchApiHandler(this, apiInvokeInfo)) != null) {
                break;
            }
        }
        if (absApiHandlerFetchApiHandler == null) {
            BdpLogger.e(this.TAG, "not handle api,apiName:", apiInvokeInfo.getApiName());
            return ApiInvokeResult.NOT_HANDLE;
        }
        if (!absApiHandlerFetchApiHandler.getApiInfoEntity().syncCall) {
            apiInvokeInfo.setAsyncApiCallbackListener(new ApiInvokeInfo.AsyncApiCallbackListener() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.CpApiRuntime.handleApiInvoke.1
                @Override // com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo.AsyncApiCallbackListener
                public void onAsyncApiCallback(ApiCallbackData apiCallbackData) {
                    Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
                    BdpLogger.d(CpApiRuntime.this.TAG, "api async callback apiName:", apiInvokeInfo.getApiName(), "data:", apiCallbackData);
                    if (apiCallbackData.isFail()) {
                        CpApiMonitorHelper.INSTANCE.monitorInvokeApiFailed(CpApiRuntime.this.context, apiInvokeInfo.getApiName(), apiCallbackData.toString());
                    }
                }
            });
        }
        try {
            ApiInvokeResult apiInvokeResultHandleApiInvoke = handleApiInvoke(absApiHandlerFetchApiHandler, apiInvokeInfo);
            if (apiInvokeResultHandleApiInvoke.isHandle() && (syncApiCallbackData = apiInvokeResultHandleApiInvoke.getSyncApiCallbackData()) != null) {
                BdpLogger.d(this.TAG, "api sync callback apiName:", apiInvokeInfo.getApiName(), "data:", syncApiCallbackData);
                if (syncApiCallbackData.isFail()) {
                    CpApiMonitorHelper.INSTANCE.monitorInvokeApiFailed(this.context, apiInvokeInfo.getApiName(), syncApiCallbackData.toString());
                    return apiInvokeResultHandleApiInvoke;
                }
                return apiInvokeResultHandleApiInvoke;
            }
            return apiInvokeResultHandleApiInvoke;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.app.cp.im.cpa1", "hapiinv1", "java/lang/Throwable", ProfileManager.VERSION);
            CpApiMonitorHelper.INSTANCE.reportApiException(this.context, apiInvokeInfo.getApiName(), th);
            return new ApiInvokeResult(true, absApiHandlerFetchApiHandler.buildNativeException(th));
        }
    }

    private final ApiInvokeResult handleApiInvoke(final AbsApiHandler absApiHandler, final ApiInvokeInfo apiInvokeInfo) {
        BdpLogger.i(this.TAG, "handleApiInvoke apiName:", apiInvokeInfo.getApiName());
        absApiHandler.setApiInvokeInfo(apiInvokeInfo);
        final AbsApiPreHandler absApiPreHandler = this.mApiPreHandler;
        if (!absApiHandler.getApiInfoEntity().syncCall) {
            absApiHandler.preHandleApiInvoke(apiInvokeInfo);
            if (apiInvokeInfo.triggerAsyncApiHandle(absApiHandler.getApiInfoEntity(), new Runnable() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.CpApiRuntime$handleApiInvoke$suc$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (absApiPreHandler.triggerPreHandleApi(apiInvokeInfo, absApiHandler) != null) {
                        BdpLogger.i(this.TAG, "preHandled apiName:", apiInvokeInfo.getApiName());
                    } else {
                        absApiHandler.handleApiInvoke(apiInvokeInfo);
                    }
                }
            })) {
                return ApiInvokeResult.ASYNC_HANDLE;
            }
            return ApiInvokeResult.NOT_HANDLE;
        }
        ApiInvokeResult apiInvokeResultTriggerPreHandleApi = absApiPreHandler.triggerPreHandleApi(apiInvokeInfo, absApiHandler);
        if (apiInvokeResultTriggerPreHandleApi != null) {
            BdpLogger.i(this.TAG, "preHandled apiName:", apiInvokeInfo.getApiName());
            return apiInvokeResultTriggerPreHandleApi;
        }
        return absApiHandler.handleApiInvoke(apiInvokeInfo);
    }
}
