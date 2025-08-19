package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnGetWifiListApiInvokeParamBuilder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class ListenWifiListStateApiHandler extends AbsGameAsyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(final ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        INetworkManagerCn networkManagerCn = ((DeviceServiceCn) getContext().getService(DeviceServiceCn.class)).getNetworkManagerCn();
        if (TextUtils.equals(getApiName(), "onGetWifiList")) {
            networkManagerCn.registerCpApiWifiListScanListener(new INetworkManagerCn.WifiListScanListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.device.ListenWifiListStateApiHandler$handleApi$wifiListScanListener$1
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn.WifiListScanListener
                public void onReceiveWifiList(List<INetworkManagerCn.WifiInfo> wifiInfoList) {
                    Intrinsics.checkNotNullParameter(wifiInfoList, "wifiInfoList");
                    JSONArray jSONArray = new JSONArray();
                    for (INetworkManagerCn.WifiInfo wifiInfo : wifiInfoList) {
                        if (wifiInfo.isValid()) {
                            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                            sandboxJsonObject.put("SSID", wifiInfo.getSSID());
                            sandboxJsonObject.put("BSSID", wifiInfo.getBSSID());
                            sandboxJsonObject.put("secure", Boolean.valueOf(wifiInfo.getSecure()));
                            sandboxJsonObject.put("signalStrength", Integer.valueOf(wifiInfo.getSignalStrength()));
                            jSONArray.put(sandboxJsonObject.toJson());
                        }
                    }
                    IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                    ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                    IApiRuntimeBase currentApiRuntime = this.getCurrentApiRuntime();
                    OnGetWifiListApiInvokeParamBuilder onGetWifiListApiInvokeParamBuilderCreate = OnGetWifiListApiInvokeParamBuilder.create();
                    onGetWifiListApiInvokeParamBuilderCreate.wifiList(jSONArray);
                    BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onGetWifiListApiInvokeParamBuilderCreate.build();
                    Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().wifiList(wifiList).build()");
                    apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onGetWifiList", bdpCpApiInvokeParamBuild).build());
                }
            });
        } else {
            networkManagerCn.unregisterCpApiWifiListScanListener();
        }
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenWifiListStateApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
