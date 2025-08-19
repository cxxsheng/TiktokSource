package com.bytedance.minigame.merge.cpapi.impl.handler.ad;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnBannerAdStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateBannerAdApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class OperateBannerAdApiHandler extends AbsOperateBannerAdApiHandler {
    public OperateBannerAdApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateBannerAdApiHandler
    public ApiCallbackData handleApi(AbsOperateBannerAdApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        final GameAdModel gameAdModel = new GameAdModel(apiInvokeInfo.getJsonParams().toString());
        gameAdModel.setOnAdStateChangeListener(new OnAdStateChangeListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateBannerAdApiHandler.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener
            public void onAdStateChange(String str, String str2, JSONObject jSONObject) {
                if ("initiative_close".equals(str2)) {
                    BannerAdShowFrequencyController.Companion.initiativeCloseAd();
                    str2 = "close";
                }
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                IApiRuntimeBase currentApiRuntime = OperateBannerAdApiHandler.this.getCurrentApiRuntime();
                OnBannerAdStateChangeApiInvokeParamBuilder onBannerAdStateChangeApiInvokeParamBuilderCreate = OnBannerAdStateChangeApiInvokeParamBuilder.create();
                onBannerAdStateChangeApiInvokeParamBuilderCreate.adUnitId(str);
                onBannerAdStateChangeApiInvokeParamBuilderCreate.state(str2);
                onBannerAdStateChangeApiInvokeParamBuilderCreate.data(jSONObject);
                apiRuntime.handleApiInvoke(ApiInvokeInfo.Builder.create(currentApiRuntime, "onBannerAdStateChange", onBannerAdStateChangeApiInvokeParamBuilderCreate.build()).build());
            }
        });
        AdApiService adApiService = (AdApiService) getContext().getService(AdApiService.class);
        final ApiCallbackData[] apiCallbackDataArr = new ApiCallbackData[1];
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        adApiService.operateBannerAd(gameAdModel, new AdCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateBannerAdApiHandler.2
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onContextException() {
                apiCallbackDataArr[0] = OperateBannerAdApiHandler.this.buildContextException();
                countDownLatch.countDown();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported() throws JSONException {
                gameAdModel.onAdError(1003, 87, "D", "feature is not supported in app");
                apiCallbackDataArr[0] = OperateBannerAdApiHandler.this.buildFeatureNotSupport();
                countDownLatch.countDown();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onSuccess(Object obj) {
                apiCallbackDataArr[0] = OperateBannerAdApiHandler.this.buildOkResult(null);
                countDownLatch.countDown();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onFailure(int i, int i2, String str, String str2, Throwable th) {
                ApiCallbackData[] apiCallbackDataArr2 = apiCallbackDataArr;
                OperateBannerAdApiHandler operateBannerAdApiHandler = OperateBannerAdApiHandler.this;
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put("errCode", Integer.valueOf(i));
                sandboxJsonObject.put("errorCode", Integer.valueOf(i2));
                sandboxJsonObject.put("errorType", str);
                apiCallbackDataArr2[0] = operateBannerAdApiHandler.buildDoFailure(str2, sandboxJsonObject);
                countDownLatch.countDown();
            }
        });
        try {
            if (!countDownLatch.await(30L, TimeUnit.SECONDS)) {
                apiCallbackDataArr[0] = buildAwaitTimeout();
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ad.ope138", "hapi", "java/lang/InterruptedException", ProfileManager.VERSION);
            apiCallbackDataArr[0] = buildNativeException(e);
        }
        return apiCallbackDataArr[0];
    }
}
