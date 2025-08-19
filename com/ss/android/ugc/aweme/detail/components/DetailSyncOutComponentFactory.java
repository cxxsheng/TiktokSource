package com.ss.android.ugc.aweme.detail.components;

import X.C19512111Fk;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitAB;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DetailSyncOutComponentFactory implements IBaseListFragmentComponentFactory {
    public static DetailSyncOutComponentFactory LJJIIJ() {
        return new DetailSyncOutComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.detail.components.DetailSyncOutComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DetailSyncOutComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (DetailDragExitAB.LJFF() && !C19512111Fk.LIZIZ.getProfileExperiment().LIZIZ()) {
            if (Intrinsics.areEqual(feedParam.getEventType(), "personal_homepage") || Intrinsics.areEqual(feedParam.getEventType(), "others_homepage")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
