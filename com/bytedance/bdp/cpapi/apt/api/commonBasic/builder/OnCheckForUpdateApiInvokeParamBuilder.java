package com.bytedance.bdp.cpapi.apt.api.commonBasic.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnCheckForUpdateApiInvokeParamBuilder {
    public final SandboxJsonObject LIZ = new SandboxJsonObject();

    public static OnCheckForUpdateApiInvokeParamBuilder create() {
        return new OnCheckForUpdateApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.LIZ);
    }

    public OnCheckForUpdateApiInvokeParamBuilder hasUpdate(Boolean bool) {
        this.LIZ.put("hasUpdate", bool);
        return this;
    }
}
