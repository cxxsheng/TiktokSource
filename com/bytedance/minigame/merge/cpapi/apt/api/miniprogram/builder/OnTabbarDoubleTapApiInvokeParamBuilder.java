package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnTabbarDoubleTapApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnTabbarDoubleTapApiInvokeParamBuilder create() {
        return new OnTabbarDoubleTapApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnTabbarDoubleTapApiInvokeParamBuilder index(Integer num) {
        this.params.put("index", num);
        return this;
    }

    public OnTabbarDoubleTapApiInvokeParamBuilder pagePath(String str) {
        this.params.put("pagePath", str);
        return this;
    }

    public OnTabbarDoubleTapApiInvokeParamBuilder text(String str) {
        this.params.put("text", str);
        return this;
    }
}
