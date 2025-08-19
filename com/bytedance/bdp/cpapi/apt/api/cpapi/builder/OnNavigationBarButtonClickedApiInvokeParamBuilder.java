package com.bytedance.bdp.cpapi.apt.api.cpapi.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnNavigationBarButtonClickedApiInvokeParamBuilder {
    public final SandboxJsonObject LIZ = new SandboxJsonObject();

    public static OnNavigationBarButtonClickedApiInvokeParamBuilder create() {
        return new OnNavigationBarButtonClickedApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.LIZ);
    }

    public OnNavigationBarButtonClickedApiInvokeParamBuilder action(String str) {
        this.LIZ.put("action", str);
        return this;
    }
}
