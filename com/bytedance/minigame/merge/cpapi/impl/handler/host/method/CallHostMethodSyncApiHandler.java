package com.bytedance.minigame.merge.cpapi.impl.handler.host.method;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCallHostMethodSyncApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CallHostMethodSyncApiHandler extends AbsCallHostMethodSyncApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallHostMethodSyncApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCallHostMethodSyncApiHandler
    public ApiCallbackData handleApi(AbsCallHostMethodSyncApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        HostMethodCtxService hostMethodCtxService = (HostMethodCtxService) getContext().getService(HostMethodCtxService.class);
        String str = paramParser.method;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.method");
        if (!hostMethodCtxService.canInvokeHostMethod(str)) {
            return buildPlatformAuthDeny();
        }
        Activity currentActivity = hostMethodCtxService.getCurrentActivity();
        if (currentActivity == null) {
            return buildInternalError("activity is null");
        }
        String str2 = paramParser.method;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.method");
        JSONObject jSONObject = paramParser.extra;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        BdpHostMethodResult bdpHostMethodResultCallHostMethodSync = hostMethodCtxService.callHostMethodSync(currentActivity, str2, jSONObject);
        if (bdpHostMethodResultCallHostMethodSync == null) {
            return buildInternalError("noDataResponse");
        }
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject(bdpHostMethodResultCallHostMethodSync.responseData);
        if (bdpHostMethodResultCallHostMethodSync.status == 0) {
            ApiCallbackData.Builder builderCreateOk = ApiCallbackData.Builder.Companion.createOk(getApiName());
            builderCreateOk.responseData(sandboxJsonObject);
            return builderCreateOk.build();
        }
        ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
        String apiName = getApiName();
        String str3 = bdpHostMethodResultCallHostMethodSync.extraInfo;
        if (str3 == null) {
            str3 = "";
        }
        ApiCallbackData.Builder builderCreateFail = companion.createFail(apiName, str3, 0);
        builderCreateFail.responseData(sandboxJsonObject);
        return builderCreateFail.build();
    }
}
