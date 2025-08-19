package com.ss.android.ugc.aweme.im.incentive;

import X.C0UHY;
import X.C1855800yHf;
import X.C1855950yHu;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleScene;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService;
import com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.settings.IMShareIncentiveTaskSettings;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes31.dex */
public final class IncentiveShareService implements FeedDecoupleService {
    public static volatile IncentiveShareService LIZ;

    public static IncentiveShareService LIZJ() {
        if (LIZ == null) {
            synchronized (IncentiveShareService.class) {
                if (LIZ == null) {
                    LIZ = new IncentiveShareService();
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
        if (((C1855950yHu) IMShareIncentiveTaskSettings.LIZIZ.getValue()).LIZ() && C1855800yHf.LIZIZ.LJ()) {
            return new IMIncentiveShareIconPresenter();
        }
        return null;
    }
}
