package com.ss.android.ugc.aweme.poi.nearby.card;

import X.C03AM;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardViewHolderType;
import com.ss.android.ugc.aweme.feed.service.INearbyFeedTypeConfig;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes12.dex */
public final class PoiDetailCardFeedConfig implements INearbyFeedTypeConfig {
    public static PoiDetailCardFeedConfig LIZIZ() {
        return new PoiDetailCardFeedConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyFeedTypeConfig
    public final int getFeedType() {
        return 45;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyFeedTypeConfig
    public final NearbyLifeCardType getCardType() {
        return NearbyLifeCardType.LIFE_CARD_POI_DETAIL;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyFeedTypeConfig
    public final NearbyLifeCardViewHolderType getViewHolderType() {
        return NearbyLifeCardViewHolderType.VIEW_HOLDER_MUSIC;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyFeedTypeConfig
    public final QUIModule LIZ() {
        int iLIZ = C03AM.LIZ();
        if (iLIZ >= 4 && iLIZ <= 5) {
            return new PoiDetailCardPictureExpModule();
        }
        return new PoiDetailCardModule();
    }
}
