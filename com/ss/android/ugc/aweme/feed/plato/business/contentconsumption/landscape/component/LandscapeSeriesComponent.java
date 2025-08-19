package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component;

import X.C09EG;
import X.C1688800twJ;
import X.C1688830twM;
import X.InterfaceC1659530tB6;
import android.content.Intent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LandscapeSeriesComponent extends LandscapeBaseComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LandscapeSeriesComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeSeriesComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final void LJLL(LandscapeListData listData, Intent intent) {
        Intrinsics.checkNotNullParameter(listData, "listData");
        super.LJLL(listData, intent);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final C09EG LJLJL(C09EG defaultPara, Aweme aweme) {
        Intrinsics.checkNotNullParameter(defaultPara, "defaultPara");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1688800twJ c1688800twJ = new C1688800twJ(defaultPara);
        c1688800twJ.LIZIZ("from_page", "playlet");
        c1688800twJ.LIZIZ("enter_from", "playlet_landscape_mode");
        return c1688800twJ.LIZLLL(C1688830twM.LIZ(aweme, defaultPara.LIZIZ.LIZJ, false));
    }
}
