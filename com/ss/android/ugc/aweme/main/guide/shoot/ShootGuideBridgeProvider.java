package com.ss.android.ugc.aweme.main.guide.shoot;

import X.C1021240cZb;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.bullet.api.IBulletBridgeProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShootGuideBridgeProvider implements IBulletBridgeProvider {
    public static volatile ShootGuideBridgeProvider LIZ;

    public static ShootGuideBridgeProvider LIZ() {
        if (LIZ == null) {
            synchronized (ShootGuideBridgeProvider.class) {
                if (LIZ == null) {
                    LIZ = new ShootGuideBridgeProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletBridgeProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory contextFactory) {
        Intrinsics.checkNotNullParameter(contextFactory, "contextFactory");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1021240cZb(contextFactory));
        return arrayList;
    }
}
