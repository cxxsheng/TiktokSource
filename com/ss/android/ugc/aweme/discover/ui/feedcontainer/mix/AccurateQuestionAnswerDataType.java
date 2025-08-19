package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class AccurateQuestionAnswerDataType implements CachalotCardDataType {
    public static volatile AccurateQuestionAnswerDataType LIZ;

    public static AccurateQuestionAnswerDataType LIZ() {
        if (LIZ == null) {
            synchronized (AccurateQuestionAnswerDataType.class) {
                if (LIZ == null) {
                    LIZ = new AccurateQuestionAnswerDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "6899584";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
