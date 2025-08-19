package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.card;

import X.C777702u4;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiContentCommentListCardDataType implements CachalotCardDataType {
    public static volatile SearchAiContentCommentListCardDataType LIZ;

    public static SearchAiContentCommentListCardDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiContentCommentListCardDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiContentCommentListCardDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "700002";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C777702u4.class;
    }
}
