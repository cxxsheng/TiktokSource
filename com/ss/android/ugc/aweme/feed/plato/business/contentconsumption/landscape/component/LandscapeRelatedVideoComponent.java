package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component;

import X.C09EG;
import X.C1688800twJ;
import X.C1688830twM;
import X.InterfaceC1659530tB6;
import android.content.Intent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeFeedPlayModeExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapePlayModeExperiment;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LandscapeRelatedVideoComponent extends LandscapeBaseComponent {

    /* renamed from: t, reason: collision with root package name */
    public ILandscapeDataSource f9963t;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LandscapeRelatedVideoComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeRelatedVideoComponent(InterfaceC1659530tB6 feedContext) {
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
        boolean zBooleanValue = ((Boolean) LandscapePlayModeExperiment.LIZ.getValue()).booleanValue();
        this.f9963t = LongerVideoProxyService.landscapeService().LIZLLL();
        C1688800twJ c1688800twJ = new C1688800twJ(defaultPara);
        ILandscapeDataSource iLandscapeDataSource = this.f9963t;
        Intrinsics.checkNotNull(iLandscapeDataSource);
        c1688800twJ.LJ(iLandscapeDataSource);
        c1688800twJ.LIZIZ("from_page", getEventType());
        c1688800twJ.LIZIZ("enter_from", getEventType());
        c1688800twJ.LIZJ("can_scroll", zBooleanValue);
        c1688800twJ.LIZ(((Number) LandscapeFeedPlayModeExperiment.LIZ.getValue()).intValue());
        c1688800twJ.LIZJ("landscape_remove_dislike", true);
        c1688800twJ.LIZIZ("landscape_source_page", "related_video_inner_flow");
        return c1688800twJ.LIZLLL(C1688830twM.LIZ(aweme, defaultPara.LIZIZ.LIZJ, false));
    }
}
