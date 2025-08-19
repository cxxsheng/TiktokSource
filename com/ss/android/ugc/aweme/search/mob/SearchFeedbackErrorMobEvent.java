package com.ss.android.ugc.aweme.search.mob;

import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SearchFeedbackErrorMobEvent extends BaseSearchMobEvent<SearchFeedbackErrorMobEvent> {
    public SearchFeedbackErrorMobEvent() {
        super("search_feedback_error_report");
    }

    public final void LJLJL(Map parmas) {
        Intrinsics.checkNotNullParameter(parmas, "parmas");
        Set<Map.Entry> setEntrySet = parmas.entrySet();
        if (setEntrySet != null) {
            for (Map.Entry entry : setEntrySet) {
                if (LoaderUtil.INSTANCE.isNotNullOrEmpty((String) entry.getKey())) {
                    LJJI((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
    }
}
