package com.bytedance.minigame.merge.cpapi.impl.handler.ad;

import X.C474960Id9;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnVideoAdStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateVideoAdApiHandler;
import com.minigame.merge.miniapp.ad.manager.VideoInspireManager;
import com.minigame.merge.miniapp.util.SecurityMgAdCheatCheck;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class CreateVideoAdApiHandler extends AbsCreateVideoAdApiHandler {
    public CreateVideoAdApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateVideoAdApiHandler
    public void handleApi(AbsCreateVideoAdApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        C474960Id9 c474960Id9 = SecurityMgAdCheatCheck.LIZ;
        BdpAppContext bdpContext = getContext();
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        boolean z = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("「小游戏广告反作弊」createVideoEnable = ");
        Lazy lazy = SecurityMgAdCheatCheck.LIZJ;
        sb.append(((Boolean) lazy.getValue()).booleanValue());
        BdpLogger.i("SecurityMgAdCheatCheck", StringBuilderCache.release(sb));
        if (((Boolean) lazy.getValue()).booleanValue()) {
            SecurityMgAdCheatCheck.LIZIZ(bdpContext, 1);
        }
        final GameAdModel gameAdModel = new GameAdModel(apiInvokeInfo.getJsonParams().toString());
        Map<String, Boolean> map = VideoInspireManager.LJIIIZ.LIZ().LJIIIIZZ;
        String str = gameAdModel.adUnitId;
        if (!gameAdModel.multiMode && gameAdModel.shareInspire) {
            z = false;
        }
        ((ConcurrentHashMap) map).put(str, Boolean.valueOf(z));
        gameAdModel.setOnAdStateChangeListener(new OnAdStateChangeListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ad.CreateVideoAdApiHandler.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener
            public void onAdStateChange(String str2, String str3, JSONObject jSONObject) {
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                IApiRuntimeBase currentApiRuntime = CreateVideoAdApiHandler.this.getCurrentApiRuntime();
                OnVideoAdStateChangeApiInvokeParamBuilder onVideoAdStateChangeApiInvokeParamBuilderCreate = OnVideoAdStateChangeApiInvokeParamBuilder.create();
                onVideoAdStateChangeApiInvokeParamBuilderCreate.adUnitId(str2);
                onVideoAdStateChangeApiInvokeParamBuilderCreate.state(str3);
                onVideoAdStateChangeApiInvokeParamBuilderCreate.data(jSONObject);
                apiRuntime.handleApiInvoke(ApiInvokeInfo.Builder.create(currentApiRuntime, "onVideoAdStateChange", onVideoAdStateChangeApiInvokeParamBuilderCreate.build()).build());
            }
        });
        ((AdApiService) getContext().getService(AdApiService.class)).createVideoAd(gameAdModel, new AdCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ad.CreateVideoAdApiHandler.2
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onContextException() {
                CreateVideoAdApiHandler.this.callbackContextException();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported() throws JSONException {
                gameAdModel.onAdError(1003, 87, "D", "feature is not supported in app");
                CreateVideoAdApiHandler.this.callbackFeatureNotSupport();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onSuccess(Object obj) {
                CreateVideoAdApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onFailure(int i, int i2, String str2, String str3, Throwable th) {
                CreateVideoAdApiHandler createVideoAdApiHandler = CreateVideoAdApiHandler.this;
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put("errCode", Integer.valueOf(i));
                sandboxJsonObject.put("errorCode", Integer.valueOf(i2));
                sandboxJsonObject.put("errorType", str2);
                createVideoAdApiHandler.callbackDoFailure(str3, sandboxJsonObject);
            }
        });
    }
}
