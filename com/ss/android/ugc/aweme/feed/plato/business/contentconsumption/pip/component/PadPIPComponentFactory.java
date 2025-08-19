package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component;

import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PadPIPExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.helper.PadPIPHelper;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PadPIPComponentFactory implements IBaseListFragmentComponentFactory {
    public static PadPIPComponentFactory LJJIIJ() {
        return new PadPIPComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PadPIPComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (((Number) PadPIPExperiment.LIZ.getValue()).intValue() == 0) {
            PadPIPHelper padPIPHelper = PadPIPHelper.LIZ;
            String eventType = feedParam.getEventType();
            padPIPHelper.getClass();
            AutoPlayExperiment.LIZ.getClass();
            if (AutoPlayExperiment.LIZIZ().LJIIJJI() != 1 || !Intrinsics.areEqual(eventType, "homepage_hot")) {
                return false;
            }
        }
        return true;
    }
}
