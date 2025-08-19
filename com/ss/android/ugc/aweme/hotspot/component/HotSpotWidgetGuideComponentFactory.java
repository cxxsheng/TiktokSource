package com.ss.android.ugc.aweme.hotspot.component;

import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotWidgetHalfScreenGuideExperiment;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotWidgetSnackbarGuideExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HotSpotWidgetGuideComponentFactory implements IBaseListFragmentComponentFactory {
    public static volatile HotSpotWidgetGuideComponentFactory a;

    public static HotSpotWidgetGuideComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (HotSpotWidgetGuideComponentFactory.class) {
                if (a == null) {
                    a = new HotSpotWidgetGuideComponentFactory();
                }
            }
        }
        return a;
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
        return new HotSpotWidgetGuideComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!HotspotWidgetSnackbarGuideExperiment.LIZ() && ((Number) HotspotWidgetHalfScreenGuideExperiment.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        return Intrinsics.areEqual(feedParam.getEventType(), "homepage_trending");
    }
}
