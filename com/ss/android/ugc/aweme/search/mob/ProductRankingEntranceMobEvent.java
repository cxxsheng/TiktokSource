package com.ss.android.ugc.aweme.search.mob;

import com.ss.android.ugc.aweme.search.mob.ProductRankingEntranceMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ProductRankingEntranceMobEvent<T extends ProductRankingEntranceMobEvent<T>> extends BaseMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductRankingEntranceMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
