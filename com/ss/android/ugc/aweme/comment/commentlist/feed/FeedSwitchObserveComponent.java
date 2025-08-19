package com.ss.android.ugc.aweme.comment.commentlist.feed;

import X.C1063240dfL;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedSwitchObserveComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedSwitchObserveComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedSwitchObserveComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        C1063240dfL.LIZ(LJJLIIJ()).l.setValue(Boolean.TRUE);
    }
}
