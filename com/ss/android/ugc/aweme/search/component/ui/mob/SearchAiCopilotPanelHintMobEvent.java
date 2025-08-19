package com.ss.android.ugc.aweme.search.component.ui.mob;

import com.ss.android.ugc.aweme.search.component.ui.mob.SearchAiCopilotPanelHintMobEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchAiCopilotPanelHintMobEvent<T extends SearchAiCopilotPanelHintMobEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiCopilotPanelHintMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
