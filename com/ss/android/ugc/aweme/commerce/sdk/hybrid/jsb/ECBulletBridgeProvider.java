package com.ss.android.ugc.aweme.commerce.sdk.hybrid.jsb;

import X.C0KS6;
import X.C0KSE;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.bullet.api.IBulletBridgeProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ECBulletBridgeProvider implements IBulletBridgeProvider {
    public static volatile ECBulletBridgeProvider LIZ;

    public static ECBulletBridgeProvider LIZ() {
        if (LIZ == null) {
            synchronized (ECBulletBridgeProvider.class) {
                if (LIZ == null) {
                    LIZ = new ECBulletBridgeProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletBridgeProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory contextFactory) {
        Intrinsics.checkNotNullParameter(contextFactory, "contextFactory");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0KS6(contextFactory));
        arrayList.add(new C0KSE(contextFactory));
        return arrayList;
    }
}
