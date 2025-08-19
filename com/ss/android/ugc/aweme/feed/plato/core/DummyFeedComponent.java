package com.ss.android.ugc.aweme.feed.plato.core;

import X.InterfaceC1659530tB6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DummyFeedComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "DummyFeedComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DummyFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
