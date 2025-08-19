package com.bytedance.minigame.merge.cpapi.impl.handler.ad;

import X.C474960Id9;
import android.text.TextUtils;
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
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateVideoAdApiHandler;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import com.minigame.merge.miniapp.util.SecurityMgAdCheatCheck;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class OperateVideoAdApiHandler extends AbsOperateVideoAdApiHandler {
    public int mShowVideoAdCount;

    public int getShowVideoAdCount() {
        return this.mShowVideoAdCount;
    }

    public void updateVideoShowCount(GameAdModel gameAdModel) {
        if (TextUtils.equals(gameAdModel.type, "show")) {
            ((AdContextService) getContext().getService(AdContextService.class)).increaseShowVideoAdCount();
        }
    }

    public OperateVideoAdApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateVideoAdApiHandler
    public void handleApi(AbsOperateVideoAdApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        final GameAdModel gameAdModel = new GameAdModel(apiInvokeInfo.getJsonParams().toString());
        if (TextUtils.equals(gameAdModel.type, "show")) {
            C474960Id9 c474960Id9 = SecurityMgAdCheatCheck.LIZ;
            BdpAppContext bdpContext = getContext();
            Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("「小游戏广告反作弊」operateVideoEnable = ");
            Lazy lazy = SecurityMgAdCheatCheck.LIZLLL;
            sb.append(((Boolean) lazy.getValue()).booleanValue());
            BdpLogger.i("SecurityMgAdCheatCheck", StringBuilderCache.release(sb));
            if (((Boolean) lazy.getValue()).booleanValue()) {
                SecurityMgAdCheatCheck.LIZIZ(bdpContext, 2);
            }
        }
        gameAdModel.setOnAdStateChangeListener(new OnAdStateChangeListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateVideoAdApiHandler.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener
            public void onAdStateChange(String str, String str2, JSONObject jSONObject) {
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                IApiRuntimeBase currentApiRuntime = OperateVideoAdApiHandler.this.getCurrentApiRuntime();
                OnVideoAdStateChangeApiInvokeParamBuilder onVideoAdStateChangeApiInvokeParamBuilderCreate = OnVideoAdStateChangeApiInvokeParamBuilder.create();
                onVideoAdStateChangeApiInvokeParamBuilderCreate.adUnitId(str);
                onVideoAdStateChangeApiInvokeParamBuilderCreate.state(str2);
                onVideoAdStateChangeApiInvokeParamBuilderCreate.data(jSONObject);
                apiRuntime.handleApiInvoke(ApiInvokeInfo.Builder.create(currentApiRuntime, "onVideoAdStateChange", onVideoAdStateChangeApiInvokeParamBuilderCreate.build()).build());
            }
        });
        ((AdApiService) getContext().getService(AdApiService.class)).operateVideoAd(gameAdModel, new AdCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateVideoAdApiHandler.2
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onContextException() {
                OperateVideoAdApiHandler.this.callbackContextException();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported() throws JSONException {
                gameAdModel.onAdError(1003, 87, "D", "feature is not supported in app");
                OperateVideoAdApiHandler.this.callbackFeatureNotSupport();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onSuccess(Object obj) {
                OperateVideoAdApiHandler.this.callbackOk();
                OperateVideoAdApiHandler.this.updateVideoShowCount(gameAdModel);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public void onFailure(int i, int i2, String str, String str2, Throwable th) {
                OperateVideoAdApiHandler operateVideoAdApiHandler = OperateVideoAdApiHandler.this;
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put("errCode", Integer.valueOf(i));
                sandboxJsonObject.put("errorCode", Integer.valueOf(i2));
                sandboxJsonObject.put("errorType", str);
                operateVideoAdApiHandler.callbackDoFailure(str2, sandboxJsonObject);
            }
        });
    }
}
