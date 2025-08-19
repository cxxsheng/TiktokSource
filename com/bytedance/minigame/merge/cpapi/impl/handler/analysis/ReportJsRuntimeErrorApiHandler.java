package com.bytedance.minigame.merge.cpapi.impl.handler.analysis;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportJsRuntimeErrorApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ReportJsRuntimeErrorApiHandler extends AbsReportJsRuntimeErrorApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportJsRuntimeErrorApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportJsRuntimeErrorApiHandler
    public void handleApi(AbsReportJsRuntimeErrorApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        InnerService innerService = (InnerService) getContext().getService(InnerService.class);
        String str = paramParser.message;
        String str2 = paramParser.stack;
        String str3 = paramParser.errorType;
        String str4 = paramParser.extend;
        Integer num = paramParser.source;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.source");
        innerService.reportJsRuntimeError(new InnerService.JsRuntimeError(str, str2, str3, str4, num.intValue(), apiInvokeInfo.getJsonParams().toJson()));
        callbackOk();
    }
}
