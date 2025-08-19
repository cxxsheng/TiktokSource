package com.ss.android.ugc.aweme.commercialize.feed.loki.xbridgeadapter.xbridges;

import X.C1506350pC2;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.commercialize.service.IJSBridgeMethodProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class JSBridgeMethodProviderImpl implements IJSBridgeMethodProvider {
    public static volatile JSBridgeMethodProviderImpl LIZ;

    public static JSBridgeMethodProviderImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (JSBridgeMethodProviderImpl.class) {
                if (LIZ == null) {
                    LIZ = new JSBridgeMethodProviderImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IJSBridgeMethodProvider
    public final C1506350pC2 LIZ(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new C1506350pC2(contextProviderFactory);
    }
}
