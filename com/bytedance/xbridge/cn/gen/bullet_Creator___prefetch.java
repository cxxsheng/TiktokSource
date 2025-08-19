package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.prefetch.PrefetchBridge;

/* loaded from: classes19.dex */
public class bullet_Creator___prefetch {
    public static BridgeMethod create(ContextProviderFactory contextProviderFactory) {
        return new PrefetchBridge(contextProviderFactory);
    }
}
