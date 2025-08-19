package com.bytedance.minigame.merge.cpapi.impl.handler.lifecycle;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetHostLaunchQueryApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiGetHostLaunchQueryHandler extends AbsGetHostLaunchQueryApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String bdpLaunchQuery = ((SandboxAppService) getContext().getService(SandboxAppService.class)).getBdpLaunchQuery();
        AbsGetHostLaunchQueryApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetHostLaunchQueryApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.launchQuery(bdpLaunchQuery);
        return buildOkResult(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiGetHostLaunchQueryHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
