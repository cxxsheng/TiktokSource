package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentComponentFactory;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentCardPositionComponentFactory extends BaseMomentComponentFactory {
    public static MomentCardPositionComponentFactory LJJIIJ() {
        return new MomentCardPositionComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentComponentFactory, com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.closefriends.moment3.feed.component.MomentCardPositionComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentComponentFactory, com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        super.LIZ(feedParam);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MomentCardPositionComponent(context);
    }
}
