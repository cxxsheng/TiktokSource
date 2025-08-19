package com.bytedance.locallife.aweme.groupon.ai;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyClientAiBusiness {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyClientAiBusiness[] $VALUES;
    public static final NearbyClientAiBusiness FEATURE_CENTER;
    public static final NearbyClientAiBusiness FEED_BUTTON;
    public static final NearbyClientAiBusiness GROUPON_FEED_REFRESH;
    public static final NearbyClientAiBusiness POI_FEED_CARD_PRELOAD_GALILEO;
    public static final NearbyClientAiBusiness POI_FEED_PRODUCT_CARD_PRELOAD_GALILEO;
    public final String businessName;

    public static EnumEntries<NearbyClientAiBusiness> getEntries() {
        return $ENTRIES;
    }

    public final String getBusinessName() {
        return this.businessName;
    }

    public static NearbyClientAiBusiness[] values() {
        return (NearbyClientAiBusiness[]) $VALUES.clone();
    }

    static {
        NearbyClientAiBusiness nearbyClientAiBusiness = new NearbyClientAiBusiness("FEED_BUTTON", 0, "life_feed_button");
        FEED_BUTTON = nearbyClientAiBusiness;
        NearbyClientAiBusiness nearbyClientAiBusiness2 = new NearbyClientAiBusiness("FEATURE_CENTER", 1, "life_feature_center");
        FEATURE_CENTER = nearbyClientAiBusiness2;
        NearbyClientAiBusiness nearbyClientAiBusiness3 = new NearbyClientAiBusiness("GROUPON_FEED_REFRESH", 2, "groupon_feed_refresh");
        GROUPON_FEED_REFRESH = nearbyClientAiBusiness3;
        NearbyClientAiBusiness nearbyClientAiBusiness4 = new NearbyClientAiBusiness("POI_FEED_CARD_PRELOAD_GALILEO", 3, "poi_feed_card_preload_galileo");
        POI_FEED_CARD_PRELOAD_GALILEO = nearbyClientAiBusiness4;
        NearbyClientAiBusiness nearbyClientAiBusiness5 = new NearbyClientAiBusiness("POI_FEED_PRODUCT_CARD_PRELOAD_GALILEO", 4, "poi_feed_product_card_preload_galileo");
        POI_FEED_PRODUCT_CARD_PRELOAD_GALILEO = nearbyClientAiBusiness5;
        NearbyClientAiBusiness[] nearbyClientAiBusinessArr = {nearbyClientAiBusiness, nearbyClientAiBusiness2, nearbyClientAiBusiness3, nearbyClientAiBusiness4, nearbyClientAiBusiness5};
        $VALUES = nearbyClientAiBusinessArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyClientAiBusinessArr);
    }

    public static NearbyClientAiBusiness valueOf(String str) {
        return (NearbyClientAiBusiness) Enum.valueOf(NearbyClientAiBusiness.class, str);
    }

    public NearbyClientAiBusiness(String str, int i, String str2) {
        this.businessName = str2;
    }
}
