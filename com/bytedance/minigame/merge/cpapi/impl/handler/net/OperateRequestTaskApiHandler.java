package com.bytedance.minigame.merge.cpapi.impl.handler.net;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.request.contextservice.CpRequestService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateRequestTaskApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OperateRequestTaskApiHandler extends AbsOperateRequestTaskApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateRequestTaskApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateRequestTaskApiHandler
    public void handleApi(AbsOperateRequestTaskApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        CpRequestService cpRequestService = (CpRequestService) getContext().getService(CpRequestService.class);
        Integer num = paramParser.requestTaskId;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.requestTaskId");
        int iIntValue = num.intValue();
        String str = paramParser.operationType;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.operationType");
        cpRequestService.operateRequest(iIntValue, str);
        callbackOk();
    }
}
