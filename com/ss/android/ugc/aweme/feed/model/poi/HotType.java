package com.ss.android.ugc.aweme.feed.model.poi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class HotType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HotType[] $VALUES;
    public static final HotType POI_HIGHLIGHT;
    public static final HotType POI_IN_RANK;
    public static final HotType POI_RANK_TOP;
    public static final HotType POI_VIEW_COUNT;
    public static final HotType SPU_DISCOUNT;
    public static final HotType UNKNOWN;
    public final int type;

    public static EnumEntries<HotType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static HotType[] values() {
        return (HotType[]) $VALUES.clone();
    }

    static {
        HotType hotType = new HotType("UNKNOWN", 0, 0);
        UNKNOWN = hotType;
        HotType hotType2 = new HotType("POI_RANK_TOP", 1, 1);
        POI_RANK_TOP = hotType2;
        HotType hotType3 = new HotType("SPU_DISCOUNT", 2, 2);
        SPU_DISCOUNT = hotType3;
        HotType hotType4 = new HotType("POI_IN_RANK", 3, 3);
        POI_IN_RANK = hotType4;
        HotType hotType5 = new HotType("POI_HIGHLIGHT", 4, 4);
        POI_HIGHLIGHT = hotType5;
        HotType hotType6 = new HotType("POI_VIEW_COUNT", 5, 5);
        POI_VIEW_COUNT = hotType6;
        HotType[] hotTypeArr = {hotType, hotType2, hotType3, hotType4, hotType5, hotType6};
        $VALUES = hotTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hotTypeArr);
    }

    public static HotType valueOf(String str) {
        return (HotType) Enum.valueOf(HotType.class, str);
    }

    public HotType(String str, int i, int i2) {
        this.type = i2;
    }
}
