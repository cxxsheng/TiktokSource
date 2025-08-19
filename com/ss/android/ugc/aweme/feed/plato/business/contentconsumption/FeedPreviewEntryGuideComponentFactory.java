package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption;

import X.C787702vg;
import X.C789102vu;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedTopRecEntryReversedExp;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedPreviewEntryGuideComponentFactory implements IBaseListFragmentComponentFactory {
    public static FeedPreviewEntryGuideComponentFactory LJJIIJ() {
        return new FeedPreviewEntryGuideComponentFactory();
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
        return new FeedPreviewEntryGuideComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        C789102vu c789102vu;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot") || (c789102vu = (C789102vu) C2FeedTopRecEntryReversedExp.LIZ.getValue()) == null || !c789102vu.LIZIZ()) {
            return false;
        }
        return true;
    }
}
