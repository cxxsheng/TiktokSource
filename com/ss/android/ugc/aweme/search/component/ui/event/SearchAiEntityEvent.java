package com.ss.android.ugc.aweme.search.component.ui.event;

import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchAiEntityEvent<T extends SearchAiPageEvent<T>> extends SearchAiPageEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiEntityEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
