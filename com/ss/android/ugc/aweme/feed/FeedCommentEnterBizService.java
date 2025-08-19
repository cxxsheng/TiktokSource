package com.ss.android.ugc.aweme.feed;

import X.C0UHY;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleScene;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes12.dex */
public final class FeedCommentEnterBizService implements FeedDecoupleService {
    public static volatile FeedCommentEnterBizService LIZ;

    public static FeedCommentEnterBizService LIZJ() {
        if (LIZ == null) {
            synchronized (FeedCommentEnterBizService.class) {
                if (LIZ == null) {
                    LIZ = new FeedCommentEnterBizService();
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
        return FeedDecoupleScene.FEED_COMMENT;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService
    public final QIPresenter LIZ() {
        return new FeedCommentEnterPresenter();
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService
    public final int priority() {
        return C0UHY.LIZ();
    }
}
