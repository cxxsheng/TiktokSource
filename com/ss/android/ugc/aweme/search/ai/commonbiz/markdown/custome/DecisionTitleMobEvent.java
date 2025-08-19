package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.custome;

import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.custome.DecisionTitleMobEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class DecisionTitleMobEvent<T extends DecisionTitleMobEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DecisionTitleMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LJLJL(String searchFourthResultType) {
        Intrinsics.checkNotNullParameter(searchFourthResultType, "searchFourthResultType");
        LJJI("search_fourth_result_type", searchFourthResultType);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.custome.DecisionTitleMobEvent");
    }
}
