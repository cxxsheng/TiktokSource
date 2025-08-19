package com.ss.android.ugc.aweme.share_fission.decouple;

import X.C0UHY;
import X.C1350630l8s;
import com.bytedance.android.uicomponent.FlavorUtils;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleScene;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes40.dex */
public final class FeedShareFissionDecoupleService implements FeedDecoupleService {
    public static volatile FeedShareFissionDecoupleService LIZ;

    public static FeedShareFissionDecoupleService LIZJ() {
        if (LIZ == null) {
            synchronized (FeedShareFissionDecoupleService.class) {
                if (LIZ == null) {
                    LIZ = new FeedShareFissionDecoupleService();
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
        if (FlavorUtils.Companion.isDylite() && ((Boolean) FeedShareFissionDecoupleSettings.LIZ.getValue()).booleanValue()) {
            return new C1350630l8s();
        }
        return null;
    }
}
