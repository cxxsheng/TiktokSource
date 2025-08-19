package com.bytedance.minigame.merge.cpapi.impl.handler.storage;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.GetStorageInfoResult;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetStorageInfoApiHandler;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class ApiGetStorageInfoHandler extends AbsGetStorageInfoApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        return buildOkResult(createResponse(((StorageService) getContext().getService(StorageService.class)).getStorageInfo(StorageService.StorageType.Developer)));
    }

    private final SandboxJsonObject createResponse(GetStorageInfoResult getStorageInfoResult) {
        long j = getStorageInfoResult.currentSize;
        long j2 = getStorageInfoResult.limitSize;
        List<String> list = getStorageInfoResult.keys;
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        AbsGetStorageInfoApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetStorageInfoApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.currentSize(Long.valueOf(j));
        callbackParamBuilderCreate.limitSize(Long.valueOf(j2));
        callbackParamBuilderCreate.keys(jSONArray);
        SandboxJsonObject sandboxJsonObjectBuild = callbackParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(sandboxJsonObjectBuild, "create().currentSize(cur…).keys(jsonArray).build()");
        return sandboxJsonObjectBuild;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiGetStorageInfoHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
