package com.bytedance.minigame.merge.cpapi.impl.handler.info;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.render.RenderService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetRenderEnvSyncApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetRenderEnvSyncApiHandler extends AbsGetRenderEnvSyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        RenderService renderService = (RenderService) getContext().getService(RenderService.class);
        AbsGetRenderEnvSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetRenderEnvSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.useWebVideo(Boolean.valueOf(renderService.useWebVideo()));
        callbackParamBuilderCreate.useWebLivePlayer(Boolean.valueOf(renderService.useWebLivePlayer()));
        callbackParamBuilderCreate.useTTWebviewRender(Boolean.valueOf(renderService.isRenderInBrowser()));
        if (renderService.useTextureViewCanvas() && renderService.isRenderInBrowser()) {
            z = true;
        } else {
            z = false;
        }
        callbackParamBuilderCreate.enableCanvasRenderInBrowser(Boolean.valueOf(z));
        return buildOkResult(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRenderEnvSyncApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
