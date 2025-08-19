package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.contact;

import X.C1349370l6q;
import X.C787702vg;
import X.C938403et;
import android.view.View;
import com.ss.android.ugc.aweme.bigcard.viewholder.FeedCardPagerHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ContactPermissionCardHolderExt implements FeedConfigExt {
    public static ContactPermissionCardHolderExt LJJIIJ() {
        return new ContactPermissionCardHolderExt();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final int getFeedType() {
        return 99;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final Function1<C938403et, View> LJI() {
        return AFLambdaS391S0000000_33.get$arr$(97);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final void LJIL(FeedRootModuleConfig feedConfig) {
        Intrinsics.checkNotNullParameter(feedConfig, "feedConfig");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final IFeedViewHolder createViewHolder(VideoViewHolderProducerParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedCardPagerHolder feedCardPagerHolderLJFF = C1349370l6q.LIZ().LJFF(it);
        Intrinsics.checkNotNullExpressionValue(feedCardPagerHolderLJFF, "createContactPermissionCardViewHolder(...)");
        return feedCardPagerHolderLJFF;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final boolean LJII(TypeParams typeParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        if (aweme.getAwemeType() == 4010) {
            return true;
        }
        return false;
    }
}
