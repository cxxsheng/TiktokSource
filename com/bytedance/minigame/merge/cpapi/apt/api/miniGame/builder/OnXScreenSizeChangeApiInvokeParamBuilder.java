package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class OnXScreenSizeChangeApiInvokeParamBuilder {
    public SandboxJsonObject params = new SandboxJsonObject();

    public final BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public final OnXScreenSizeChangeApiInvokeParamBuilder create() {
        return new OnXScreenSizeChangeApiInvokeParamBuilder();
    }

    public final OnXScreenSizeChangeApiInvokeParamBuilder type(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.params.put("type", type);
        return this;
    }
}
