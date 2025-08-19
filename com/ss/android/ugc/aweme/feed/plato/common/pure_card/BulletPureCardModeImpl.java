package com.ss.android.ugc.aweme.feed.plato.common.pure_card;

import X.C787702vg;
import X.C8232033j;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BulletPureCardModeImpl implements PureCardModeContributor {
    public static volatile BulletPureCardModeImpl a;

    public static BulletPureCardModeImpl LJJIIJ() {
        if (a == null) {
            synchronized (BulletPureCardModeImpl.class) {
                if (a == null) {
                    a = new BulletPureCardModeImpl();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.pure_card.PureCardModeContributor
    public final C8232033j wd(Aweme aweme) {
        boolean disableVerticalScroll;
        FeedEventCardClientData feedEventCardClientData;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C8232033j c8232033j = new C8232033j();
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        if (feedEventCardInfo != null && (feedEventCardClientData = feedEventCardInfo.clientData) != null) {
            disableVerticalScroll = feedEventCardClientData.getDisableVerticalScroll();
        } else {
            disableVerticalScroll = false;
        }
        c8232033j.LIZ = disableVerticalScroll;
        c8232033j.LIZIZ = true;
        return c8232033j;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.pure_card.PureCardModeContributor
    public final boolean vd(Aweme aweme, FeedParam feedParam) {
        FeedEventCardClientData feedEventCardClientData;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        if (feedEventCardInfo != null && (feedEventCardClientData = feedEventCardInfo.clientData) != null && Intrinsics.areEqual(feedEventCardClientData.getCellMode(), "pure")) {
            return true;
        }
        return false;
    }
}
