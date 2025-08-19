package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class OnGetWifiListApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnGetWifiListApiInvokeParamBuilder create() {
        return new OnGetWifiListApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnGetWifiListApiInvokeParamBuilder wifiList(JSONArray jSONArray) {
        this.params.put("wifiList", jSONArray);
        return this;
    }
}
