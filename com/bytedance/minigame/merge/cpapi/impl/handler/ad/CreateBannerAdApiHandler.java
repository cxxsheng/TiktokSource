package com.bytedance.minigame.merge.cpapi.impl.handler.ad;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnBannerAdStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateBannerAdApiHandler;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class CreateBannerAdApiHandler extends AbsCreateBannerAdApiHandler {
    public CreateBannerAdApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateBannerAdApiHandler
    public void handleApi(AbsCreateBannerAdApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        final GameAdModel gameAdModel = new GameAdModel(apiInvokeInfo.getJsonParams().toString());
        gameAdModel.setOnAdStateChangeListener(new OnAdStateChangeListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ad.CreateBannerAdApiHandler.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener
            public void onAdStateChange(String str, String str2, JSONObject jSONObject) {
                if ("initiative_close".equals(str2)) {
                    BannerAdShowFrequencyController.Companion.initiativeCloseAd();
                    str2 = "close";
                }
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                IApiRuntimeBase currentApiRuntime = CreateBannerAdApiHandler.this.getCurrentApiRuntime();
                OnBannerAdStateChangeApiInvokeParamBuilder onBannerAdStateChangeApiInvokeParamBuilderCreate = OnBannerAdStateChangeApiInvokeParamBuilder.create();
                onBannerAdStateChangeApiInvokeParamBuilderCreate.adUnitId(str);
                onBannerAdStateChangeApiInvokeParamBuilderCreate.state(str2);
                onBannerAdStateChangeApiInvokeParamBuilderCreate.data(jSONObject);
                apiRuntime.handleApiInvoke(ApiInvokeInfo.Builder.create(currentApiRuntime, "onBannerAdStateChange", onBannerAdStateChangeApiInvokeParamBuilderCreate.build()).build());
            }
        });
        ((AdApiService) getContext().getService(AdApiService.class)).createBannerAd(gameAdModel, new AdCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ad.CreateBannerAdApiHandler.2
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onContextException() {
                CreateBannerAdApiHandler.this.callbackContextException();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported() throws JSONException {
                gameAdModel.onAdError(1003, 87, "D", "feature is not supported in app");
                CreateBannerAdApiHandler.this.callbackFeatureNotSupport();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onSuccess(Object obj) {
                CreateBannerAdApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onFailure(int i, int i2, String str, String str2, Throwable th) {
                CreateBannerAdApiHandler createBannerAdApiHandler = CreateBannerAdApiHandler.this;
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put("errCode", Integer.valueOf(i));
                sandboxJsonObject.put("errorCode", Integer.valueOf(i2));
                sandboxJsonObject.put("errorType", str);
                createBannerAdApiHandler.callbackDoFailure(str2, sandboxJsonObject);
            }
        });
    }
}
