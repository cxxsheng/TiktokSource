package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.adcommerce;

import com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsSendLogV3ApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class SendLogV3ApiHandler extends AbsSendLogV3ApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendLogV3ApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsSendLogV3ApiHandler
    public void handleApi(AbsSendLogV3ApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AdSiteService adSiteService = (AdSiteService) getContext().getService(AdSiteService.class);
        String str = paramParser.eventName;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.eventName");
        if (adSiteService.sendLogV3(str, paramParser.params)) {
            callbackOk();
        } else {
            callbackFeatureNotSupport();
        }
    }
}
