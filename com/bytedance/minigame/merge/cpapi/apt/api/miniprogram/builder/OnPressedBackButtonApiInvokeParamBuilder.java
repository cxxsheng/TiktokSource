package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnPressedBackButtonApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnPressedBackButtonApiInvokeParamBuilder create() {
        return new OnPressedBackButtonApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnPressedBackButtonApiInvokeParamBuilder id(String str) {
        this.params.put("id", str);
        return this;
    }

    public OnPressedBackButtonApiInvokeParamBuilder type(String str) {
        this.params.put("type", str);
        return this;
    }
}
