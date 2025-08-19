package com.bytedance.minigame.merge.cpapi.impl.handler.innerability;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShowErrorPageApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ShowErrorPageApiHandler extends AbsShowErrorPageApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowErrorPageApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShowErrorPageApiHandler
    public void handleApi(AbsShowErrorPageApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        InnerService innerService = (InnerService) getContext().getService(InnerService.class);
        String str = paramParser.type;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.type");
        Boolean bool = paramParser.closeApp;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.closeApp");
        innerService.showErrorPage(str, bool.booleanValue(), false);
        callbackOk();
    }
}
