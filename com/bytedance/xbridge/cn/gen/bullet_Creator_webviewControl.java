package com.bytedance.xbridge.cn.gen;

import X.C1211560hWZ;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class bullet_Creator_webviewControl {
    public static final bullet_Creator_webviewControl INSTANCE = new bullet_Creator_webviewControl();

    @JvmStatic
    public static final BridgeMethod create(ContextProviderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new C1211560hWZ(factory);
    }
}
