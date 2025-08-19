package com.ss.android.ugc.aweme.payment.adcharge;

import X.C787702vg;
import X.C817540VvR;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesInnerFirstFrameOptimizeExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LVideoADChargeFeedComponentFactory implements IBaseListFragmentComponentFactory {
    public static LVideoADChargeFeedComponentFactory LJJIIJ() {
        return new LVideoADChargeFeedComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C817540VvR c817540VvR = SeriesInnerFirstFrameOptimizeExperiment.LIZ;
        return SeriesInnerFirstFrameOptimizeExperiment.LIZIZ(feedParam.getEventType());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LVideoADChargeFeedComponent(context);
    }
}
