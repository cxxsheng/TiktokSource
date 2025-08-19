package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnWindowResizeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnWindowResizeApiInvokeParamBuilder create() {
        return new OnWindowResizeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnWindowResizeApiInvokeParamBuilder windowHeight(Integer num) {
        this.params.put("windowHeight", num);
        return this;
    }

    public OnWindowResizeApiInvokeParamBuilder windowWidth(Integer num) {
        this.params.put("windowWidth", num);
        return this;
    }
}
