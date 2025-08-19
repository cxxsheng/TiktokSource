package com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.info;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsGetSystemInfoSyncApiHandler;
import com.minigame.merge.miniapp.business.system.SystemInfoService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GetSystemInfoTwinApiHandler extends AbsGetSystemInfoSyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        return buildOkResult(((SystemInfoService) getContext().getService(SystemInfoService.class)).getSystemInfo());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetSystemInfoTwinApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
