package com.ss.android.ugc.aweme.globalgray;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HomepageGrayComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "HomepageGrayComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomepageGrayComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Integer numValueOf;
        super.onPageSelected(i);
        GlobalGrayManager globalGrayManager = GlobalGrayManager.INSTANCE;
        boolean zAreEqual = Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "homepage_hot");
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        if (currentItem != null) {
            numValueOf = Integer.valueOf(currentItem.hashCode());
        } else {
            numValueOf = null;
        }
        globalGrayManager.getClass();
        GlobalGrayManager.LIZLLL(numValueOf, zAreEqual);
    }
}
