package com.ss.android.ugc.aweme.poi.nearby.card;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardViewHolderType;
import com.ss.android.ugc.aweme.feed.service.INearbyFeedTypeConfig;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes12.dex */
public final class PoiDetailCardVideoFeedConfig implements INearbyFeedTypeConfig {
    public static PoiDetailCardVideoFeedConfig LIZIZ() {
        return new PoiDetailCardVideoFeedConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyFeedTypeConfig
    public final int getFeedType() {
        return 61;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyFeedTypeConfig
    public final NearbyLifeCardType getCardType() {
        return NearbyLifeCardType.LIFE_CARD_POI_DETAIL;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyFeedTypeConfig
    public final NearbyLifeCardViewHolderType getViewHolderType() {
        return NearbyLifeCardViewHolderType.VIEW_HOLDER_VIDEO;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyFeedTypeConfig
    public final QUIModule LIZ() {
        return new PoiDetailCardVideoModule();
    }
}
