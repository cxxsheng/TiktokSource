package com.bytedance.android.ug.legacy;

import X.C784502vA;
import X.InterfaceC1659530tB6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class FeedCountsComponent extends AbsFeedComponent {
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCountsComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onPageSelected(int i) {
        C784502vA c784502vA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected() called with: position = ");
        sb.append(i);
        CrashlyticsWrapper.log(4, "FeedCountsComponent", StringBuilderCache.release(sb));
        super.onPageSelected(i);
        if (i > this.j && (c784502vA = FeedCountsComponentFactory.a) != null) {
            InterfaceC1659530tB6 feedContext = this.a;
            Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            synchronized (c784502vA) {
                c784502vA.LIZ++;
                String enterFrom = feedContext.getFeedParamP().getEnterFrom();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("increaseFeedCounts() called, enterFrom = ");
                sb2.append(enterFrom);
                CrashlyticsWrapper.log(4, "FeedCounter", StringBuilderCache.release(sb2));
                if (Intrinsics.areEqual(enterFrom, "homepage_hot")) {
                    c784502vA.LIZIZ++;
                }
            }
        }
        this.j = i;
    }
}
