package com.bytedance.minigame.merge.cpapi.impl.handler.extra;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCanLaunchAppSyncApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ApiCanLaunchAppHandler extends AbsCanLaunchAppSyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        LaunchExternalAppService launchExternalAppService = (LaunchExternalAppService) getContext().getService(LaunchExternalAppService.class);
        AbsCanLaunchAppSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCanLaunchAppSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.canLaunch(Boolean.valueOf(launchExternalAppService.canLaunchApp()));
        return buildOkResult(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiCanLaunchAppHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
