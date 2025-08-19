package com.ss.android.ugc.aweme.tools.infini.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class RefreshTextStickerFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshTextStickerFrom[] $VALUES;
    public static final RefreshTextStickerFrom BIND_EMPTY;
    public static final RefreshTextStickerFrom CHANGE_STICKER;
    public static final RefreshTextStickerFrom EMPTY_CLICK;
    public static final RefreshTextStickerFrom ENTER_EDIT;
    public static final RefreshTextStickerFrom SCALE;
    public final int value;

    public static EnumEntries<RefreshTextStickerFrom> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RefreshTextStickerFrom[] values() {
        return (RefreshTextStickerFrom[]) $VALUES.clone();
    }

    static {
        RefreshTextStickerFrom refreshTextStickerFrom = new RefreshTextStickerFrom("ENTER_EDIT", 0, 1);
        ENTER_EDIT = refreshTextStickerFrom;
        RefreshTextStickerFrom refreshTextStickerFrom2 = new RefreshTextStickerFrom("SCALE", 1, 2);
        SCALE = refreshTextStickerFrom2;
        RefreshTextStickerFrom refreshTextStickerFrom3 = new RefreshTextStickerFrom("CHANGE_STICKER", 2, 3);
        CHANGE_STICKER = refreshTextStickerFrom3;
        RefreshTextStickerFrom refreshTextStickerFrom4 = new RefreshTextStickerFrom("EMPTY_CLICK", 3, 4);
        EMPTY_CLICK = refreshTextStickerFrom4;
        RefreshTextStickerFrom refreshTextStickerFrom5 = new RefreshTextStickerFrom("BIND_EMPTY", 4, 5);
        BIND_EMPTY = refreshTextStickerFrom5;
        RefreshTextStickerFrom[] refreshTextStickerFromArr = {refreshTextStickerFrom, refreshTextStickerFrom2, refreshTextStickerFrom3, refreshTextStickerFrom4, refreshTextStickerFrom5};
        $VALUES = refreshTextStickerFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshTextStickerFromArr);
    }

    public static RefreshTextStickerFrom valueOf(String str) {
        return (RefreshTextStickerFrom) Enum.valueOf(RefreshTextStickerFrom.class, str);
    }

    public RefreshTextStickerFrom(String str, int i, int i2) {
        this.value = i2;
    }
}
