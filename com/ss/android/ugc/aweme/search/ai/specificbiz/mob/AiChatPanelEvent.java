package com.ss.android.ugc.aweme.search.ai.specificbiz.mob;

import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class AiChatPanelEvent<T extends AiChatPanelEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiChatPanelEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
