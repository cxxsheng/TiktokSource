package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnTabItemTapApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnTabItemTapApiInvokeParamBuilder create() {
        return new OnTabItemTapApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnTabItemTapApiInvokeParamBuilder index(Integer num) {
        this.params.put("index", num);
        return this;
    }

    public OnTabItemTapApiInvokeParamBuilder pagePath(String str) {
        this.params.put("pagePath", str);
        return this;
    }

    public OnTabItemTapApiInvokeParamBuilder text(String str) {
        this.params.put("text", str);
        return this;
    }
}
