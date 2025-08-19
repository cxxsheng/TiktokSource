package com.ss.android.ugc.aweme.feed.struct;

import X.C1005840cAl;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedShopPoiMessageStruct {
    public static final C1005840cAl Companion = new Object() { // from class: X.0cAl
    };

    @SerializedName("action")
    public int action;

    @SerializedName("expiration")
    public long expiration;

    @SerializedName("feed_shop_card")
    public Aweme feedShopCardAweme;

    @SerializedName("poi_id")
    public String poiId;

    private final long component3() {
        return this.expiration;
    }

    public final FeedShopPoiMessageStruct copy(String str, int i, long j, Aweme aweme) {
        return new FeedShopPoiMessageStruct(str, i, j, aweme);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedShopPoiMessageStruct)) {
            return false;
        }
        FeedShopPoiMessageStruct feedShopPoiMessageStruct = (FeedShopPoiMessageStruct) obj;
        return Intrinsics.areEqual(this.poiId, feedShopPoiMessageStruct.poiId) && this.action == feedShopPoiMessageStruct.action && this.expiration == feedShopPoiMessageStruct.expiration && Intrinsics.areEqual(this.feedShopCardAweme, feedShopPoiMessageStruct.feedShopCardAweme);
    }

    public int hashCode() {
        String str = this.poiId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.action) * 31;
        long j = this.expiration;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Aweme aweme = this.feedShopCardAweme;
        return i + (aweme != null ? aweme.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedShopPoiMessageStruct(poiId=");
        sb.append(this.poiId);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", expiration=");
        sb.append(this.expiration);
        sb.append(", feedShopCardAweme=");
        sb.append(this.feedShopCardAweme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAction() {
        return this.action;
    }

    public final Aweme getFeedShopCardAweme() {
        return this.feedShopCardAweme;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final long getExpireTimeMs() {
        return this.expiration * 1000;
    }

    public FeedShopPoiMessageStruct() {
        this(null, 0, 0L, null);
    }

    public final void setAction(int i) {
        this.action = i;
    }

    public final void setFeedShopCardAweme(Aweme aweme) {
        this.feedShopCardAweme = aweme;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public FeedShopPoiMessageStruct(String str, int i, long j, Aweme aweme) {
        this.poiId = str;
        this.action = i;
        this.expiration = j;
        this.feedShopCardAweme = aweme;
    }
}
