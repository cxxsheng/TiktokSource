package com.ss.android.ugc.aweme.feed.struct;

import X.C1005240c9n;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LifeMallMessageStruct {
    public static final C1005240c9n Companion = new Object() { // from class: X.0c9n
    };

    @SerializedName("action")
    public int action;

    @SerializedName("expiration")
    public long expireTimeS;

    @SerializedName("feed_mall_card")
    public Aweme feedMallCardAweme;

    @SerializedName("nearby_tab_bubble")
    public NearbyBubbleStruct nearbyTabBubble;

    @SerializedName("poi_id")
    public String poiId;

    public final LifeMallMessageStruct copy(String str, int i, long j, NearbyBubbleStruct nearbyBubbleStruct, Aweme aweme) {
        return new LifeMallMessageStruct(str, i, j, nearbyBubbleStruct, aweme);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeMallMessageStruct)) {
            return false;
        }
        LifeMallMessageStruct lifeMallMessageStruct = (LifeMallMessageStruct) obj;
        return Intrinsics.areEqual(this.poiId, lifeMallMessageStruct.poiId) && this.action == lifeMallMessageStruct.action && this.expireTimeS == lifeMallMessageStruct.expireTimeS && Intrinsics.areEqual(this.nearbyTabBubble, lifeMallMessageStruct.nearbyTabBubble) && Intrinsics.areEqual(this.feedMallCardAweme, lifeMallMessageStruct.feedMallCardAweme);
    }

    public int hashCode() {
        String str = this.poiId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.action) * 31;
        long j = this.expireTimeS;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        NearbyBubbleStruct nearbyBubbleStruct = this.nearbyTabBubble;
        int iHashCode2 = (i + (nearbyBubbleStruct == null ? 0 : nearbyBubbleStruct.hashCode())) * 31;
        Aweme aweme = this.feedMallCardAweme;
        return iHashCode2 + (aweme != null ? aweme.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeMallMessageStruct(poiId=");
        sb.append(this.poiId);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", expireTimeS=");
        sb.append(this.expireTimeS);
        sb.append(", nearbyTabBubble=");
        sb.append(this.nearbyTabBubble);
        sb.append(", feedMallCardAweme=");
        sb.append(this.feedMallCardAweme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAction() {
        return this.action;
    }

    public final long getExpireTimeS() {
        return this.expireTimeS;
    }

    public final Aweme getFeedMallCardAweme() {
        return this.feedMallCardAweme;
    }

    public final NearbyBubbleStruct getNearbyTabBubble() {
        return this.nearbyTabBubble;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final long getExpireTimeMs() {
        return this.expireTimeS * 1000;
    }

    public LifeMallMessageStruct() {
        this(null, 0, 0L, null, null);
    }

    public final void setAction(int i) {
        this.action = i;
    }

    public final void setExpireTimeS(long j) {
        this.expireTimeS = j;
    }

    public final void setFeedMallCardAweme(Aweme aweme) {
        this.feedMallCardAweme = aweme;
    }

    public final void setNearbyTabBubble(NearbyBubbleStruct nearbyBubbleStruct) {
        this.nearbyTabBubble = nearbyBubbleStruct;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public LifeMallMessageStruct(String str, int i, long j, NearbyBubbleStruct nearbyBubbleStruct, Aweme aweme) {
        this.poiId = str;
        this.action = i;
        this.expireTimeS = j;
        this.nearbyTabBubble = nearbyBubbleStruct;
        this.feedMallCardAweme = aweme;
    }
}
