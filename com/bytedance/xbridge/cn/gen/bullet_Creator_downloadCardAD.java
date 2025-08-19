package com.bytedance.xbridge.cn.gen;

import X.C16NS;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class bullet_Creator_downloadCardAD {
    public static final bullet_Creator_downloadCardAD INSTANCE = new bullet_Creator_downloadCardAD();

    @JvmStatic
    public static final BridgeMethod create(ContextProviderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new C16NS(factory);
    }
}
