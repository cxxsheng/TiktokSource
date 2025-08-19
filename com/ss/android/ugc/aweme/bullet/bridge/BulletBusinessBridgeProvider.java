package com.ss.android.ugc.aweme.bullet.bridge;

import X.AbstractC1506330pC0;
import X.C531620KmL;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.bullet.api.IBulletBridgeProvider;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class BulletBusinessBridgeProvider implements IBulletBridgeProvider {
    public static volatile BulletBusinessBridgeProvider LIZ;

    public static BulletBusinessBridgeProvider LIZ() {
        if (LIZ == null) {
            synchronized (BulletBusinessBridgeProvider.class) {
                if (LIZ == null) {
                    LIZ = new BulletBusinessBridgeProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletBridgeProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory contextFactory) {
        Intrinsics.checkNotNullParameter(contextFactory, "contextFactory");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506330pC0[]{new C531620KmL(contextFactory), new BulletPopupAdjustHeightEvent(contextFactory)});
    }
}
