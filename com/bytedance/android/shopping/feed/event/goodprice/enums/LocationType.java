package com.bytedance.android.shopping.feed.event.goodprice.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class LocationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LocationType[] $VALUES;
    public static final LocationType INFLOW_MAIN_CARD_IMAGE;
    public static final LocationType INFLOW_MAIN_CARD_IMAGE_WIDTH_FEEDBACK;
    public static final LocationType INFLOW_MAIN_CARD_TAG;
    public static final LocationType INFLOW_MAIN_CARD_TITLE;
    public static final LocationType INFLOW_RESOURCE_CARD_MAIN;
    public static final LocationType INFLOW_RESOURCE_CARD_SEARCH;
    public final String type;

    public static EnumEntries<LocationType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static LocationType[] values() {
        return (LocationType[]) $VALUES.clone();
    }

    static {
        LocationType locationType = new LocationType("INFLOW_MAIN_CARD_TAG", 0, "inflow_main_card_tag");
        INFLOW_MAIN_CARD_TAG = locationType;
        LocationType locationType2 = new LocationType("INFLOW_RESOURCE_CARD_MAIN", 1, "inflow_resource_card_main");
        INFLOW_RESOURCE_CARD_MAIN = locationType2;
        LocationType locationType3 = new LocationType("INFLOW_RESOURCE_CARD_SEARCH", 2, "inflow_resource_card_search");
        INFLOW_RESOURCE_CARD_SEARCH = locationType3;
        LocationType locationType4 = new LocationType("INFLOW_MAIN_CARD_TITLE", 3, "inflow_main_card_title");
        INFLOW_MAIN_CARD_TITLE = locationType4;
        LocationType locationType5 = new LocationType("INFLOW_MAIN_CARD_IMAGE", 4, "inflow_main_card_image");
        INFLOW_MAIN_CARD_IMAGE = locationType5;
        LocationType locationType6 = new LocationType("INFLOW_MAIN_CARD_IMAGE_WIDTH_FEEDBACK", 5, "inflow_main_card_image_with_feedback");
        INFLOW_MAIN_CARD_IMAGE_WIDTH_FEEDBACK = locationType6;
        LocationType[] locationTypeArr = {locationType, locationType2, locationType3, locationType4, locationType5, locationType6};
        $VALUES = locationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(locationTypeArr);
    }

    public static LocationType valueOf(String str) {
        return (LocationType) Enum.valueOf(LocationType.class, str);
    }

    public LocationType(String str, int i, String str2) {
        this.type = str2;
    }
}
