package com.bytedance.minigame.merge.cpapi.impl.handler.storage;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.GetStorageResult;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetStorageApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ApiGetStorageHandler extends AbsGetStorageApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiGetStorageHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetStorageApiHandler
    public ApiCallbackData handleApi(AbsGetStorageApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        StorageService storageService = (StorageService) getContext().getService(StorageService.class);
        String str = paramParser.key;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.key");
        GetStorageResult storage = storageService.getStorage(str, StorageService.StorageType.Developer);
        if (storage.isSuccess()) {
            AbsGetStorageApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetStorageApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.data(storage.data);
            callbackParamBuilderCreate.dataType(storage.dataType);
            return buildOkResult(callbackParamBuilderCreate.build());
        }
        String str2 = paramParser.key;
        AbsGetStorageApiHandler.CallbackParamBuilder callbackParamBuilderCreate2 = AbsGetStorageApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate2.data(storage.data);
        callbackParamBuilderCreate2.dataType(storage.dataType);
        ApiCallbackData apiCallbackDataBuildDataNotFound = buildDataNotFound(str2, callbackParamBuilderCreate2.build());
        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildDataNotFound, "{\n                buildD…e).build())\n            }");
        return apiCallbackDataBuildDataNotFound;
    }
}
