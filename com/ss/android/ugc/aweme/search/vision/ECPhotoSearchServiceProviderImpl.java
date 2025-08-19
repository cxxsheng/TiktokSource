package com.ss.android.ugc.aweme.search.vision;

import com.bytedance.android.ec.common.api.search.vision.IECPhotoSearchServiceProvider;

/* loaded from: classes12.dex */
public final class ECPhotoSearchServiceProviderImpl implements IECPhotoSearchServiceProvider {
    public static volatile ECPhotoSearchServiceProviderImpl LIZ;

    public static ECPhotoSearchServiceProviderImpl LIZ() {
        if (LIZ == null) {
            synchronized (ECPhotoSearchServiceProviderImpl.class) {
                if (LIZ == null) {
                    LIZ = new ECPhotoSearchServiceProviderImpl();
                }
            }
        }
        return LIZ;
    }
}
