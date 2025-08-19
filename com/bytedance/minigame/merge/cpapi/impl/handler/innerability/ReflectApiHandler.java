package com.bytedance.minigame.merge.cpapi.impl.handler.innerability;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReflectApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.reflect.ReflectHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ReflectApiHandler extends AbsReflectApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        JSONObject json = apiInvokeInfo.getJsonParams().toJson();
        BdpDevToolService.ReflectResult reflectResultReflect = ReflectHelper.INSTANCE.reflect(json, json.optInt("cacheScene"), json.optInt("reflectProcess"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reflectModel=");
        sb.append(json);
        sb.append("\nreflect result=");
        sb.append(reflectResultReflect);
        BdpLogger.i("AbsReflectApiHandler", StringBuilderCache.release(sb));
        if (reflectResultReflect.getCode() == 0) {
            AbsReflectApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsReflectApiHandler.CallbackParamBuilder.Companion.create();
            callbackParamBuilderCreate.result(reflectResultReflect.getMessage());
            return buildOkResult(callbackParamBuilderCreate.build());
        }
        return ApiCallbackData.Builder.Companion.createFail(getApiName(), reflectResultReflect.getMessage(), reflectResultReflect.getCode()).build();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
