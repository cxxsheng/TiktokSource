package com.ss.android.ugc.aweme.feed.older_guide;

import X.C1077610e2W;
import X.C2269641Dln;
import X.C2269651Dlo;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ComponentsForOlderGuideFactory implements IBaseListFragmentComponentFactory {
    public static ComponentsForOlderGuideFactory LJJIIJ() {
        return new ComponentsForOlderGuideFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.older_guide.ComponentsForOlderGuideFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new OlderGuideFeedComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!Intrinsics.areEqual("homepage_hot", feedParam.getEventType()) && !Intrinsics.areEqual("homepage_familiar", feedParam.getEventType())) {
            return false;
        }
        OlderGuideManager.LIZ.getClass();
        C2269651Dlo.LIZ.getClass();
        if (C2269651Dlo.LIZ() == 0) {
            C2269641Dln.LIZ.getClass();
            if (C2269641Dln.LIZ() == 0) {
                C1077610e2W.LIZ.getClass();
                if (C1077610e2W.LIZ() == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}
