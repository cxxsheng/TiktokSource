package com.ss.android.ugc.aweme.commerce.sdk.shop.follow;

import X.AbstractC1676830td0;
import X.C793302wa;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECStoreCardComponentFactory implements IAlienCardComponentFactory {
    public static ECStoreCardComponentFactory LIZJ() {
        return new ECStoreCardComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_START;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.ECOM_STORE_MOMENT;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final AbstractC1676830td0 LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ECStoreCardLifeComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        C793302wa c793302wa;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!Intrinsics.areEqual(feedParam.getEventType(), "homepage_follow") || (c793302wa = (C793302wa) ECStoreMomentCardShowAB.LIZ.getValue()) == null || (numLIZ = c793302wa.LIZ()) == null || numLIZ.intValue() <= 0) {
            return false;
        }
        return true;
    }
}
