package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.skeleton;

import X.C778402uB;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiDoubleFeedSkeletonDataType implements CachalotCardDataType {
    public static volatile SearchAiDoubleFeedSkeletonDataType LIZ;

    public static SearchAiDoubleFeedSkeletonDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiDoubleFeedSkeletonDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiDoubleFeedSkeletonDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666791";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C778402uB.class;
    }
}
