package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes30.dex */
public final class OnCompassChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnCompassChangeApiInvokeParamBuilder create() {
        return new OnCompassChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnCompassChangeApiInvokeParamBuilder direction(Float f) {
        this.params.put("direction", f);
        return this;
    }
}
