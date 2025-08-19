package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.duetsing;

import X.C551790Ldm;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DuetSingComponent extends AbsFeedComponent {
    public static final /* synthetic */ int j = 0;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "DuetSingComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuetSingComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean qJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C551790Ldm.LIZ(this.a.getParamP());
    }
}
