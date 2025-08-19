package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnMoreGamesModalCloseApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnMoreGamesModalCloseApiInvokeParamBuilder create() {
        return new OnMoreGamesModalCloseApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnMoreGamesModalCloseApiInvokeParamBuilder from(String str) {
        this.params.put("from", str);
        return this;
    }
}
