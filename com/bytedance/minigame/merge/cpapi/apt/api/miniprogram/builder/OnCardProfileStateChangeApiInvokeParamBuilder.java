package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes30.dex */
public final class OnCardProfileStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnCardProfileStateChangeApiInvokeParamBuilder create() {
        return new OnCardProfileStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnCardProfileStateChangeApiInvokeParamBuilder message(String str) {
        this.params.put("message", str);
        return this;
    }

    public OnCardProfileStateChangeApiInvokeParamBuilder status(String str) {
        this.params.put("status", str);
        return this;
    }
}
