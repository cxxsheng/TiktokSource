package com.bytedance.minigame.merge.cpapi.impl.handler.lifecycle;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOnBeforeCloseReturnSyncApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OnBeforeCloseReturnSyncApiHandler extends AbsOnBeforeCloseReturnSyncApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnBeforeCloseReturnSyncApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOnBeforeCloseReturnSyncApiHandler
    public ApiCallbackData handleApi(AbsOnBeforeCloseReturnSyncApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        MiniProgramAppService miniProgramAppService = (MiniProgramAppService) getContext().getService(MiniProgramAppService.class);
        Boolean bool = paramParser.isClosed;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.isClosed");
        miniProgramAppService.onBeforeExitReturn(bool.booleanValue());
        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
    }
}
