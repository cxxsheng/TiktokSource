package com.bytedance.minigame.merge.cpapi.impl.handler.net;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateUploadTaskApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OperateUploadTaskApiHandler extends AbsOperateUploadTaskApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateUploadTaskApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateUploadTaskApiHandler
    public void handleApi(AbsOperateUploadTaskApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        CpUploadService cpUploadService = (CpUploadService) getContext().getService(CpUploadService.class);
        Integer num = paramParser.uploadTaskId;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.uploadTaskId");
        int iIntValue = num.intValue();
        String str = paramParser.operationType;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.operationType");
        cpUploadService.operateTask(iIntValue, str);
        callbackOk();
    }
}
