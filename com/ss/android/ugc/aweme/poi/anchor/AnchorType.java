package com.ss.android.ugc.aweme.poi.anchor;

import X.C1499190p0U;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class AnchorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorType[] $VALUES;
    public static final AnchorType Category;
    public static final C1499190p0U Companion;
    public static final AnchorType GamePromote;
    public static final AnchorType Goods;
    public static final AnchorType LunaStarMusic;
    public static final AnchorType None;
    public static final AnchorType Poi;
    public static final AnchorType Vip;
    public final int value;

    public static EnumEntries<AnchorType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnchorType[] values() {
        return (AnchorType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0p0U] */
    static {
        AnchorType anchorType = new AnchorType("None", 0, -1);
        None = anchorType;
        AnchorType anchorType2 = new AnchorType("Goods", 1, 13010);
        Goods = anchorType2;
        AnchorType anchorType3 = new AnchorType("Poi", 2, 2);
        Poi = anchorType3;
        AnchorType anchorType4 = new AnchorType("Category", 3, 13012);
        Category = anchorType4;
        AnchorType anchorType5 = new AnchorType("Vip", 4, 13041);
        Vip = anchorType5;
        AnchorType anchorType6 = new AnchorType("GamePromote", 5, 13017);
        GamePromote = anchorType6;
        AnchorType anchorType7 = new AnchorType("LunaStarMusic", 6, 13006);
        LunaStarMusic = anchorType7;
        AnchorType[] anchorTypeArr = {anchorType, anchorType2, anchorType3, anchorType4, anchorType5, anchorType6, anchorType7};
        $VALUES = anchorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorTypeArr);
        Companion = new Object() { // from class: X.0p0U
        };
    }

    public static AnchorType valueOf(String str) {
        return (AnchorType) Enum.valueOf(AnchorType.class, str);
    }

    public AnchorType(String str, int i, int i2) {
        this.value = i2;
    }
}
