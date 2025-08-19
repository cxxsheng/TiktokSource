package com.bytedance.minigame.merge.cpapi.impl.handler.storage;

import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.BaseStorageResult;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.GetStorageInfoResult;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.GetStorageResult;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateInternalStorageSyncApiHandler;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class ApiOptInternalStorageSyncHandler extends AbsOperateInternalStorageSyncApiHandler {
    private final ApiCallbackData handleClear() {
        if (((StorageService) getContext().getService(StorageService.class)).clearStorage(StorageService.StorageType.InnerApp).isSuccess()) {
            return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
        }
        ApiCallbackData apiCallbackDataBuildClearFail = buildClearFail();
        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildClearFail, "buildClearFail()");
        return apiCallbackDataBuildClearFail;
    }

    private final ApiCallbackData handleGetInfo() {
        GetStorageInfoResult storageInfo = ((StorageService) getContext().getService(StorageService.class)).getStorageInfo(StorageService.StorageType.InnerApp);
        long j = storageInfo.currentSize;
        long j2 = storageInfo.limitSize;
        List<String> list = storageInfo.keys;
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        AbsOperateInternalStorageSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsOperateInternalStorageSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.currentSize(Long.valueOf(j));
        callbackParamBuilderCreate.limitSize(Long.valueOf(j2));
        callbackParamBuilderCreate.keys(jSONArray);
        return buildOkResult(callbackParamBuilderCreate.build());
    }

    private final ApiCallbackData filterParamKey(String str) {
        if (str == null) {
            return AbsApiHandler.Companion.buildParamsIsRequired(getApiName(), "key");
        }
        if (Intrinsics.areEqual(str, "")) {
            return AbsApiHandler.Companion.buildParamInvalid(getApiName(), "key");
        }
        return null;
    }

    private final ApiCallbackData handleRemove(String str) {
        if (((StorageService) getContext().getService(StorageService.class)).removeStorage(str, StorageService.StorageType.InnerApp).isSuccess()) {
            return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
        }
        ApiCallbackData apiCallbackDataBuildRemoveFail = buildRemoveFail(str);
        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildRemoveFail, "buildRemoveFail(key)");
        return apiCallbackDataBuildRemoveFail;
    }

    private final ApiCallbackData handleGet(String str) {
        GetStorageResult storage = ((StorageService) getContext().getService(StorageService.class)).getStorage(str, StorageService.StorageType.InnerApp);
        if (storage.isSuccess()) {
            AbsOperateInternalStorageSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsOperateInternalStorageSyncApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.data(storage.data);
            callbackParamBuilderCreate.dataType(storage.dataType);
            return buildOkResult(callbackParamBuilderCreate.build());
        }
        AbsOperateInternalStorageSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate2 = AbsOperateInternalStorageSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate2.data(storage.data);
        callbackParamBuilderCreate2.dataType(storage.dataType);
        ApiCallbackData apiCallbackDataBuildDataNotFound = buildDataNotFound(str, callbackParamBuilderCreate2.build());
        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildDataNotFound, "{\n            buildDataN…aType).build())\n        }");
        return apiCallbackDataBuildDataNotFound;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiOptInternalStorageSyncHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateInternalStorageSyncApiHandler
    public ApiCallbackData handleApi(AbsOperateInternalStorageSyncApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.type;
        switch (str.hashCode()) {
            case -934610812:
                if (str.equals("remove")) {
                    ApiCallbackData apiCallbackDataFilterParamKey = filterParamKey(paramParser.key);
                    if (apiCallbackDataFilterParamKey == null) {
                        String str2 = paramParser.key;
                        Intrinsics.checkNotNull(str2);
                        return handleRemove(str2);
                    }
                    return apiCallbackDataFilterParamKey;
                }
                break;
            case -75444956:
                if (str.equals("getInfo")) {
                    return handleGetInfo();
                }
                break;
            case 102230:
                if (str.equals(FetchV3Method.METHOD_GET)) {
                    String str3 = paramParser.key;
                    ApiCallbackData apiCallbackDataFilterParamKey2 = filterParamKey(str3);
                    if (apiCallbackDataFilterParamKey2 == null) {
                        Intrinsics.checkNotNull(str3);
                        return handleGet(str3);
                    }
                    return apiCallbackDataFilterParamKey2;
                }
                break;
            case 113762:
                if (str.equals("set")) {
                    ApiCallbackData apiCallbackDataFilterParamKey3 = filterParamKey(paramParser.key);
                    if (apiCallbackDataFilterParamKey3 == null) {
                        String str4 = paramParser.key;
                        Intrinsics.checkNotNull(str4);
                        String str5 = paramParser.data;
                        Intrinsics.checkNotNull(str5);
                        String str6 = paramParser.dataType;
                        Intrinsics.checkNotNull(str6);
                        return handleSet(str4, str5, str6);
                    }
                    return apiCallbackDataFilterParamKey3;
                }
                break;
            case 94746189:
                if (str.equals("clear")) {
                    return handleClear();
                }
                break;
        }
        throw new RuntimeException("unexpected operate type");
    }

    private final ApiCallbackData handleSet(String str, String str2, String str3) {
        ApiCallbackData apiCallbackDataBuildExceedItemLimit;
        BaseStorageResult storage = ((StorageService) getContext().getService(StorageService.class)).setStorage(str, str2, str3, StorageService.StorageType.InnerApp);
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
            apiCallbackDataBuildExceedItemLimit = buildExceedItemLimit(storage.getExtraInfo());
        }
        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildExceedItemLimit, "{\n                when (…          }\n            }");
        return apiCallbackDataBuildExceedItemLimit;
    }
}
