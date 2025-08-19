package com.tt.miniapp.webbridge.sync.map;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class InsertMapContextHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("tma_InsertMapHandler", this.mArgs);
        BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.map.InsertMapContextHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InsertMapContextHandler insertMapContextHandler = InsertMapContextHandler.this;
                if (insertMapContextHandler.mRender == null) {
                    insertMapContextHandler.invokeHandler(insertMapContextHandler.buildInternalError("render is null"));
                    return;
                }
                try {
                    ParamsProvider.JsonParamsProvider jsonParamsProviderFrom = ParamsProvider.from(new JSONObject(InsertMapContextHandler.this.mArgs));
                    NativeComponentService nativeComponentService = (NativeComponentService) InsertMapContextHandler.this.getAppContext().getService(NativeComponentService.class);
                    NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.MAP;
                    nativeComponentService.setComponentExperiment(nativeComponent, jsonParamsProviderFrom.asJsonObj());
                    String errMsg = "";
                    if (nativeComponentService.isComponentExperiment(nativeComponent)) {
                        nativeComponentService.createComponentAsync(jsonParamsProviderFrom.asJsonObj().optString("mapId", ""), InsertMapContextHandler.this.mRender.getWebViewId(), nativeComponent, jsonParamsProviderFrom, InsertMapContextHandler.this);
                        return;
                    }
                    ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponent = nativeComponentService.createComponent(InsertMapContextHandler.this.mRender.getWebViewId(), "map", jsonParamsProviderFrom, InsertMapContextHandler.this);
                    BaseAppComponent data = extendDataFetchResultCreateComponent.getData();
                    if (extendDataFetchResultCreateComponent.isSuccess() && data != null) {
                        nativeComponentService.addEmbedIdToViewIdMap(jsonParamsProviderFrom.optString("mapId", String.valueOf(data.getComponentId())), data.getComponentId());
                        return;
                    }
                    InsertMapContextHandler insertMapContextHandler2 = InsertMapContextHandler.this;
                    if (extendDataFetchResultCreateComponent.getErrMsg() != null) {
                        errMsg = extendDataFetchResultCreateComponent.getErrMsg();
                    }
                    insertMapContextHandler2.callbackFailInternalError(errMsg);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.map.InsertMapContextHandler$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    InsertMapContextHandler insertMapContextHandler3 = InsertMapContextHandler.this;
                    insertMapContextHandler3.invokeHandler(insertMapContextHandler3.buildNativeException(e));
                }
            }
        });
        return CharacterUtils.empty();
    }
}
