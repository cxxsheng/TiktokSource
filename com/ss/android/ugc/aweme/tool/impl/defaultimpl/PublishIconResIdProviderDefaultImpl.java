package com.ss.android.ugc.aweme.tool.impl.defaultimpl;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.tool.IPublishIconResIdProvider;

/* loaded from: classes12.dex */
public class PublishIconResIdProviderDefaultImpl implements IPublishIconResIdProvider {
    public static volatile PublishIconResIdProviderDefaultImpl LIZ;

    public static PublishIconResIdProviderDefaultImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (PublishIconResIdProviderDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new PublishIconResIdProviderDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tool.IPublishIconResIdProvider
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.tool.IPublishIconResIdProvider
    public final void LIZIZ() {
    }

    public static IPublishIconResIdProvider LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPublishIconResIdProvider.class, false);
        if (serviceFromMap != null) {
            return (IPublishIconResIdProvider) serviceFromMap;
        }
        return LIZLLL();
    }
}
