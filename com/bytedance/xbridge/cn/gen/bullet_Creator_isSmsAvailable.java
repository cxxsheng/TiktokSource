package com.bytedance.xbridge.cn.gen;

import X.C526980Ker;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class bullet_Creator_isSmsAvailable {
    public static final bullet_Creator_isSmsAvailable INSTANCE = new bullet_Creator_isSmsAvailable();

    @JvmStatic
    public static final BridgeMethod create(ContextProviderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new C526980Ker(factory);
    }
}
