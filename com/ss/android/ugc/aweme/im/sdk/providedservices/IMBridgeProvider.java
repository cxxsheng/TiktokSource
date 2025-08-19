package com.ss.android.ugc.aweme.im.sdk.providedservices;

import X.AbstractC1506330pC0;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bullet.api.IBulletBridgeProvider;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMBridgeProvider implements IBulletBridgeProvider {
    public static volatile IMBridgeProvider singletonServiceImplInstanceOfSPI;

    public static IMBridgeProvider createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (IMBridgeProvider.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new IMBridgeProvider();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static IBulletBridgeProvider createIBulletBridgeProviderbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBulletBridgeProvider.class, z);
        if (serviceFromMap != null) {
            return (IBulletBridgeProvider) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletBridgeProvider
    public List<IBridgeMethod> createBridges(ContextProviderFactory contextFactory) {
        Intrinsics.checkNotNullParameter(contextFactory, "contextFactory");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506330pC0[]{new RefreshImMenuMethod(contextFactory), new OpenLiveAdvanceMethod(contextFactory)});
    }
}
