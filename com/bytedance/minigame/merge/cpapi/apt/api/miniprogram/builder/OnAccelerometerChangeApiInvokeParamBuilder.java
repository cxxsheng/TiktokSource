package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes30.dex */
public final class OnAccelerometerChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnAccelerometerChangeApiInvokeParamBuilder create() {
        return new OnAccelerometerChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnAccelerometerChangeApiInvokeParamBuilder x(Float f) {
        this.params.put("x", f);
        return this;
    }

    public OnAccelerometerChangeApiInvokeParamBuilder y(Float f) {
        this.params.put("y", f);
        return this;
    }

    public OnAccelerometerChangeApiInvokeParamBuilder z(Float f) {
        this.params.put("z", f);
        return this;
    }
}
