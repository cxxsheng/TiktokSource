package com.ss.android.ugc.aweme.search.mob;

import com.ss.android.ugc.aweme.search.mob.ComparePriceEntranceMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ComparePriceEntranceMobEvent<T extends ComparePriceEntranceMobEvent<T>> extends BaseMobEvent<T> {
    public static final /* synthetic */ int LJJIFFI = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComparePriceEntranceMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
