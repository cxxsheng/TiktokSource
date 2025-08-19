package com.bytedance.minigame.merge.cpapi.impl.handler.host.method;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodResponseListener;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCallHostMethodApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CallHostMethodApiHandler extends AbsCallHostMethodApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallHostMethodApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCallHostMethodApiHandler
    public void handleApi(AbsCallHostMethodApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        boolean zEquals = TextUtils.equals(getApiName(), "callInnerHostMethod");
        HostMethodCtxService hostMethodCtxService = (HostMethodCtxService) getContext().getService(HostMethodCtxService.class);
        if (!zEquals) {
            String str = paramParser.method;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.method");
            if (!hostMethodCtxService.canInvokeHostMethod(str)) {
                callbackPlatformAuthDeny();
                return;
            }
        }
        Activity currentActivity = hostMethodCtxService.getCurrentActivity();
        if (currentActivity == null) {
            callbackInternalError("activity is null");
            return;
        }
        String str2 = paramParser.method;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.method");
        JSONObject jSONObject = paramParser.extra;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        hostMethodCtxService.callHostMethodAsync(currentActivity, str2, jSONObject, new HostMethodResponseListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.host.method.CallHostMethodApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodResponseListener
            public void onResponse(BdpHostMethodResult bdpHostMethodResult) {
                ApiCallbackData apiCallbackDataBuild;
                if (bdpHostMethodResult == null) {
                    CallHostMethodApiHandler.this.callbackInternalError("noDataResponse");
                    return;
                }
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject(bdpHostMethodResult.responseData);
                if (bdpHostMethodResult.status == 0) {
                    ApiCallbackData.Builder builderCreateOk = ApiCallbackData.Builder.Companion.createOk(CallHostMethodApiHandler.this.getApiName());
                    builderCreateOk.responseData(sandboxJsonObject);
                    apiCallbackDataBuild = builderCreateOk.build();
                } else {
                    ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
                    String apiName = CallHostMethodApiHandler.this.getApiName();
                    String str3 = bdpHostMethodResult.extraInfo;
                    if (str3 == null) {
                        str3 = "";
                    }
                    ApiCallbackData.Builder builderCreateFail = companion.createFail(apiName, str3, 0);
                    builderCreateFail.responseData(sandboxJsonObject);
                    apiCallbackDataBuild = builderCreateFail.build();
                }
                CallHostMethodApiHandler.this.callbackData(apiCallbackDataBuild);
            }
        });
    }
}
