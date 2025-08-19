package com.bytedance.minigame.merge.cpapi.impl.handler.storage;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.BaseStorageResult;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetStorageApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ApiSetStorageHandler extends AbsSetStorageApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiSetStorageHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetStorageApiHandler
    public ApiCallbackData handleApi(AbsSetStorageApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData apiCallbackDataBuildExceedItemLimit;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        StorageService storageService = (StorageService) getContext().getService(StorageService.class);
        String str = paramParser.key;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.key");
        String str2 = paramParser.data;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.data");
        String str3 = paramParser.dataType;
        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.dataType");
        BaseStorageResult storage = storageService.setStorage(str, str2, str3, StorageService.StorageType.Developer);
        if (storage.isSuccess()) {
            return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
        }
        int errorType = storage.getErrorType();
        if (errorType != 2) {
            if (errorType != 3) {
                apiCallbackDataBuildExceedItemLimit = buildSetStorageFail();
            } else {
                String extraInfo = storage.getExtraInfo();
                if (extraInfo == null) {
                    extraInfo = "";
                }
                apiCallbackDataBuildExceedItemLimit = buildExceedWholeLimit(extraInfo);
            }
        } else {
            apiCallbackDataBuildExceedItemLimit = buildExceedItemLimit();
        }
        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildExceedItemLimit, "{\n                when (…          }\n            }");
        return apiCallbackDataBuildExceedItemLimit;
    }
}
