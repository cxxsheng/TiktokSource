package com.ss.android.ugc.aweme.bizmodule.common.tabnotice.topguide;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RecommendCardDynamicInfo {

    @SerializedName("dynamic_info")
    public final NearbyC2DynamicCard c2DynamicCard;

    public final RecommendCardDynamicInfo copy(NearbyC2DynamicCard nearbyC2DynamicCard) {
        return new RecommendCardDynamicInfo(nearbyC2DynamicCard);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RecommendCardDynamicInfo) && Intrinsics.areEqual(this.c2DynamicCard, ((RecommendCardDynamicInfo) obj).c2DynamicCard);
    }

    public int hashCode() {
        NearbyC2DynamicCard nearbyC2DynamicCard = this.c2DynamicCard;
        if (nearbyC2DynamicCard == null) {
            return 0;
        }
        return nearbyC2DynamicCard.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendCardDynamicInfo(c2DynamicCard=");
        sb.append(this.c2DynamicCard);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final NearbyC2DynamicCard getC2DynamicCard() {
        return this.c2DynamicCard;
    }

    public RecommendCardDynamicInfo() {
        this(null);
    }

    public RecommendCardDynamicInfo(NearbyC2DynamicCard nearbyC2DynamicCard) {
        this.c2DynamicCard = nearbyC2DynamicCard;
    }
}
