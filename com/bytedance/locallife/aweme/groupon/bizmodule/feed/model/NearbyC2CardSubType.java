package com.bytedance.locallife.aweme.groupon.bizmodule.feed.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyC2CardSubType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyC2CardSubType[] $VALUES;
    public static final NearbyC2CardSubType DiamondGuideTipCard;
    public static final NearbyC2CardSubType DiamondLynxCard;
    public static final NearbyC2CardSubType FeedLiveCard;
    public static final NearbyC2CardSubType FeedLynxCard;
    public static final NearbyC2CardSubType FeedTabType;
    public static final NearbyC2CardSubType FeedVideoCard;
    public final String subType;

    public static EnumEntries<NearbyC2CardSubType> getEntries() {
        return $ENTRIES;
    }

    public final String getSubType() {
        return this.subType;
    }

    public static NearbyC2CardSubType[] values() {
        return (NearbyC2CardSubType[]) $VALUES.clone();
    }

    static {
        NearbyC2CardSubType nearbyC2CardSubType = new NearbyC2CardSubType("DiamondLynxCard", 0, "diamond_lynx_card");
        DiamondLynxCard = nearbyC2CardSubType;
        NearbyC2CardSubType nearbyC2CardSubType2 = new NearbyC2CardSubType("DiamondGuideTipCard", 1, "diamond_guide_tip_card");
        DiamondGuideTipCard = nearbyC2CardSubType2;
        NearbyC2CardSubType nearbyC2CardSubType3 = new NearbyC2CardSubType("FeedVideoCard", 2, "feed_video_card");
        FeedVideoCard = nearbyC2CardSubType3;
        NearbyC2CardSubType nearbyC2CardSubType4 = new NearbyC2CardSubType("FeedLiveCard", 3, "feed_live_card");
        FeedLiveCard = nearbyC2CardSubType4;
        NearbyC2CardSubType nearbyC2CardSubType5 = new NearbyC2CardSubType("FeedLynxCard", 4, "feed_lynx_card");
        FeedLynxCard = nearbyC2CardSubType5;
        NearbyC2CardSubType nearbyC2CardSubType6 = new NearbyC2CardSubType("FeedTabType", 5, "life_mall_feed_tab");
        FeedTabType = nearbyC2CardSubType6;
        NearbyC2CardSubType[] nearbyC2CardSubTypeArr = {nearbyC2CardSubType, nearbyC2CardSubType2, nearbyC2CardSubType3, nearbyC2CardSubType4, nearbyC2CardSubType5, nearbyC2CardSubType6};
        $VALUES = nearbyC2CardSubTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyC2CardSubTypeArr);
    }

    public static NearbyC2CardSubType valueOf(String str) {
        return (NearbyC2CardSubType) Enum.valueOf(NearbyC2CardSubType.class, str);
    }

    public NearbyC2CardSubType(String str, int i, String str2) {
        this.subType = str2;
    }
}
