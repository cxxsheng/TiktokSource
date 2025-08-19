package com.bytedance.android.ug.expore;

import com.ss.android.ugc.aweme.explore.ExploreExtService;

/* loaded from: classes12.dex */
public final class ExploreExtServiceImpl implements ExploreExtService {
    public static volatile ExploreExtServiceImpl LIZ;

    public static ExploreExtServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ExploreExtServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ExploreExtServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.explore.ExploreExtService
    public final MAExploreComponent LIZ() {
        return new MAExploreComponent();
    }
}
