package com.tt.miniapp.webbridge.sync;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class WebInsertTextAreaHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("tma_WebInsertTextAreaHandler", "params ", this.mArgs, " mCallbackId ", Integer.valueOf(this.mCallBackId));
        try {
            final JSONObject jSONObject = new JSONObject(this.mArgs);
            final NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.WebInsertTextAreaHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponentNew;
                    NativeComponentService nativeComponentService2 = nativeComponentService;
                    NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.TEXTAREA;
                    nativeComponentService2.setComponentExperiment(nativeComponent, jSONObject);
                    if (nativeComponentService.isComponentExperiment(nativeComponent)) {
                        extendDataFetchResultCreateComponentNew = nativeComponentService.createComponentV1(jSONObject.optString("textAreaId"), WebInsertTextAreaHandler.this.mRender.getWebViewId(), nativeComponent, ParamsProvider.from(jSONObject));
                    } else {
                        extendDataFetchResultCreateComponentNew = nativeComponentService.createComponentNew(jSONObject.optString("textAreaId"), WebInsertTextAreaHandler.this.mRender.getWebViewId(), "textarea", ParamsProvider.from(jSONObject), WebInsertTextAreaHandler.this);
                    }
                    if (extendDataFetchResultCreateComponentNew.isSuccess()) {
                        WebInsertTextAreaHandler webInsertTextAreaHandler = WebInsertTextAreaHandler.this;
                        ApiCallbackData.Builder builderCreateOk = ApiCallbackData.Builder.createOk(webInsertTextAreaHandler.getApiName());
                        builderCreateOk.appendResponseData("textAreaId", Integer.valueOf(extendDataFetchResultCreateComponentNew.getData().getComponentId()));
                        webInsertTextAreaHandler.invokeHandler(builderCreateOk.build().toString());
                        return;
                    }
                    WebInsertTextAreaHandler webInsertTextAreaHandler2 = WebInsertTextAreaHandler.this;
                    webInsertTextAreaHandler2.invokeHandler(webInsertTextAreaHandler2.buildInternalError(extendDataFetchResultCreateComponentNew.getErrMsg()));
                }
            });
            return CharacterUtils.empty();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.web85", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return buildNativeException(e);
        }
    }
}
