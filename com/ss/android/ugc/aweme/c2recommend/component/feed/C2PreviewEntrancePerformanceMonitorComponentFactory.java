package com.ss.android.ugc.aweme.c2recommend.component.feed;

import X.C793502wc;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewEntrancePerformanceExp;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class C2PreviewEntrancePerformanceMonitorComponentFactory implements IBaseListFragmentComponentFactory {
    public static C2PreviewEntrancePerformanceMonitorComponentFactory LJJIIJ() {
        return new C2PreviewEntrancePerformanceMonitorComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.c2recommend.component.feed.C2PreviewEntrancePerformanceMonitorComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C2PreviewEntrancePerformanceMonitorComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C793502wc c793502wc = C2PreviewEntrancePerformanceExp.LIZ;
        if (((C793502wc) C2PreviewEntrancePerformanceExp.LIZIZ.getValue()).LIZ() && Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot")) {
            return true;
        }
        return false;
    }
}
