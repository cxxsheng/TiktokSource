package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.prefetch.PrefetchBridge;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class bullet_Creator_bullet_prefetch {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new PrefetchBridge(contextProviderFactory) { // from class: X.0gDi
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "providerFactory");
            }
        };
    }
}
