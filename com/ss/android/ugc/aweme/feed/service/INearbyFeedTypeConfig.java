package com.ss.android.ugc.aweme.feed.service;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardViewHolderType;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes17.dex */
public interface INearbyFeedTypeConfig {
    QUIModule LIZ();

    NearbyLifeCardType getCardType();

    int getFeedType();

    NearbyLifeCardViewHolderType getViewHolderType();
}
