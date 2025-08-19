package com.bytedance.xbridge.cn.gen;

import X.C813850VpU;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class bullet_Creator_requestAddressBookPermission {
    public static final bullet_Creator_requestAddressBookPermission INSTANCE = new bullet_Creator_requestAddressBookPermission();

    @JvmStatic
    public static final BridgeMethod create(ContextProviderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new C813850VpU(factory);
    }
}
