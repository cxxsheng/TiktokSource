package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.photo;

import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.data.AiVideoCardInfo;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiPhotoDataType implements CachalotCardDataType {
    public static volatile SearchAiPhotoDataType LIZ;

    public static SearchAiPhotoDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiPhotoDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiPhotoDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666552";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return AiVideoCardInfo.class;
    }
}
