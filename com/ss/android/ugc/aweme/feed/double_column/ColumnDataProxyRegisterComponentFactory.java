package com.ss.android.ugc.aweme.feed.double_column;

import X.C1231970i3U;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.double_column.experiment.DoubleColumnEntranceExperiment;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.DummyFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ColumnDataProxyRegisterComponentFactory implements IBaseListFragmentComponentFactory {
    public static ColumnDataProxyRegisterComponentFactory LJJIIJ() {
        return new ColumnDataProxyRegisterComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.double_column.ColumnDataProxyRegisterComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof C1231970i3U)) {
            return new DummyFeedComponent(context);
        }
        return new ColumnDataProxyRegisterComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot") || (((Number) DoubleColumnEntranceExperiment.LIZ.getValue()).intValue() & 1) != 1 || ComplianceServiceProvider.businessService().isGuestMode()) {
            return false;
        }
        return true;
    }
}
