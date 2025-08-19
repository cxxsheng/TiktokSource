package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetConnectedWifiApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class GetConnectedWifiApiHandler extends AbsGetConnectedWifiApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        INetworkManagerCn networkManagerCn = ((DeviceServiceCn) getContext().getService(DeviceServiceCn.class)).getNetworkManagerCn();
        if (!networkManagerCn.isWifiEnable()) {
            callbackWifiNotTurnedOn();
            return;
        }
        INetworkManagerCn.WifiInfo connectWifiInfo = networkManagerCn.getConnectWifiInfo();
        if (!connectWifiInfo.isValid()) {
            callbackInvalidSSID();
            return;
        }
        AbsGetConnectedWifiApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetConnectedWifiApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.SSID(connectWifiInfo.getSSID());
        callbackParamBuilderCreate.BSSID(connectWifiInfo.getBSSID());
        callbackParamBuilderCreate.secure(Boolean.valueOf(connectWifiInfo.getSecure()));
        callbackParamBuilderCreate.signalStrength(Integer.valueOf(connectWifiInfo.getSignalStrength()));
        callbackOk(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetConnectedWifiApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
