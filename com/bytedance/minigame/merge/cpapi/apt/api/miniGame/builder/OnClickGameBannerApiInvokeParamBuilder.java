package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes30.dex */
public final class OnClickGameBannerApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnClickGameBannerApiInvokeParamBuilder create() {
        return new OnClickGameBannerApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnClickGameBannerApiInvokeParamBuilder bannerId(Integer num) {
        this.params.put("bannerId", num);
        return this;
    }
}
