package com.ss.android.ugc.aweme.c2recommend.refreshopt.guide;

import X.C2389041IXj;
import X.C854460XXd;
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
public final class FeedLongPressHomepageRefreshComponentFactory implements IBaseListFragmentComponentFactory {
    public static FeedLongPressHomepageRefreshComponentFactory LJJIIJ() {
        return new FeedLongPressHomepageRefreshComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedLongPressHomepageRefreshComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FeedLongPressHomepageRefreshComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        C2389041IXj c2389041IXjLIZIZ;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null || !Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot") || !(topActivity instanceof IMainActivity) || !((Boolean) C2RefreshOptExp.LJI.getValue()).booleanValue() || !C854460XXd.LIZIZ.LJ()) {
            return false;
        }
        C2RecommendPreRenderAb.LIZ.getClass();
        if (!C2RecommendPreRenderAb.LIZ() || (c2389041IXjLIZIZ = C2RefreshOptExp.LIZIZ()) == null || c2389041IXjLIZIZ.LJFF() <= 0) {
            return false;
        }
        return true;
    }
}
