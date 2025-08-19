package com.ss.android.ugc.aweme.search.sse.common;

import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;

/* loaded from: classes12.dex */
public final class InboxWordDataType implements SseBusinessDataType {
    public static volatile InboxWordDataType LIZ;

    public static InboxWordDataType LIZ() {
        if (LIZ == null) {
            synchronized (InboxWordDataType.class) {
                if (LIZ == null) {
                    LIZ = new InboxWordDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.sse.common.SseBusinessDataType
    public final String getType() {
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.search.sse.common.SseBusinessDataType
    public final Class<?> getDataType() {
        return SuggestWordResponse.class;
    }
}
