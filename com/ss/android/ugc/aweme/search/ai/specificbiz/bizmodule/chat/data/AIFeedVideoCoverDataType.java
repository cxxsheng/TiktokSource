package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data;

import X.C1203410hJQ;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class AIFeedVideoCoverDataType implements CachalotCardDataType {
    public static volatile AIFeedVideoCoverDataType LIZ;

    public static AIFeedVideoCoverDataType LIZ() {
        if (LIZ == null) {
            synchronized (AIFeedVideoCoverDataType.class) {
                if (LIZ == null) {
                    LIZ = new AIFeedVideoCoverDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666653";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C1203410hJQ.class;
    }
}
