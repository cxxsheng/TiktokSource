package com.bytedance.minigame.merge.cpapi.impl.handler.storage;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsClearStorageApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ApiClearStorageHandler extends AbsClearStorageApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (((StorageService) getContext().getService(StorageService.class)).clearStorage(StorageService.StorageType.Developer).isSuccess()) {
            return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
        }
        ApiCallbackData apiCallbackDataBuildClearFail = buildClearFail();
        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildClearFail, "buildClearFail()");
        return apiCallbackDataBuildClearFail;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiClearStorageHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
