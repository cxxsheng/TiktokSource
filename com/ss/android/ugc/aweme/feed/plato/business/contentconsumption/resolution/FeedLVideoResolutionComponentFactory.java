package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.experiment.PadLVideoResolutionExperiment;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedLVideoResolutionComponentFactory implements IBaseListFragmentComponentFactory {
    public static FeedLVideoResolutionComponentFactory LJJIIJ() {
        return new FeedLVideoResolutionComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedLVideoResolutionComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FeedLVideoResolutionComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && ((Boolean) PadLVideoResolutionExperiment.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
