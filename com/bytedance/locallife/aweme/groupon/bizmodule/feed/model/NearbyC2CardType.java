package com.bytedance.locallife.aweme.groupon.bizmodule.feed.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyC2CardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyC2CardType[] $VALUES;
    public static final NearbyC2CardType DIAMOND_DUAL_CARD;
    public static final NearbyC2CardType DIAMOND_FULL_CARD;
    public static final NearbyC2CardType DIAMOND_SKELETON_CARD;
    public static final NearbyC2CardType EMPTY_CARD;
    public static final NearbyC2CardType FULL_LIVE_CARD;
    public static final NearbyC2CardType FULL_VIDEO_CARD;
    public static final NearbyC2CardType LIVE_ACTIVITY_CARD;
    public static final NearbyC2CardType LIVE_CARD;
    public static final NearbyC2CardType LOGIN_CARD;
    public static final NearbyC2CardType LYNX_CARD;
    public static final NearbyC2CardType LYNX_FULL_CARD;
    public static final NearbyC2CardType VIDEO_CARD;

    public static EnumEntries<NearbyC2CardType> getEntries() {
        return $ENTRIES;
    }

    public static NearbyC2CardType[] values() {
        return (NearbyC2CardType[]) $VALUES.clone();
    }

    static {
        NearbyC2CardType nearbyC2CardType = new NearbyC2CardType("FULL_VIDEO_CARD", 0);
        FULL_VIDEO_CARD = nearbyC2CardType;
        NearbyC2CardType nearbyC2CardType2 = new NearbyC2CardType("FULL_LIVE_CARD", 1);
        FULL_LIVE_CARD = nearbyC2CardType2;
        NearbyC2CardType nearbyC2CardType3 = new NearbyC2CardType("VIDEO_CARD", 2);
        VIDEO_CARD = nearbyC2CardType3;
        NearbyC2CardType nearbyC2CardType4 = new NearbyC2CardType("LIVE_CARD", 3);
        LIVE_CARD = nearbyC2CardType4;
        NearbyC2CardType nearbyC2CardType5 = new NearbyC2CardType("LIVE_ACTIVITY_CARD", 4);
        LIVE_ACTIVITY_CARD = nearbyC2CardType5;
        NearbyC2CardType nearbyC2CardType6 = new NearbyC2CardType("LYNX_CARD", 5);
        LYNX_CARD = nearbyC2CardType6;
        NearbyC2CardType nearbyC2CardType7 = new NearbyC2CardType("LYNX_FULL_CARD", 6);
        LYNX_FULL_CARD = nearbyC2CardType7;
        NearbyC2CardType nearbyC2CardType8 = new NearbyC2CardType("DIAMOND_FULL_CARD", 7);
        DIAMOND_FULL_CARD = nearbyC2CardType8;
        NearbyC2CardType nearbyC2CardType9 = new NearbyC2CardType("DIAMOND_DUAL_CARD", 8);
        DIAMOND_DUAL_CARD = nearbyC2CardType9;
        NearbyC2CardType nearbyC2CardType10 = new NearbyC2CardType("DIAMOND_SKELETON_CARD", 9);
        DIAMOND_SKELETON_CARD = nearbyC2CardType10;
        NearbyC2CardType nearbyC2CardType11 = new NearbyC2CardType("LOGIN_CARD", 10);
        LOGIN_CARD = nearbyC2CardType11;
        NearbyC2CardType nearbyC2CardType12 = new NearbyC2CardType("EMPTY_CARD", 11);
        EMPTY_CARD = nearbyC2CardType12;
        NearbyC2CardType[] nearbyC2CardTypeArr = {nearbyC2CardType, nearbyC2CardType2, nearbyC2CardType3, nearbyC2CardType4, nearbyC2CardType5, nearbyC2CardType6, nearbyC2CardType7, nearbyC2CardType8, nearbyC2CardType9, nearbyC2CardType10, nearbyC2CardType11, nearbyC2CardType12};
        $VALUES = nearbyC2CardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyC2CardTypeArr);
    }

    public static NearbyC2CardType valueOf(String str) {
        return (NearbyC2CardType) Enum.valueOf(NearbyC2CardType.class, str);
    }

    public NearbyC2CardType(String str, int i) {
    }
}
