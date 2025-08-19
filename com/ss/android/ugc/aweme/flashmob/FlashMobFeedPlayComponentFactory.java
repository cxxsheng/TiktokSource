package com.ss.android.ugc.aweme.flashmob;

import X.C216900lo;
import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.setting.FlashMobDefaultFullScreenPage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FlashMobFeedPlayComponentFactory implements IBaseListFragmentComponentFactory {
    public static volatile FlashMobFeedPlayComponentFactory a;

    public static FlashMobFeedPlayComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (FlashMobFeedPlayComponentFactory.class) {
                if (a == null) {
                    a = new FlashMobFeedPlayComponentFactory();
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
        return new FlashMobFeedPlayComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (FlashMobDefaultFullScreenPage.enable()) {
            boolean z = C216900lo.LIZ;
            if (C216900lo.LIZ) {
                return true;
            }
            return false;
        }
        return false;
    }
}
