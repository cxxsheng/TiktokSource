package com.ss.android.ugc.aweme.hotspot.service;

import X.C0KVY;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.bullet.BridgeMethodFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SetTemporaryItemMethodFactory implements BridgeMethodFactory {
    public static volatile SetTemporaryItemMethodFactory LIZ;

    public static SetTemporaryItemMethodFactory LIZIZ() {
        if (LIZ == null) {
            synchronized (SetTemporaryItemMethodFactory.class) {
                if (LIZ == null) {
                    LIZ = new SetTemporaryItemMethodFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bullet.BridgeMethodFactory
    public final String getName() {
        return "setTemporaryItem";
    }

    @Override // com.ss.android.ugc.aweme.bullet.BridgeMethodFactory
    public final IBridgeMethod LIZ(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new C0KVY(contextProviderFactory);
    }
}
