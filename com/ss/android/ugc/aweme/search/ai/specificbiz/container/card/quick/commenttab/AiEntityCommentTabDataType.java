package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.commenttab;

import X.C1209980hU1;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class AiEntityCommentTabDataType implements CachalotCardDataType {
    public static volatile AiEntityCommentTabDataType LIZ;

    public static AiEntityCommentTabDataType LIZ() {
        if (LIZ == null) {
            synchronized (AiEntityCommentTabDataType.class) {
                if (LIZ == null) {
                    LIZ = new AiEntityCommentTabDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "6665539";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C1209980hU1.class;
    }
}
