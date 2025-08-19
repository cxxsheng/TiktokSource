package com.ss.android.ugc.aweme.c2recommend.refreshopt.guide;

import X.InterfaceC1659530tB6;
import android.app.Activity;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.experiment.C2RefreshOptExp;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedRecommendRefreshGuideFactory implements IBaseListFragmentComponentFactory {
    public static FeedRecommendRefreshGuideFactory LJJIIJ() {
        return new FeedRecommendRefreshGuideFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedRecommendRefreshGuideFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FeedRecommendRefreshGuideComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null || !Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot") || !(topActivity instanceof IMainActivity) || !((Boolean) C2RefreshOptExp.LIZJ.getValue()).booleanValue()) {
            return false;
        }
        C2RecommendPreRenderAb.LIZ.getClass();
        if (!C2RecommendPreRenderAb.LIZ()) {
            return false;
        }
        return true;
    }
}
