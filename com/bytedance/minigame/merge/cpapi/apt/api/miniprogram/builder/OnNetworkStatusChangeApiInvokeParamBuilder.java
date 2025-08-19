package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnNetworkStatusChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnNetworkStatusChangeApiInvokeParamBuilder create() {
        return new OnNetworkStatusChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnNetworkStatusChangeApiInvokeParamBuilder isConnected(Boolean bool) {
        this.params.put("isConnected", bool);
        return this;
    }

    public OnNetworkStatusChangeApiInvokeParamBuilder networkType(String str) {
        this.params.put("networkType", str);
        return this;
    }
}
