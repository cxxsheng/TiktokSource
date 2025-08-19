package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentComponentFactory;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentBottomBarComponentFactory extends BaseMomentComponentFactory {
    public static MomentBottomBarComponentFactory LJJIIJ() {
        return new MomentBottomBarComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentComponentFactory, com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.closefriends.moment3.feed.component.MomentBottomSnackBarComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MomentBottomSnackBarComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentComponentFactory, com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (super.LIZ(feedParam) && !FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
            return true;
        }
        return false;
    }
}
