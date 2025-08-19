package com.ss.android.ugc.aweme.search.mob;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class DeepThinkShowMobEvent extends BaseSearchMobEvent<DeepThinkShowMobEvent> {
    public /* synthetic */ DeepThinkShowMobEvent(int i) {
        this("deep_think_show");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepThinkShowMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
