package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component;

import X.C09EG;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LandscapeLVideoComponent extends LandscapeBaseComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LandscapeLVideoComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeLVideoComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final C09EG LJLJL(C09EG defaultPara, Aweme aweme) {
        Intrinsics.checkNotNullParameter(defaultPara, "defaultPara");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        defaultPara.LJII.putString("search_params", this.a.getFeedParamP().getSearchParams());
        defaultPara.LJII.putString("dcm", this.a.getFeedParamP().getDcm());
        return defaultPara;
    }
}
