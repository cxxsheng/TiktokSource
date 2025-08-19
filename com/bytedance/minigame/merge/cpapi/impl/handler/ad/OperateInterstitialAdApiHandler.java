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
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnInterstitialAdStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateInterstitialAdApiHandler;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class OperateInterstitialAdApiHandler extends AbsOperateInterstitialAdApiHandler {
    public OperateInterstitialAdApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateInterstitialAdApiHandler
    public void handleApi(AbsOperateInterstitialAdApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        final GameAdModel gameAdModel = new GameAdModel(apiInvokeInfo.getJsonParams().toString());
        gameAdModel.setOnAdStateChangeListener(new OnAdStateChangeListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateInterstitialAdApiHandler.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener
            public void onAdStateChange(String str, String str2, JSONObject jSONObject) {
                if ("initiative_close".equals(str2)) {
                    InterstitialAdShowFrequencyController.Companion.initiativeCloseAd();
                    str2 = "close";
                }
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                IApiRuntimeBase currentApiRuntime = OperateInterstitialAdApiHandler.this.getCurrentApiRuntime();
                OnInterstitialAdStateChangeApiInvokeParamBuilder onInterstitialAdStateChangeApiInvokeParamBuilderCreate = OnInterstitialAdStateChangeApiInvokeParamBuilder.create();
                onInterstitialAdStateChangeApiInvokeParamBuilderCreate.adUnitId(str);
                onInterstitialAdStateChangeApiInvokeParamBuilderCreate.state(str2);
                onInterstitialAdStateChangeApiInvokeParamBuilderCreate.data(jSONObject);
                apiRuntime.handleApiInvoke(ApiInvokeInfo.Builder.create(currentApiRuntime, "onInterstitialAdStateChange", onInterstitialAdStateChangeApiInvokeParamBuilderCreate.build()).build());
            }
        });
        ((AdApiService) getContext().getService(AdApiService.class)).operateInterstitialAd(gameAdModel, new AdCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateInterstitialAdApiHandler.2
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onContextException() {
                OperateInterstitialAdApiHandler.this.callbackContextException();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported() throws JSONException {
                gameAdModel.onAdError(1003, 87, "D", "feature is not supported in app");
                OperateInterstitialAdApiHandler.this.callbackFeatureNotSupport();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onSuccess(Object obj) {
                OperateInterstitialAdApiHandler.this.callbackOk();
                if (gameAdModel.type.equals("show")) {
                    ((AdContextService) OperateInterstitialAdApiHandler.this.getContext().getService(AdContextService.class)).onInterstitialAdShow();
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onFailure(int i, int i2, String str, String str2, Throwable th) {
                OperateInterstitialAdApiHandler operateInterstitialAdApiHandler = OperateInterstitialAdApiHandler.this;
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put("errCode", Integer.valueOf(i));
                sandboxJsonObject.put("errorCode", Integer.valueOf(i2));
                sandboxJsonObject.put("errorType", str);
                operateInterstitialAdApiHandler.callbackDoFailure(str2, sandboxJsonObject);
            }
        });
    }
}
