package com.bytedance.bdp.cpapi.apt.api.miniappBasic.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnShareAppMessageApiInvokeParamBuilder {
    public final SandboxJsonObject LIZ = new SandboxJsonObject();

    public static OnShareAppMessageApiInvokeParamBuilder create() {
        return new OnShareAppMessageApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.LIZ);
    }

    public OnShareAppMessageApiInvokeParamBuilder channel(String str) {
        this.LIZ.put("channel", str);
        return this;
    }

    public OnShareAppMessageApiInvokeParamBuilder from(String str) {
        this.LIZ.put("from", str);
        return this;
    }

    public OnShareAppMessageApiInvokeParamBuilder webViewUrl(String str) {
        this.LIZ.put("webViewUrl", str);
        return this;
    }
}
