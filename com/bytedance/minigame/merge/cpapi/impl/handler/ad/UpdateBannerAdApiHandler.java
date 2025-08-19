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
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsUpdateBannerAdApiHandler;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class UpdateBannerAdApiHandler extends AbsUpdateBannerAdApiHandler {
    public UpdateBannerAdApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsUpdateBannerAdApiHandler
    public void handleApi(AbsUpdateBannerAdApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        final GameAdModel gameAdModel = new GameAdModel(apiInvokeInfo.getJsonParams().toString());
        gameAdModel.setOnAdStateChangeListener(new OnAdStateChangeListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ad.UpdateBannerAdApiHandler.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener
            public void onAdStateChange(String str, String str2, JSONObject jSONObject) {
                if ("initiative_close".equals(str2)) {
                    BannerAdShowFrequencyController.Companion.initiativeCloseAd();
                    str2 = "close";
                }
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                IApiRuntimeBase currentApiRuntime = UpdateBannerAdApiHandler.this.getCurrentApiRuntime();
                OnBannerAdStateChangeApiInvokeParamBuilder onBannerAdStateChangeApiInvokeParamBuilderCreate = OnBannerAdStateChangeApiInvokeParamBuilder.create();
                onBannerAdStateChangeApiInvokeParamBuilderCreate.adUnitId(str);
                onBannerAdStateChangeApiInvokeParamBuilderCreate.state(str2);
                onBannerAdStateChangeApiInvokeParamBuilderCreate.data(jSONObject);
                apiRuntime.handleApiInvoke(ApiInvokeInfo.Builder.create(currentApiRuntime, "onBannerAdStateChange", onBannerAdStateChangeApiInvokeParamBuilderCreate.build()).build());
            }
        });
        ((AdApiService) getContext().getService(AdApiService.class)).updateBannerAd(gameAdModel, new AdCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ad.UpdateBannerAdApiHandler.2
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onContextException() {
                UpdateBannerAdApiHandler.this.callbackContextException();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported() throws JSONException {
                gameAdModel.onAdError(1003, 87, "D", "feature is not supported in app");
                UpdateBannerAdApiHandler.this.callbackFeatureNotSupport();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onSuccess(Object obj) {
                UpdateBannerAdApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onFailure(int i, int i2, String str, String str2, Throwable th) {
                UpdateBannerAdApiHandler updateBannerAdApiHandler = UpdateBannerAdApiHandler.this;
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put("errCode", Integer.valueOf(i));
                sandboxJsonObject.put("errorCode", Integer.valueOf(i2));
                sandboxJsonObject.put("errorType", str);
                updateBannerAdApiHandler.callbackDoFailure(str2, sandboxJsonObject);
            }
        });
    }
}
