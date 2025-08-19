package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetScreenBrightnessApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GetScreenBrightnessApiHandler extends AbsGetScreenBrightnessApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Float screenBrightness = ((DeviceService) getContext().getService(DeviceService.class)).getScreenBrightness();
        if (screenBrightness != null) {
            float fFloatValue = screenBrightness.floatValue();
            AbsGetScreenBrightnessApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetScreenBrightnessApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.value(Float.valueOf(fFloatValue));
            ApiCallbackData apiCallbackDataBuildOkResult = buildOkResult(callbackParamBuilderCreate.build());
            if (apiCallbackDataBuildOkResult != null) {
                return apiCallbackDataBuildOkResult;
            }
        }
        return buildInternalError("Failed to get screen brightness.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetScreenBrightnessApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
