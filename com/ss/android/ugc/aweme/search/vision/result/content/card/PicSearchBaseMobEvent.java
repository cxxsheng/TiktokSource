package com.ss.android.ugc.aweme.search.vision.result.content.card;

import com.ss.android.ugc.aweme.search.mob.BaseMobEvent;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class PicSearchBaseMobEvent<T extends PicSearchBaseMobEvent<T>> extends BaseMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PicSearchBaseMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
