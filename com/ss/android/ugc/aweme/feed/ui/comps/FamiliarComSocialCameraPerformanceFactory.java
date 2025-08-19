package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C2252381Cz3;
import X.C785902vO;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarComSocialCameraPerformanceFactory implements IBaseListFragmentComponentFactory {
    public static FamiliarComSocialCameraPerformanceFactory LJJIIJ() {
        return new FamiliarComSocialCameraPerformanceFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.ui.comps.FamiliarComSocialCameraPerformance";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FamiliarComSocialCameraPerformance(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (C785902vO.LIZ(feedParam) && FamiliarTabService.INSTANCE.baseService().LLILZIL()) {
            C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
            if (c2252381Cz3.LIZIZ().LJFF() || c2252381Cz3.LIZIZ().LJIIIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
