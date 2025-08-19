package com.ss.android.ugc.aweme.guide.edgeleftslideguide;

import X.C21635119f0;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.experiment.DifTabsLeftSlidingAreaExpr;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class EdgeLeftSlideComponentFactory implements IBaseListFragmentComponentFactory {
    public static EdgeLeftSlideComponentFactory LJJIIJ() {
        return new EdgeLeftSlideComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.guide.edgeleftslideguide.EdgeLeftSlideComponentComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        HomePageUIFrameService homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false);
        if (homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin.getEdgeLeftSlideGuideEnable()) {
            String eventType = feedParam.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            if (homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin.getEdgeLeftSlideWidth(C21635119f0.LIZ(eventType)) <= 0) {
                return false;
            }
            return true;
        }
        if (!DifTabsLeftSlidingAreaExpr.LIZIZ(null) && !Intrinsics.areEqual(feedParam.getEventType(), "xtab_homepage_allpage_single")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        String eventType;
        Intrinsics.checkNotNullParameter(context, "context");
        FeedParam paramP = context.getParamP();
        if (paramP != null) {
            eventType = paramP.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "homepage_hot")) {
            return new RecommendEdgeLeftSlideGuideComponent(context);
        }
        return new BaseEdgeLeftSlideGuideComponent(context);
    }
}
