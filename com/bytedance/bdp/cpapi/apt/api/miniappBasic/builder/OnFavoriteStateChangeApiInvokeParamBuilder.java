package com.bytedance.bdp.cpapi.apt.api.miniappBasic.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnFavoriteStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject LIZ = new SandboxJsonObject();

    public static OnFavoriteStateChangeApiInvokeParamBuilder create() {
        return new OnFavoriteStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.LIZ);
    }

    public OnFavoriteStateChangeApiInvokeParamBuilder isFavorited(Boolean bool) {
        this.LIZ.put("isFavorited", bool);
        return this;
    }
}
