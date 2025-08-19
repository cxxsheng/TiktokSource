package com.bytedance.xbridge.cn.gen;

import X.C1837600xoJ;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class bullet_Creator_requestJoinImGroup {
    public static final bullet_Creator_requestJoinImGroup INSTANCE = new bullet_Creator_requestJoinImGroup();

    @JvmStatic
    public static final BridgeMethod create(ContextProviderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new C1837600xoJ(factory);
    }
}
