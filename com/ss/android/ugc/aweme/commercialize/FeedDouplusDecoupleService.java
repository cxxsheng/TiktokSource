package com.ss.android.ugc.aweme.commercialize;

import X.C0UHY;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleScene;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes12.dex */
public final class FeedDouplusDecoupleService implements FeedDecoupleService {
    public static volatile FeedDouplusDecoupleService LIZ;

    public static FeedDouplusDecoupleService LIZJ() {
        if (LIZ == null) {
            synchronized (FeedDouplusDecoupleService.class) {
                if (LIZ == null) {
                    LIZ = new FeedDouplusDecoupleService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService
    public final FeedDecoupleScene scene() {
        return FeedDecoupleScene.FEED_SHARE;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService
    public final QIPresenter LIZ() {
        return new FeedDouPlusPresenter();
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService
    public final int priority() {
        return C0UHY.LIZ();
    }
}
