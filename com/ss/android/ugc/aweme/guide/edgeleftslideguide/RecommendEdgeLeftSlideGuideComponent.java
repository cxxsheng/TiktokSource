package com.ss.android.ugc.aweme.guide.edgeleftslideguide;

import X.InterfaceC1659530tB6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RecommendEdgeLeftSlideGuideComponent extends BaseEdgeLeftSlideGuideComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "RecommendEdgeLeftSlideGuideComponent";
    }

    @Override // com.ss.android.ugc.aweme.guide.edgeleftslideguide.BaseEdgeLeftSlideGuideComponent
    public final boolean LJJZ() {
        if (super.LJJZ() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.guide.edgeleftslideguide.BaseEdgeLeftSlideGuideComponent
    public final String LJLIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getEventType());
        sb.append("_v2");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendEdgeLeftSlideGuideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
