package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.card;

import X.C777702u4;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiContentCommentTitleCardDataType implements CachalotCardDataType {
    public static volatile SearchAiContentCommentTitleCardDataType LIZ;

    public static SearchAiContentCommentTitleCardDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiContentCommentTitleCardDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiContentCommentTitleCardDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "700000";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C777702u4.class;
    }
}
