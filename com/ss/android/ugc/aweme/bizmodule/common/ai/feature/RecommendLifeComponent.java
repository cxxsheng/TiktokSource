package com.ss.android.ugc.aweme.bizmodule.common.ai.feature;

import X.InterfaceC1659530tB6;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecommendLifeComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "RecommendLifeComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendLifeComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LifeMallFeatureProducer.INSTANCE.init();
    }
}
