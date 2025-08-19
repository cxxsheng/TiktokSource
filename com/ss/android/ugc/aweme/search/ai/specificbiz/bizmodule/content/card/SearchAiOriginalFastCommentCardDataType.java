package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.card;

import X.C777702u4;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiOriginalFastCommentCardDataType implements CachalotCardDataType {
    public static volatile SearchAiOriginalFastCommentCardDataType LIZ;

    public static SearchAiOriginalFastCommentCardDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiOriginalFastCommentCardDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiOriginalFastCommentCardDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "700001";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C777702u4.class;
    }
}
