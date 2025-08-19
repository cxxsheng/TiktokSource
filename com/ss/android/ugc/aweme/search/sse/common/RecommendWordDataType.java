package com.ss.android.ugc.aweme.search.sse.common;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;

/* loaded from: classes12.dex */
public final class RecommendWordDataType implements SseBusinessDataType {
    public static volatile RecommendWordDataType LIZ;

    public static RecommendWordDataType LIZ() {
        if (LIZ == null) {
            synchronized (RecommendWordDataType.class) {
                if (LIZ == null) {
                    LIZ = new RecommendWordDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.sse.common.SseBusinessDataType
    public final String getType() {
        return ProfileManager.VERSION;
    }

    @Override // com.ss.android.ugc.aweme.search.sse.common.SseBusinessDataType
    public final Class<?> getDataType() {
        return SuggestWordResponse.class;
    }
}
