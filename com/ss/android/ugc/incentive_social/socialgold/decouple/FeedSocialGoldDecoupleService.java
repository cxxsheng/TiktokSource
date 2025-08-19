package com.ss.android.ugc.incentive_social.socialgold.decouple;

import X.C0UHY;
import X.C21613019bR;
import com.bytedance.android.uicomponent.FlavorUtils;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleScene;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes40.dex */
public final class FeedSocialGoldDecoupleService implements FeedDecoupleService {
    public static volatile FeedSocialGoldDecoupleService LIZ;

    public static FeedSocialGoldDecoupleService LIZJ() {
        if (LIZ == null) {
            synchronized (FeedSocialGoldDecoupleService.class) {
                if (LIZ == null) {
                    LIZ = new FeedSocialGoldDecoupleService();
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
        if (FlavorUtils.Companion.isDylite() && ((Boolean) FeedSocialGoldDecoupleSettings.LIZ.getValue()).booleanValue()) {
            return new C21613019bR();
        }
        return null;
    }
}
