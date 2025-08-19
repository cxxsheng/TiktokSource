package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnFavoriteStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnFavoriteStateChangeApiInvokeParamBuilder create() {
        return new OnFavoriteStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnFavoriteStateChangeApiInvokeParamBuilder isFavorited(Boolean bool) {
        this.params.put("isFavorited", bool);
        return this;
    }
}
