package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.entertainment;

import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.smart.experiment.EnableFeatureComponentInPlayletSettings;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SeriesFeedFeatureComponentFactory implements IBaseListFragmentComponentFactory {
    public static SeriesFeedFeatureComponentFactory LJJIIJ() {
        return new SeriesFeedFeatureComponentFactory();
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
        return new EntertainmentFeedFeatureComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (Intrinsics.areEqual(feedParam.getEventType(), "playlet")) {
            Lazy lazy = EnableFeatureComponentInPlayletSettings.LIZ;
            if (((Boolean) EnableFeatureComponentInPlayletSettings.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
