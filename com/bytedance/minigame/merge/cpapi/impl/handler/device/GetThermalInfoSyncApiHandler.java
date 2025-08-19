package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.base.utils.BatteryUtil;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetThermalInfoSyncApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetThermalInfoSyncApiHandler extends AbsGetThermalInfoSyncApiHandler {
    public final BatteryUtil.BatteryProperties mBatteryProperties;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AbsGetThermalInfoSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetThermalInfoSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.thermalStatus(this.mBatteryProperties.getCurrentThermalStatus());
        callbackParamBuilderCreate.batteryTemperature(this.mBatteryProperties.getTemperature() / 10);
        return buildOkResult(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetThermalInfoSyncApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.mBatteryProperties = BatteryUtil.INSTANCE.getInstance(sandboxAppApiRuntime.getAppContext().getApplicationContext());
    }
}
