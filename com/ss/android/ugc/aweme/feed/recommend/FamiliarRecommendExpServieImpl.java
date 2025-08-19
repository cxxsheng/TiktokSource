package com.ss.android.ugc.aweme.feed.recommend;

import com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendExpService;

/* loaded from: classes12.dex */
public final class FamiliarRecommendExpServieImpl implements IFamiliarRecommendExpService {
    public static volatile FamiliarRecommendExpServieImpl LIZ;

    public static FamiliarRecommendExpServieImpl LIZ() {
        if (LIZ == null) {
            synchronized (FamiliarRecommendExpServieImpl.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarRecommendExpServieImpl();
                }
            }
        }
        return LIZ;
    }
}
