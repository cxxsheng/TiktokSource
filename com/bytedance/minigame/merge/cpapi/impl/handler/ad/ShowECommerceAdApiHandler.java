package com.bytedance.minigame.merge.cpapi.impl.handler.ad;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShowECommerceAdApiHandler;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ShowECommerceAdApiHandler extends AbsShowECommerceAdApiHandler {
    public ShowECommerceAdApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShowECommerceAdApiHandler
    public void handleApi(AbsShowECommerceAdApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        AdApiService adApiService = (AdApiService) getContext().getService(AdApiService.class);
        JSONObject jSONObject = paramParser.extra_data;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        adApiService.showECommerceAd(paramParser.ad_unit_id, paramParser.banner_type.intValue(), jSONObject, new AdCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ad.ShowECommerceAdApiHandler.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onContextException() {
                ShowECommerceAdApiHandler.this.callbackContextException();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported() {
                ShowECommerceAdApiHandler.this.callbackFeatureNotSupport();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onSuccess(Object obj) {
                ShowECommerceAdApiHandler showECommerceAdApiHandler = ShowECommerceAdApiHandler.this;
                AbsShowECommerceAdApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsShowECommerceAdApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.data((JSONObject) obj);
                showECommerceAdApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onFailure(int i, int i2, String str, String str2, Throwable th) {
                switch (i) {
                    case 1001:
                        ShowECommerceAdApiHandler showECommerceAdApiHandler = ShowECommerceAdApiHandler.this;
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        sandboxJsonObject.put("errCode", Integer.valueOf(i));
                        showECommerceAdApiHandler.callbackErrorAdParams(sandboxJsonObject);
                        break;
                    case 1002:
                        ShowECommerceAdApiHandler showECommerceAdApiHandler2 = ShowECommerceAdApiHandler.this;
                        SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
                        sandboxJsonObject2.put("errCode", Integer.valueOf(i));
                        showECommerceAdApiHandler2.callbackErrorAdInvalid(str2, sandboxJsonObject2);
                        break;
                    case 1003:
                        ShowECommerceAdApiHandler.this.callbackInternalError(str2);
                        break;
                    case 1004:
                    case 1005:
                    case 1007:
                    default:
                        ShowECommerceAdApiHandler.this.callbackUnknownError(str2);
                        break;
                    case 1006:
                        ShowECommerceAdApiHandler.this.callbackFeatureNotSupport();
                        break;
                    case 1008:
                        ShowECommerceAdApiHandler showECommerceAdApiHandler3 = ShowECommerceAdApiHandler.this;
                        SandboxJsonObject sandboxJsonObject3 = new SandboxJsonObject();
                        sandboxJsonObject3.put("errCode", Integer.valueOf(i));
                        showECommerceAdApiHandler3.callbackErrorAdClosed(sandboxJsonObject3);
                        break;
                    case 1009:
                        ShowECommerceAdApiHandler showECommerceAdApiHandler4 = ShowECommerceAdApiHandler.this;
                        SandboxJsonObject sandboxJsonObject4 = new SandboxJsonObject();
                        sandboxJsonObject4.put("errCode", Integer.valueOf(i));
                        showECommerceAdApiHandler4.callbackErrorAdPageClosed(sandboxJsonObject4);
                        break;
                }
            }
        });
    }
}
