package com.tt.miniapp.jsbridge;

import com.bytedance.aweme.open.commonbasic.BdpMgModuleService;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.cpapi.impl.common.helper.CpApiMonitorHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JscType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SApiRuntime implements IApiRuntimeBase {
    public final String TAG;
    public volatile boolean hasInitMap;
    public final JscType jscType;
    public BdpAppContext mAppContext;
    public final HashMap<String, AbsApiHandler> mHandlerMap;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
    public String getType() {
        return "CP_API";
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
    public int getRuntimeId() {
        return IApiRuntimeBase.DefaultImpls.getRuntimeId(this);
    }

    private final Map<String, AbsApiHandler> getHandlerMap() {
        if (this.hasInitMap) {
            return this.mHandlerMap;
        }
        synchronized (this.mHandlerMap) {
            if (this.hasInitMap) {
                return this.mHandlerMap;
            }
            this.hasInitMap = true;
            ArrayList arrayList = new ArrayList();
            if (Intrinsics.areEqual(this.jscType, JscType.Tmg.INSTANCE)) {
                arrayList.addAll(((BdpMgModuleService) BdpManager.getInst().getService(BdpMgModuleService.class)).getDefaultMgBaseModuleList());
            } else {
                List<AppBaseModule> expandAppBaseModuleList = ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).getExpandAppBaseModuleList();
                AppBaseModule miniAppExtensionModule = ((BdpMiniAppModuleService) BdpManager.getInst().getService(BdpMiniAppModuleService.class)).getMiniAppExtensionModule();
                List<AppBaseModule> defaultAppBaseModuleList = ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).getDefaultAppBaseModuleList();
                if (expandAppBaseModuleList != null) {
                    arrayList.addAll(expandAppBaseModuleList);
                }
                if (miniAppExtensionModule != null) {
                    arrayList.add(miniAppExtensionModule);
                }
                arrayList.addAll(defaultAppBaseModuleList);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AppBaseModule appBaseModule = (AppBaseModule) it.next();
                if (appBaseModule instanceof AppBaseCpApiModule) {
                    Map<String, AbsApiHandler> allBaseApiHandler = ((AppBaseCpApiModule) appBaseModule).getApiHandlerFetcher().getAllBaseApiHandler(this);
                    if (!allBaseApiHandler.isEmpty()) {
                        for (Map.Entry<String, AbsApiHandler> entry : allBaseApiHandler.entrySet()) {
                            if (!this.mHandlerMap.containsKey(entry.getKey())) {
                                this.mHandlerMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                }
            }
            Map<String, AbsApiHandler> allApiHandler = ((IRegulusApiService) BdpManager.getInst().getService(IRegulusApiService.class)).getAllApiHandler(this);
            if (allApiHandler != null) {
                allApiHandler.forEach(new BiConsumer() { // from class: com.tt.miniapp.jsbridge.SApiRuntime$getHandlerMap$1$4
                    @Override // java.util.function.BiConsumer
                    public final void accept(String k, AbsApiHandler v) {
                        Intrinsics.checkNotNullParameter(k, "k");
                        Intrinsics.checkNotNullParameter(v, "v");
                        this.this$0.mHandlerMap.put(k, v);
                    }
                });
            }
            return this.mHandlerMap;
        }
    }

    public final void bindAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mAppContext = appContext;
    }

    public SApiRuntime(JscType jscType) {
        Intrinsics.checkNotNullParameter(jscType, "jscType");
        this.jscType = jscType;
        this.TAG = "CpApiRuntime";
        this.mHandlerMap = new HashMap<>();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
    public ApiInvokeResult handleApiInvoke(final ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData syncApiCallbackData;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AbsApiHandler absApiHandler = getHandlerMap().get(apiInvokeInfo.getApiName());
        if (absApiHandler == null) {
            return ApiInvokeResult.NOT_HANDLE;
        }
        if (!absApiHandler.getApiInfoEntity().syncCall) {
            apiInvokeInfo.setAsyncApiCallbackListener(new ApiInvokeInfo.AsyncApiCallbackListener() { // from class: com.tt.miniapp.jsbridge.SApiRuntime.handleApiInvoke.1
                @Override // com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo.AsyncApiCallbackListener
                public void onAsyncApiCallback(ApiCallbackData apiCallbackData) {
                    Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
                    if (apiCallbackData.isFail()) {
                        CpApiMonitorHelper.INSTANCE.monitorInvokeApiFailed(SApiRuntime.this.mAppContext, apiInvokeInfo.getApiName(), apiCallbackData.toString());
                    }
                }
            });
        }
        try {
            ApiInvokeResult apiInvokeResultHandleApiInvoke = handleApiInvoke(absApiHandler, apiInvokeInfo);
            if (apiInvokeResultHandleApiInvoke.isHandle() && (syncApiCallbackData = apiInvokeResultHandleApiInvoke.getSyncApiCallbackData()) != null && syncApiCallbackData.isFail()) {
                CpApiMonitorHelper.INSTANCE.monitorInvokeApiFailed(this.mAppContext, apiInvokeInfo.getApiName(), syncApiCallbackData.toString());
                return apiInvokeResultHandleApiInvoke;
            }
            return apiInvokeResultHandleApiInvoke;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.j.sap", "hapiinv1", "java/lang/Throwable", ProfileManager.VERSION);
            CpApiMonitorHelper.INSTANCE.reportApiException(this.mAppContext, apiInvokeInfo.getApiName(), th);
            return new ApiInvokeResult(true, absApiHandler.buildNativeException(th));
        }
    }

    private final ApiInvokeResult handleApiInvoke(final AbsApiHandler absApiHandler, final ApiInvokeInfo apiInvokeInfo) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#handleApiInvoke apiName=");
        sb.append(apiInvokeInfo.getApiName());
        BdpLogger.i(str, StringBuilderCache.release(sb));
        absApiHandler.setApiInvokeInfo(apiInvokeInfo);
        apiInvokeInfo.setAsync(!absApiHandler.getApiInfoEntity().syncCall);
        if (!absApiHandler.getApiInfoEntity().syncCall) {
            if (apiInvokeInfo.triggerAsyncApiHandle(absApiHandler.getApiInfoEntity(), new Runnable() { // from class: com.tt.miniapp.jsbridge.SApiRuntime$handleApiInvoke$suc$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    absApiHandler.handleApiInvoke(apiInvokeInfo);
                }
            })) {
                return ApiInvokeResult.ASYNC_HANDLE;
            }
            return ApiInvokeResult.NOT_HANDLE;
        }
        return absApiHandler.handleApiInvoke(apiInvokeInfo);
    }
}
