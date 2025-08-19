package com.bytedance.minigame.merge.cpapi.impl.handler.innerability.modalwebview;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOpenModalWebviewApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class OpenModalWebviewApiHandler extends AbsOpenModalWebviewApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenModalWebviewApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOpenModalWebviewApiHandler
    public void handleApi(AbsOpenModalWebviewApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((InnerService) getContext().getService(InnerService.class)).openModalWebView(apiInvokeInfo.getJsonParams().toString(), new InnerService.ICallbackResult() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.innerability.modalwebview.OpenModalWebviewApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService.ICallbackResult
            public void onSuccess(JSONObject jSONObject) {
                Intrinsics.checkNotNull(jSONObject);
                String strOptString = jSONObject.optString("id");
                OpenModalWebviewApiHandler openModalWebviewApiHandler = OpenModalWebviewApiHandler.this;
                AbsOpenModalWebviewApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsOpenModalWebviewApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.id(strOptString);
                openModalWebviewApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService.ICallbackResult
            public void onFail(Integer num, String str) {
                OpenModalWebviewApiHandler openModalWebviewApiHandler = OpenModalWebviewApiHandler.this;
                if (str == null) {
                    str = "unknown error";
                }
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put("errCode", num);
                openModalWebviewApiHandler.callbackOpenFail(str, sandboxJsonObject);
            }
        });
    }
}
