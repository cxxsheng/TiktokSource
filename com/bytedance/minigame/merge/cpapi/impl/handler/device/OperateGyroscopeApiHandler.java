package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import X.C1799310woY;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnGyroscopeChangeApiInvokerParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOperateGyroscopeApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OperateGyroscopeApiHandler extends AbsOperateGyroscopeApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(final ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ISensorManager sensorManager = ((DeviceServiceCn) getContext().getService(DeviceServiceCn.class)).getSensorManager();
        if (TextUtils.equals(getApiName(), "startGyroscope")) {
            AbsOperateGyroscopeApiHandler.ParamParser paramParser = new AbsOperateGyroscopeApiHandler.ParamParser(this, apiInvokeInfo);
            if (paramParser.getErrorCallbackData() != null) {
                Intrinsics.checkNotNull(paramParser.getErrorCallbackData());
                return;
            }
            sensorManager.setGyroscopeInterval(paramParser.getInterval());
            if (sensorManager.registerCpApiGyroscopeListener(new ISensorManager.GyroscopeListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.device.OperateGyroscopeApiHandler.handleApi.1
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager.GyroscopeListener
                public void onGyroscopeDataChange(C1799310woY gyroscopeResult, int i) {
                    Intrinsics.checkNotNullParameter(gyroscopeResult, "gyroscopeResult");
                    IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                    ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                    IApiRuntimeBase currentApiRuntime = this.getCurrentApiRuntime();
                    OnGyroscopeChangeApiInvokerParamBuilder onGyroscopeChangeApiInvokerParamBuilderCreate = new OnGyroscopeChangeApiInvokerParamBuilder().create();
                    onGyroscopeChangeApiInvokerParamBuilderCreate.x(gyroscopeResult.LIZ);
                    onGyroscopeChangeApiInvokerParamBuilderCreate.y(gyroscopeResult.LIZIZ);
                    onGyroscopeChangeApiInvokerParamBuilderCreate.z(gyroscopeResult.LIZJ);
                    onGyroscopeChangeApiInvokerParamBuilderCreate.roll(gyroscopeResult.LIZLLL);
                    onGyroscopeChangeApiInvokerParamBuilderCreate.pitch(gyroscopeResult.LJ);
                    onGyroscopeChangeApiInvokerParamBuilderCreate.yaw(gyroscopeResult.LJFF);
                    onGyroscopeChangeApiInvokerParamBuilderCreate.time(gyroscopeResult.LJI);
                    onGyroscopeChangeApiInvokerParamBuilderCreate.result(i);
                    apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onGyroscopeChange", onGyroscopeChangeApiInvokerParamBuilderCreate.build()).build());
                }
            })) {
                callbackOk();
                return;
            } else {
                callbackSensorDisable();
                return;
            }
        }
        sensorManager.unregisterCpApiGyroscopeListener();
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateGyroscopeApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
