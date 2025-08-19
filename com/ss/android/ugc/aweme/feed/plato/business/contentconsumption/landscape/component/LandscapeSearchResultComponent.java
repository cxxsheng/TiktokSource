package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component;

import X.C09EG;
import X.C1688800twJ;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LandscapeSearchResultComponent extends LandscapeBaseComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LandscapeSearchResultComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeSearchResultComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final C09EG LJLJL(C09EG defaultPara, Aweme aweme) {
        Intrinsics.checkNotNullParameter(defaultPara, "defaultPara");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (ICastInnerService.LIZ.getInstance().LIZ()) {
            C1688800twJ c1688800twJ = new C1688800twJ(defaultPara);
            String searchKeyword = this.a.getFeedParamP().getSearchKeyword();
            String str = "";
            if (searchKeyword == null) {
                searchKeyword = "";
            }
            c1688800twJ.LIZIZ("search_keyword", searchKeyword);
            String searchId = this.a.getFeedParamP().getSearchId();
            if (searchId != null) {
                str = searchId;
            }
            c1688800twJ.LIZIZ("search_id", str);
            return c1688800twJ.LIZLLL(defaultPara.LIZIZ);
        }
        super.LJLJL(defaultPara, aweme);
        return defaultPara;
    }
}
