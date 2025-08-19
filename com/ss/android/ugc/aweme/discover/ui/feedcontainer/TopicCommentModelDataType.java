package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.C0YQ7;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class TopicCommentModelDataType implements CachalotCardDataType {
    public static volatile TopicCommentModelDataType LIZ;

    public static TopicCommentModelDataType LIZ() {
        if (LIZ == null) {
            synchronized (TopicCommentModelDataType.class) {
                if (LIZ == null) {
                    LIZ = new TopicCommentModelDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "350";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C0YQ7.class;
    }
}
