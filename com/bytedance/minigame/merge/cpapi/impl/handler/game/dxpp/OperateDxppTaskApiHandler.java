package com.bytedance.minigame.merge.cpapi.impl.handler.game.dxpp;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadModel;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnDxppTaskStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateDxppTaskApiHandler;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class OperateDxppTaskApiHandler extends AbsOperateDxppTaskApiHandler {
    public OperateDxppTaskApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateDxppTaskApiHandler
    public void handleApi(AbsOperateDxppTaskApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        DownloadService downloadService = (DownloadService) getContext().getService(DownloadService.class);
        if (downloadService != null && downloadService.isSupported()) {
            final DownloadModel downloadModelFromJson = DownloadModel.fromJson(apiInvokeInfo.getJsonParams().toJson());
            downloadService.operateDownloadTask(downloadModelFromJson, new DownloadCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.game.dxpp.OperateDxppTaskApiHandler.1
                @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
                public void onSuccess(JSONObject jSONObject) {
                    OperateDxppTaskApiHandler operateDxppTaskApiHandler = OperateDxppTaskApiHandler.this;
                    AbsOperateDxppTaskApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsOperateDxppTaskApiHandler.CallbackParamBuilder.create();
                    callbackParamBuilderCreate.data(jSONObject);
                    operateDxppTaskApiHandler.callbackOk(callbackParamBuilderCreate.build());
                }

                @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
                public void onFailure(int i, String str) {
                    if (i != 0) {
                        if (i != 1) {
                            OperateDxppTaskApiHandler.this.callbackUnknownError("operateDxppTask");
                            return;
                        } else {
                            OperateDxppTaskApiHandler.this.callbackGetTaskFailure();
                            return;
                        }
                    }
                    OperateDxppTaskApiHandler.this.callbackFeatureNotSupport();
                }

                @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
                public void onDownloadTaskStateChanged(String str, JSONObject jSONObject) {
                    IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                    IApiRuntimeBase currentApiRuntime = OperateDxppTaskApiHandler.this.getCurrentApiRuntime();
                    OnDxppTaskStateChangeApiInvokeParamBuilder onDxppTaskStateChangeApiInvokeParamBuilderCreate = OnDxppTaskStateChangeApiInvokeParamBuilder.create();
                    onDxppTaskStateChangeApiInvokeParamBuilderCreate.guid(downloadModelFromJson.guid);
                    onDxppTaskStateChangeApiInvokeParamBuilderCreate.state(str);
                    onDxppTaskStateChangeApiInvokeParamBuilderCreate.data(jSONObject);
                    apiRuntime.handleApiInvoke(ApiInvokeInfo.Builder.create(currentApiRuntime, "onDxppTaskStateChange", onDxppTaskStateChangeApiInvokeParamBuilderCreate.build()).build());
                }
            });
        } else {
            callbackFeatureNotSupport();
        }
    }
}
