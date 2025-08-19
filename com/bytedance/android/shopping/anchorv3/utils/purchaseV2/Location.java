package com.bytedance.android.shopping.anchorv3.utils.purchaseV2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class Location {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Location[] $VALUES;
    public static final Location GOOD_FEED_PRODUCT_CARD;
    public static final Location GOOD_FEED_PRODUCT_CARD_REFACTOR;
    public final String value;

    public static EnumEntries<Location> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static Location[] values() {
        return (Location[]) $VALUES.clone();
    }

    static {
        Location location = new Location("GOOD_FEED_PRODUCT_CARD", 0, "good_feed_product_card");
        GOOD_FEED_PRODUCT_CARD = location;
        Location location2 = new Location("GOOD_FEED_PRODUCT_CARD_REFACTOR", 1, "good_feed_product_card_refactor");
        GOOD_FEED_PRODUCT_CARD_REFACTOR = location2;
        Location[] locationArr = {location, location2};
        $VALUES = locationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(locationArr);
    }

    public static Location valueOf(String str) {
        return (Location) Enum.valueOf(Location.class, str);
    }

    public Location(String str, int i, String str2) {
        this.value = str2;
    }
}
