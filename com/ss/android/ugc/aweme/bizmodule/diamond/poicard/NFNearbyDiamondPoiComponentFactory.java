package com.ss.android.ugc.aweme.bizmodule.diamond.poicard;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NFNearbyDiamondPoiComponentFactory implements IBaseListFragmentComponentFactory {
    public static volatile NFNearbyDiamondPoiComponentFactory a;

    public static NFNearbyDiamondPoiComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (NFNearbyDiamondPoiComponentFactory.class) {
                if (a == null) {
                    a = new NFNearbyDiamondPoiComponentFactory();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.bizmodule.diamond.poicard.NFNearbyDiamondPoiComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return Intrinsics.areEqual(feedParam.getEventType(), "homepage_fresh");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NFNearbyDiamondPoiComponent(context);
    }
}
