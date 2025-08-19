package com.tt.miniapp.sensor;

import X.AbstractC1800310wqA;
import X.C1800320wqB;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class StartGyroscopeApiHandler extends AbstractC1800310wqA {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartGyroscopeApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1800310wqA
    public void handleApi(C1800320wqB paramParser, final ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleApi ");
        sb.append(paramParser.LIZ);
        BdpLogger.i("StartGyroscopeApiHandle", StringBuilderCache.release(sb));
        Integer num = paramParser.LIZ;
        if (num != null && num.intValue() < 50) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleApi, illegal value, interval = ");
            sb2.append(num);
            BdpLogger.w("StartGyroscopeApiHandle", StringBuilderCache.release(sb2));
            callbackInvalidValue();
            return;
        }
        ISensorManager sensorManager = ((DeviceServiceCn) getContext().getService(DeviceServiceCn.class)).getSensorManager();
        Integer num2 = paramParser.LIZ;
        if (num2 == null) {
            num2 = 50;
        }
        sensorManager.setGyroscopeInterval(num2.intValue());
        if (sensorManager.registerCpApiGyroscopeListener(new ISensorManager.GyroscopeListener() { // from class: com.tt.miniapp.sensor.StartGyroscopeApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager.GyroscopeListener
            public void onGyroscopeDataChange(ISensorManager.GyroscopeResult gyroscopeResult, int i) {
                Intrinsics.checkNotNullParameter(gyroscopeResult, "gyroscopeResult");
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = this.getCurrentApiRuntime();
                OnGyroscopeChangeApiInvokerParamBuilder onGyroscopeChangeApiInvokerParamBuilderCreate = new OnGyroscopeChangeApiInvokerParamBuilder().create();
                onGyroscopeChangeApiInvokerParamBuilderCreate.setX(gyroscopeResult.getX());
                onGyroscopeChangeApiInvokerParamBuilderCreate.setY(gyroscopeResult.getY());
                onGyroscopeChangeApiInvokerParamBuilderCreate.setZ(gyroscopeResult.getZ());
                onGyroscopeChangeApiInvokerParamBuilderCreate.roll(gyroscopeResult.getRoll());
                onGyroscopeChangeApiInvokerParamBuilderCreate.pitch(gyroscopeResult.getPitch());
                onGyroscopeChangeApiInvokerParamBuilderCreate.yaw(gyroscopeResult.getYaw());
                onGyroscopeChangeApiInvokerParamBuilderCreate.setT(gyroscopeResult.getTime());
                onGyroscopeChangeApiInvokerParamBuilderCreate.result(i);
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onGyroscopeChange", onGyroscopeChangeApiInvokerParamBuilderCreate.build()).build());
            }
        })) {
            callbackOk();
        } else {
            BdpLogger.w("StartGyroscopeApiHandle", "handleApi, sensor disable");
            callbackSensorDisable();
        }
    }
}
