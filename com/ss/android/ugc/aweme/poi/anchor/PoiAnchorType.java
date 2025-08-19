package com.ss.android.ugc.aweme.poi.anchor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class PoiAnchorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiAnchorType[] $VALUES;
    public static final PoiAnchorType Category;
    public static final PoiAnchorType Goods;
    public static final PoiAnchorType Location;
    public static final PoiAnchorType Other;
    public static final PoiAnchorType Store;
    public final String label;
    public final AnchorType type;
    public final long value;

    public static EnumEntries<PoiAnchorType> getEntries() {
        return $ENTRIES;
    }

    public final String getLabel() {
        return this.label;
    }

    public final AnchorType getType() {
        return this.type;
    }

    public final long getValue() {
        return this.value;
    }

    public static PoiAnchorType[] values() {
        return (PoiAnchorType[]) $VALUES.clone();
    }

    static {
        AnchorType anchorType = AnchorType.Poi;
        PoiAnchorType poiAnchorType = new PoiAnchorType("Location", 0, 0L, anchorType, "poi_anchor");
        Location = poiAnchorType;
        PoiAnchorType poiAnchorType2 = new PoiAnchorType("Store", 1, 1L, anchorType, "promotion_anchor");
        Store = poiAnchorType2;
        PoiAnchorType poiAnchorType3 = new PoiAnchorType("Goods", 2, 2L, AnchorType.Goods, "product_anchor");
        Goods = poiAnchorType3;
        PoiAnchorType poiAnchorType4 = new PoiAnchorType("Category", 3, 3L, AnchorType.Category, "multiple_poi_anchor");
        Category = poiAnchorType4;
        PoiAnchorType poiAnchorType5 = new PoiAnchorType("Other", 4, -1L, null, "other");
        Other = poiAnchorType5;
        PoiAnchorType[] poiAnchorTypeArr = {poiAnchorType, poiAnchorType2, poiAnchorType3, poiAnchorType4, poiAnchorType5};
        $VALUES = poiAnchorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiAnchorTypeArr);
    }

    public static PoiAnchorType valueOf(String str) {
        return (PoiAnchorType) Enum.valueOf(PoiAnchorType.class, str);
    }

    public PoiAnchorType(String str, int i, long j, AnchorType anchorType, String str2) {
        this.value = j;
        this.type = anchorType;
        this.label = str2;
    }
}
