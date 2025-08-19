package com.ss.android.ugc.pendant_base.safe_zone;

import X.InterfaceC1659530tB6;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PendantSafeZoneComponentFactory implements IBaseListFragmentComponentFactory {
    public static PendantSafeZoneComponentFactory LJJIIJ() {
        return new PendantSafeZoneComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.pendant_base.drag_fold.PendantSafeZoneComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PendantSafeZoneFeedComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (TextUtils.equals(feedParam.getEventType(), "homepage_ecom_merge") && PendantConfigImpl.LIZ().isGiftPendantEnable()) {
            return false;
        }
        return true;
    }
}
