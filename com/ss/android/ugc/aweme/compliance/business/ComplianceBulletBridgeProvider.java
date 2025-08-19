package com.ss.android.ugc.aweme.compliance.business;

import X.AbstractC1506330pC0;
import X.C0KTF;
import X.C0KTG;
import X.C18NP;
import X.C18NQ;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.bullet.api.IBulletBridgeProvider;
import com.ss.android.ugc.aweme.compliance.business.statistics.BulletGetDeviceIdQueryStatsMethod;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ComplianceBulletBridgeProvider implements IBulletBridgeProvider {
    public static volatile ComplianceBulletBridgeProvider LIZ;

    public static ComplianceBulletBridgeProvider LIZ() {
        if (LIZ == null) {
            synchronized (ComplianceBulletBridgeProvider.class) {
                if (LIZ == null) {
                    LIZ = new ComplianceBulletBridgeProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletBridgeProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory contextFactory) {
        Intrinsics.checkNotNullParameter(contextFactory, "contextFactory");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506330pC0[]{new C18NQ(contextFactory), new C18NP(contextFactory), new BulletGetDeviceIdQueryStatsMethod(contextFactory), new C0KTF(contextFactory), new C0KTG(contextFactory)});
    }
}
