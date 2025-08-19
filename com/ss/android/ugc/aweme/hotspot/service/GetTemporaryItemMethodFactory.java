package com.ss.android.ugc.aweme.hotspot.service;

import X.C0KVW;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.bullet.BridgeMethodFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class GetTemporaryItemMethodFactory implements BridgeMethodFactory {
    public static volatile GetTemporaryItemMethodFactory LIZ;

    public static GetTemporaryItemMethodFactory LIZIZ() {
        if (LIZ == null) {
            synchronized (GetTemporaryItemMethodFactory.class) {
                if (LIZ == null) {
                    LIZ = new GetTemporaryItemMethodFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bullet.BridgeMethodFactory
    public final String getName() {
        return "getTemporaryItem";
    }

    @Override // com.ss.android.ugc.aweme.bullet.BridgeMethodFactory
    public final IBridgeMethod LIZ(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new C0KVW(contextProviderFactory);
    }
}
