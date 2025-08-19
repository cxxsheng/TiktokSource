package com.ss.android.ugc.aweme.live.feedpage;

import X.C084800Dj;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LiveMovePullStreamComponentFactory implements IBaseListFragmentComponentFactory {
    public static LiveMovePullStreamComponentFactory LJJIIJ() {
        return new LiveMovePullStreamComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.live.feedpage.LiveMovePullStreamComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LiveTouchPullStreamComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        boolean z = C084800Dj.LIZ;
        if (C084800Dj.LIZ) {
            if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot") || Intrinsics.areEqual(feedParam.getEventType(), "homepage_follow") || Intrinsics.areEqual(feedParam.getEventType(), "homepage_fresh")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
