package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video;

import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.data.AiVideoCardInfo;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiVideoDataType implements CachalotCardDataType {
    public static volatile SearchAiVideoDataType LIZ;

    public static SearchAiVideoDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiVideoDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiVideoDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666551";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return AiVideoCardInfo.class;
    }
}
