package com.ss.android.ugc.campaign.coin.task.share.decouple;

import X.C0UHY;
import X.C21607519aY;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleScene;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes12.dex */
public final class FeedShareCoinDecoupleService implements FeedDecoupleService {
    public static volatile FeedShareCoinDecoupleService LIZ;

    public static FeedShareCoinDecoupleService LIZJ() {
        if (LIZ == null) {
            synchronized (FeedShareCoinDecoupleService.class) {
                if (LIZ == null) {
                    LIZ = new FeedShareCoinDecoupleService();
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
    public final int priority() {
        return C0UHY.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService
    public final QIPresenter LIZ() {
        if (((Boolean) FeedShareCoinDecoupleSettings.LIZ.getValue()).booleanValue()) {
            return new C21607519aY();
        }
        return null;
    }
}
