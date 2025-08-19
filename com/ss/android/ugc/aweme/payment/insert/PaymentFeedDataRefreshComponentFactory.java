package com.ss.android.ugc.aweme.payment.insert;

import X.C787702vg;
import X.C791302wG;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.exp.PlayletInsertAdStrategyExp;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PaymentFeedDataRefreshComponentFactory implements IBaseListFragmentComponentFactory {
    public static PaymentFeedDataRefreshComponentFactory LJJIIJ() {
        return new PaymentFeedDataRefreshComponentFactory();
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
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PlayletInnerInsertAdComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C791302wG c791302wG = (C791302wG) PlayletInsertAdStrategyExp.LIZIZ.getValue();
        if (c791302wG != null && c791302wG.LIZ() && Intrinsics.areEqual(feedParam.getEventType(), "playlet")) {
            return true;
        }
        return false;
    }
}
