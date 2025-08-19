package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.appbase.service.protocol.device.ResultCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetScreenBrightnessApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SetScreenBrightnessApiHandler extends AbsSetScreenBrightnessApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetScreenBrightnessApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetScreenBrightnessApiHandler
    public void handleApi(AbsSetScreenBrightnessApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        double dFloatValue = paramParser.value.floatValue();
        if (0.0d <= dFloatValue && dFloatValue <= 1.0d) {
            DeviceService deviceService = (DeviceService) getContext().getService(DeviceService.class);
            Float f = paramParser.value;
            Intrinsics.checkNotNullExpressionValue(f, "paramParser.value");
            deviceService.setScreenBrightness(f.floatValue(), new ResultCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.device.SetScreenBrightnessApiHandler.handleApi.1
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.ResultCallback
                public void onSucceed() {
                    SetScreenBrightnessApiHandler.this.callbackOk();
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.ResultCallback
                public void onFailed(String extraMsg) {
                    Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                    SetScreenBrightnessApiHandler.this.callbackInternalError(extraMsg);
                }
            });
            return;
        }
        callbackParamOutOfRange("value", 0, 1);
    }
}
