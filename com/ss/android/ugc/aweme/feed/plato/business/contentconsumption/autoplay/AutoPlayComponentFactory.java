package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay;

import X.C1351450lAC;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayOptExperiment;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AutoPlayComponentFactory implements IBaseListFragmentComponentFactory {
    public static final /* synthetic */ int a = 0;

    public static AutoPlayComponentFactory LJJIIJ() {
        return new AutoPlayComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AutoPlayComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        String eventType = feedParam.getEventType();
        AutoPlayOptExperiment.LIZ();
        AutoPlayExperiment.LIZ.getClass();
        if (!AutoPlayExperiment.LIZJ()) {
            if ((Intrinsics.areEqual(eventType, "homepage_hot") || C1351450lAC.LIZ(feedParam)) && !ComplianceServiceProvider.businessService().isGuestMode()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
