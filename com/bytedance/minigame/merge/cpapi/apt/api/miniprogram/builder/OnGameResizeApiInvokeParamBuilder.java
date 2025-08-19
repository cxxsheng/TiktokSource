package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnGameResizeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnGameResizeApiInvokeParamBuilder create() {
        return new OnGameResizeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnGameResizeApiInvokeParamBuilder screenRatio(Integer num) {
        this.params.put("screenRatio", num);
        return this;
    }

    public OnGameResizeApiInvokeParamBuilder windowHeight(Integer num) {
        this.params.put("windowHeight", num);
        return this;
    }

    public OnGameResizeApiInvokeParamBuilder windowWidth(Integer num) {
        this.params.put("windowWidth", num);
        return this;
    }
}
