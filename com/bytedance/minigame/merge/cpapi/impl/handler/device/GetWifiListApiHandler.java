package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetWifiListApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class GetWifiListApiHandler extends AbsGetWifiListApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        DeviceServiceCn deviceServiceCn = (DeviceServiceCn) getContext().getService(DeviceServiceCn.class);
        INetworkManagerCn networkManagerCn = deviceServiceCn.getNetworkManagerCn();
        if (!networkManagerCn.isWifiEnable()) {
            callbackWifiNotTurnedOn();
            return;
        }
        if (!deviceServiceCn.getLocationManager().isGpsProviderEnable()) {
            callbackGpsNotTurnedOn();
        } else if (networkManagerCn.triggerWifiScan()) {
            callbackOk();
        } else {
            callbackInvokeFrequent();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetWifiListApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
