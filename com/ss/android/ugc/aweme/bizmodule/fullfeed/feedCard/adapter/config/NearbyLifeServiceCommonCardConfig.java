package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.config;

import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class NearbyLifeServiceCommonCardConfig extends FeedTypeConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyLifeServiceCommonCardConfig(NearbyLifeCardType cardType, int i) {
        super(i, new ALambdaS907S0100000_23(cardType, 281), AFLambdaS353S0000000_1.get$arr$(85), AFLambdaS377S0000000_19.get$arr$(289));
        Intrinsics.checkNotNullParameter(cardType, "cardType");
    }
}
