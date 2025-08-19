package com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability;

import X.AbstractC473390Iac;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetCjPayInfoSyncHandler extends AbstractC473390Iac {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        return buildOkResult(new SandboxJsonObject(((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).getCjPaiInfo(getContext().getApplicationContext())));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCjPayInfoSyncHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
