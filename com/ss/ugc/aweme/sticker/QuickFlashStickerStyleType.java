package com.ss.ugc.aweme.sticker;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class QuickFlashStickerStyleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QuickFlashStickerStyleType[] $VALUES;

    @SerializedName("0")
    public static final QuickFlashStickerStyleType QUICKFLASHSTICKERSTYLETYPE_DEFAULT;

    @SerializedName("2")
    public static final QuickFlashStickerStyleType QUICKFLASHSTICKERSTYLETYPE_MEMORY;

    @SerializedName("3")
    public static final QuickFlashStickerStyleType QUICKFLASHSTICKERSTYLETYPE_RED_PACKET;
    public final int value;

    public static EnumEntries<QuickFlashStickerStyleType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static QuickFlashStickerStyleType[] values() {
        return (QuickFlashStickerStyleType[]) $VALUES.clone();
    }

    static {
        QuickFlashStickerStyleType quickFlashStickerStyleType = new QuickFlashStickerStyleType("QUICKFLASHSTICKERSTYLETYPE_DEFAULT", 0, 0);
        QUICKFLASHSTICKERSTYLETYPE_DEFAULT = quickFlashStickerStyleType;
        QuickFlashStickerStyleType quickFlashStickerStyleType2 = new QuickFlashStickerStyleType("QUICKFLASHSTICKERSTYLETYPE_MEMORY", 1, 2);
        QUICKFLASHSTICKERSTYLETYPE_MEMORY = quickFlashStickerStyleType2;
        QuickFlashStickerStyleType quickFlashStickerStyleType3 = new QuickFlashStickerStyleType("QUICKFLASHSTICKERSTYLETYPE_RED_PACKET", 2, 3);
        QUICKFLASHSTICKERSTYLETYPE_RED_PACKET = quickFlashStickerStyleType3;
        QuickFlashStickerStyleType[] quickFlashStickerStyleTypeArr = {quickFlashStickerStyleType, quickFlashStickerStyleType2, quickFlashStickerStyleType3};
        $VALUES = quickFlashStickerStyleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(quickFlashStickerStyleTypeArr);
    }

    public static QuickFlashStickerStyleType valueOf(String str) {
        return (QuickFlashStickerStyleType) Enum.valueOf(QuickFlashStickerStyleType.class, str);
    }

    public QuickFlashStickerStyleType(String str, int i, int i2) {
        this.value = i2;
    }
}
