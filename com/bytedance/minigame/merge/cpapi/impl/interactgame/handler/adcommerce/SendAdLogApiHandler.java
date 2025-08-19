package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.adcommerce;

import com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsSendAdLogApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SendAdLogApiHandler extends AbsSendAdLogApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendAdLogApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsSendAdLogApiHandler
    public void handleApi(AbsSendAdLogApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (((AdSiteService) getContext().getService(AdSiteService.class)).sendAdLog(apiInvokeInfo.getJsonParams().toJson())) {
            callbackOk();
        } else {
            callbackFeatureNotSupport();
        }
    }
}
