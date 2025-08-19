package com.ss.android.ugc.aweme.hotspot.component;

import X.C787702vg;
import X.C793102wY;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelPinTopAB;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HotSpotPinTopComponentFactory implements IBaseListFragmentComponentFactory {
    public static volatile HotSpotPinTopComponentFactory a;

    public static HotSpotPinTopComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (HotSpotPinTopComponentFactory.class) {
                if (a == null) {
                    a = new HotSpotPinTopComponentFactory();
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
        return new HotSpotPinTopComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C793102wY c793102wY = (C793102wY) HotSpotChannelPinTopAB.LIZIZ.getValue();
        if (c793102wY == null || c793102wY.LIZIZ() != 1) {
            return false;
        }
        return Intrinsics.areEqual(feedParam.getEventType(), "homepage_trending");
    }
}
