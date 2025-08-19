package com.bytedance.minigame.merge.cpapi.impl.handler.info;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.performance.MiniProgramPerformanceService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetPerformanceTimingSyncApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class GetPerformanceTimingSyncApiHandler extends AbsGetPerformanceTimingSyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AbsGetPerformanceTimingSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetPerformanceTimingSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.timings(((MiniProgramPerformanceService) getContext().getService(MiniProgramPerformanceService.class)).getPerformanceTimingArray());
        return buildOkResult(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetPerformanceTimingSyncApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
