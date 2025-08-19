package com.ss.android.ugc.aweme.profile;

import X.C797102xC;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FrequentlyVisitedListUnreadProfilePostFeedComponentFactory implements IBaseListFragmentComponentFactory {
    public static FrequentlyVisitedListUnreadProfilePostFeedComponentFactory LJJIIJ() {
        return new FrequentlyVisitedListUnreadProfilePostFeedComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.profile.FrequentlyVisitedListUnreadProfilePostFeedComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrequentlyVisitedListUnreadProfilePostFeedComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        boolean z;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if ((Intrinsics.areEqual("frequently_visited_user_page", feedParam.getPreviousPage()) || Intrinsics.areEqual("personal_center", feedParam.getPreviousPage())) && Intrinsics.areEqual(feedParam.getFrom(), "from_profile_other")) {
            z = true;
        } else {
            z = false;
        }
        if ((C797102xC.LIZ == 0 || !z) && (!Intrinsics.areEqual(feedParam.getPreviousPage(), "homepage_frequent") || !Intrinsics.areEqual(feedParam.getFrom(), "from_profile_other"))) {
            return false;
        }
        return true;
    }
}
