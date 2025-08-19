package com.ss.android.ugc.aweme.search.videonotes;

import com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SearchVideoNoteEvent extends BaseSearchMobEvent<SearchVideoNoteEvent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchVideoNoteEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
