package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnCompassChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsStartCompassApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CompassApiHandler extends AbsStartCompassApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(final ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ISensorManager sensorManager = ((DeviceServiceCn) getContext().getService(DeviceServiceCn.class)).getSensorManager();
        if (TextUtils.equals(getApiName(), "startCompass")) {
            if (sensorManager.registerCpApiCompassListener(new ISensorManager.CompassListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.device.CompassApiHandler.handleApi.1
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager.CompassListener
                public void onCompassDatasChange(float[] arrays) {
                    Intrinsics.checkNotNullParameter(arrays, "arrays");
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager.CompassListener
                public void onCompassDataChange(float f) {
                    IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                    ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                    IApiRuntimeBase currentApiRuntime = this.getCurrentApiRuntime();
                    OnCompassChangeApiInvokeParamBuilder onCompassChangeApiInvokeParamBuilderCreate = OnCompassChangeApiInvokeParamBuilder.create();
                    onCompassChangeApiInvokeParamBuilderCreate.direction(Float.valueOf(f));
                    BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onCompassChangeApiInvokeParamBuilderCreate.build();
                    Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().direction(direction).build()");
                    apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onCompassChange", bdpCpApiInvokeParamBuild).build());
                }
            })) {
                callbackOk();
                return;
            } else {
                callbackSensorDisable();
                return;
            }
        }
        sensorManager.unregisterCpApiCompassListener();
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompassApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
