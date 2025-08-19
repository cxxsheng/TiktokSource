package com.bytedance.minigame.merge.cpapi.impl.handler.net;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.request.contextservice.CpDownloadService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateDownloadTaskApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OperateDownloadTaskApiHandler extends AbsOperateDownloadTaskApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateDownloadTaskApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateDownloadTaskApiHandler
    public void handleApi(AbsOperateDownloadTaskApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        CpDownloadService cpDownloadService = (CpDownloadService) getContext().getService(CpDownloadService.class);
        Integer num = paramParser.downloadTaskId;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.downloadTaskId");
        int iIntValue = num.intValue();
        String str = paramParser.operationType;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.operationType");
        cpDownloadService.operateTask(iIntValue, str);
        callbackOk();
    }
}
