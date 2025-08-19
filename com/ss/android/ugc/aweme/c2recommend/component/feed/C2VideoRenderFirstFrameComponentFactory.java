package com.ss.android.ugc.aweme.c2recommend.component.feed;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class C2VideoRenderFirstFrameComponentFactory implements IBaseListFragmentComponentFactory {
    public static C2VideoRenderFirstFrameComponentFactory LJJIIJ() {
        return new C2VideoRenderFirstFrameComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.c2feed.component.C2VideoRenderFirstFrameComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C2VideoRenderFirstFrameComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!SearchEntranceService.INSTANCE.getSearchC2VariableCollector().isEnable()) {
            return false;
        }
        if (!Intrinsics.areEqual(feedParam.getEventType(), "homepage_square") && !Intrinsics.areEqual(feedParam.getEventType(), "homepage_hangout")) {
            return false;
        }
        return true;
    }
}
