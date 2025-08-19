package com.ss.android.ugc.aweme.hotspot.utils;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class HotSpotDetailPageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HotSpotDetailPageType[] $VALUES;
    public static final HotSpotDetailPageType HOTSPOT_COMMENT;
    public static final HotSpotDetailPageType HOTSPOT_FEED;

    @Deprecated(message = "详情页已下线")
    public static final HotSpotDetailPageType HOTSPOT_FLOW;

    public static EnumEntries<HotSpotDetailPageType> getEntries() {
        return $ENTRIES;
    }

    public static HotSpotDetailPageType[] values() {
        return (HotSpotDetailPageType[]) $VALUES.clone();
    }

    static {
        HotSpotDetailPageType hotSpotDetailPageType = new HotSpotDetailPageType("HOTSPOT_FLOW", 0);
        HOTSPOT_FLOW = hotSpotDetailPageType;
        HotSpotDetailPageType hotSpotDetailPageType2 = new HotSpotDetailPageType("HOTSPOT_FEED", 1);
        HOTSPOT_FEED = hotSpotDetailPageType2;
        HotSpotDetailPageType hotSpotDetailPageType3 = new HotSpotDetailPageType("HOTSPOT_COMMENT", 2);
        HOTSPOT_COMMENT = hotSpotDetailPageType3;
        HotSpotDetailPageType[] hotSpotDetailPageTypeArr = {hotSpotDetailPageType, hotSpotDetailPageType2, hotSpotDetailPageType3};
        $VALUES = hotSpotDetailPageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hotSpotDetailPageTypeArr);
    }

    public static HotSpotDetailPageType valueOf(String str) {
        return (HotSpotDetailPageType) Enum.valueOf(HotSpotDetailPageType.class, str);
    }

    public HotSpotDetailPageType(String str, int i) {
    }
}
