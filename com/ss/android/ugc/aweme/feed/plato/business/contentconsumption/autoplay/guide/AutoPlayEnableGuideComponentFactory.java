package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.guide;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.data.AutoPlayRepo;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AutoPlayEnableGuideComponentFactory implements IBaseListFragmentComponentFactory {
    public static AutoPlayEnableGuideComponentFactory LJJIIJ() {
        return new AutoPlayEnableGuideComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayEnableGuideComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AutoPlayEnableGuideComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot") || ComplianceServiceProvider.businessService().isGuestMode()) {
            return false;
        }
        AutoPlayExperiment.LIZ.getClass();
        if (AutoPlayExperiment.LJFF() && !AutoPlayRepo.LIZ("auto_play_enable_guide_key")) {
            z = true;
        } else {
            z = false;
        }
        if (AutoPlayExperiment.LIZ() && !AutoPlayRepo.LIZ("ap_had_opened") && AutoPlayRepo.LIZIZ().getInt("ap_guide_close_times", 0) < 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }
}
