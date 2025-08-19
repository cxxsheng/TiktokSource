package com.bytedance.xbridge.cn.gen;

import X.C0VTG;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class bullet_Creator_thirdPartyAuth {
    public static final bullet_Creator_thirdPartyAuth INSTANCE = new bullet_Creator_thirdPartyAuth();

    @JvmStatic
    public static final BridgeMethod create(ContextProviderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new C0VTG(factory);
    }
}
