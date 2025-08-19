package com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.feed;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DetailShareBackFlowHintExtension implements IBaseListFragmentComponentFactory {
    public static DetailShareBackFlowHintExtension LJJIIJ() {
        return new DetailShareBackFlowHintExtension();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "DetailShareBackFlowHintExtension";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FeedShareBackFlowHintComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (Intrinsics.areEqual(feedParam.getEnterMethodValue(), "click") && Intrinsics.areEqual(feedParam.getEventType(), "link")) {
            return true;
        }
        return false;
    }
}
