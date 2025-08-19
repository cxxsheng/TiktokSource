package com.bytedance.bdp.appbase.cpapi.contextservice.config;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpCpApiInvokeParam implements IApiInvokeParam {
    public static final Companion Companion = new Companion();
    public static final BdpCpApiInvokeParam EMPTY = new BdpCpApiInvokeParam(new SandboxJsonObject());
    public final SandboxJsonObject LIZ;

    public static final class Companion {
    }

    public final SandboxJsonObject getData() {
        return this.LIZ;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IApiInvokeParam
    public SandboxJsonObject toJson() {
        return this.LIZ;
    }

    public BdpCpApiInvokeParam(SandboxJsonObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IApiInvokeParam
    public Object getParam(String key, Class<?> expectClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(expectClass, "expectClass");
        return this.LIZ.get(key);
    }
}
