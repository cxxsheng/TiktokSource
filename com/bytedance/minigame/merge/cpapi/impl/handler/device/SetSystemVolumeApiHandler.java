package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetSystemVolumeApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SetSystemVolumeApiHandler extends AbsSetSystemVolumeApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetSystemVolumeApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetSystemVolumeApiHandler
    public ApiCallbackData handleApi(AbsSetSystemVolumeApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        double dFloatValue = paramParser.value.floatValue();
        if (0.0d <= dFloatValue && dFloatValue <= 1.0d) {
            DeviceService deviceService = (DeviceService) getContext().getService(DeviceService.class);
            Float f = paramParser.value;
            Intrinsics.checkNotNullExpressionValue(f, "paramParser.value");
            BaseOperateResult systemVolume = deviceService.setSystemVolume(f.floatValue());
            if (systemVolume.isSuccess()) {
                return AbsSyncApiHandler.makeOkResult$default(this, null, 1, null);
            }
            return buildCommonError(systemVolume);
        }
        return buildParamOutOfRange("value", 0, 1);
    }
}
