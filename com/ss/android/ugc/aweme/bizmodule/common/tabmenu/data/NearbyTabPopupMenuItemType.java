package com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyTabPopupMenuItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyTabPopupMenuItemType[] $VALUES;
    public static final NearbyTabPopupMenuItemType ALL_CITIES_BTN;
    public static final NearbyTabPopupMenuItemType COMM_CITY_BTN;
    public static final NearbyTabPopupMenuItemType FEED_STYLE_BTN;
    public static final NearbyTabPopupMenuItemType LOCATION_CITY_BTN;
    public static final NearbyTabPopupMenuItemType TITLE;

    public static EnumEntries<NearbyTabPopupMenuItemType> getEntries() {
        return $ENTRIES;
    }

    public static NearbyTabPopupMenuItemType[] values() {
        return (NearbyTabPopupMenuItemType[]) $VALUES.clone();
    }

    static {
        NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType = new NearbyTabPopupMenuItemType("TITLE", 0);
        TITLE = nearbyTabPopupMenuItemType;
        NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType2 = new NearbyTabPopupMenuItemType("FEED_STYLE_BTN", 1);
        FEED_STYLE_BTN = nearbyTabPopupMenuItemType2;
        NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType3 = new NearbyTabPopupMenuItemType("LOCATION_CITY_BTN", 2);
        LOCATION_CITY_BTN = nearbyTabPopupMenuItemType3;
        NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType4 = new NearbyTabPopupMenuItemType("COMM_CITY_BTN", 3);
        COMM_CITY_BTN = nearbyTabPopupMenuItemType4;
        NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType5 = new NearbyTabPopupMenuItemType("ALL_CITIES_BTN", 4);
        ALL_CITIES_BTN = nearbyTabPopupMenuItemType5;
        NearbyTabPopupMenuItemType[] nearbyTabPopupMenuItemTypeArr = {nearbyTabPopupMenuItemType, nearbyTabPopupMenuItemType2, nearbyTabPopupMenuItemType3, nearbyTabPopupMenuItemType4, nearbyTabPopupMenuItemType5};
        $VALUES = nearbyTabPopupMenuItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyTabPopupMenuItemTypeArr);
    }

    public static NearbyTabPopupMenuItemType valueOf(String str) {
        return (NearbyTabPopupMenuItemType) Enum.valueOf(NearbyTabPopupMenuItemType.class, str);
    }

    public NearbyTabPopupMenuItemType(String str, int i) {
    }
}
