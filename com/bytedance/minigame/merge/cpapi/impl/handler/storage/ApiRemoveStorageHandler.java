package com.bytedance.minigame.merge.cpapi.impl.handler.storage;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRemoveStorageApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ApiRemoveStorageHandler extends AbsRemoveStorageApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiRemoveStorageHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRemoveStorageApiHandler
    public ApiCallbackData handleApi(AbsRemoveStorageApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        StorageService storageService = (StorageService) getContext().getService(StorageService.class);
        String str = paramParser.key;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.key");
        if (storageService.removeStorage(str, StorageService.StorageType.Developer).isSuccess()) {
            return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
        }
        ApiCallbackData apiCallbackDataBuildRemoveFail = buildRemoveFail(paramParser.key);
        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildRemoveFail, "buildRemoveFail(paramParser.key)");
        return apiCallbackDataBuildRemoveFail;
    }
}
