package com.ss.android.ugc.aweme.ad.service;

import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.ad.feed.bottombar.FeedBottomActivityBarModule;
import com.ss.android.ugc.aweme.ad.feed.bottombar.FeedBottomSearchBarModule;
import com.ss.android.ugc.aweme.commercialize.service.IAdFeedBottomBarService;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes40.dex */
public final class AdFeedBottomBarService implements IAdFeedBottomBarService {
    public static volatile AdFeedBottomBarService LIZ;

    public static AdFeedBottomBarService LIZJ() {
        if (LIZ == null) {
            synchronized (AdFeedBottomBarService.class) {
                if (LIZ == null) {
                    LIZ = new AdFeedBottomBarService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdFeedBottomBarService
    public final QUIModule LIZ() {
        return (QUIModule) NunkiKt.LJ(new FeedBottomActivityBarModule(), "FeedBottomActivityBarModule");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdFeedBottomBarService
    public final QUIModule LIZIZ() {
        return (QUIModule) NunkiKt.LJ(new FeedBottomSearchBarModule(), "FeedBottomSearchBarModule");
    }
}
