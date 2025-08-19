package com.ss.android.ugc.aweme.globalgray;

import X.C2208601BPj;
import X.InterfaceC1659530tB6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GrayOpFeedComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "GrayOpFeedComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrayOpFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Integer numValueOf;
        super.onPageSelected(i);
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        if (currentItem != null) {
            numValueOf = Integer.valueOf(currentItem.hashCode());
        } else {
            numValueOf = null;
        }
        GlobalGrayManagerOp.INSTANCE.getClass();
        GlobalGrayManagerOp.LIZJ(numValueOf);
        C2208601BPj c2208601BPj = C2208601BPj.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GrayOpFeedComponent], consumeFeedContent: ");
        sb.append(numValueOf);
        c2208601BPj.LIZLLL("Gray", StringBuilderCache.release(sb));
    }
}
