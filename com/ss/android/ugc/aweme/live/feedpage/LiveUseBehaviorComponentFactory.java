package com.ss.android.ugc.aweme.live.feedpage;

import X.C084600Dh;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LiveUseBehaviorComponentFactory implements IBaseListFragmentComponentFactory {
    public static LiveUseBehaviorComponentFactory LJJIIJ() {
        return new LiveUseBehaviorComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.live.feedpage.LiveUseBehaviorComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LiveUseBehaviorComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        boolean z = C084600Dh.LIZ;
        if (C084600Dh.LIZ) {
            if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot") || Intrinsics.areEqual(feedParam.getEventType(), "homepage_follow") || Intrinsics.areEqual(feedParam.getEventType(), "homepage_fresh")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
