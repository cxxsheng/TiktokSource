package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.taghandlers;

import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.taghandlers.ReferenceInlineMobEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ReferenceInlineMobEvent<T extends ReferenceInlineMobEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferenceInlineMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
