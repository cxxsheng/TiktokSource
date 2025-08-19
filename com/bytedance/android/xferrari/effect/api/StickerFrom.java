package com.bytedance.android.xferrari.effect.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class StickerFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerFrom[] $VALUES;
    public static final StickerFrom LIST;
    public static final StickerFrom NONE;
    public static final StickerFrom PANEL;
    public static final StickerFrom UNKNOWN;
    public final int value;

    public static EnumEntries<StickerFrom> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static StickerFrom[] values() {
        return (StickerFrom[]) $VALUES.clone();
    }

    static {
        StickerFrom stickerFrom = new StickerFrom("PANEL", 0, 1);
        PANEL = stickerFrom;
        StickerFrom stickerFrom2 = new StickerFrom("LIST", 1, 2);
        LIST = stickerFrom2;
        StickerFrom stickerFrom3 = new StickerFrom("NONE", 2, 3);
        NONE = stickerFrom3;
        StickerFrom stickerFrom4 = new StickerFrom("UNKNOWN", 3, -1);
        UNKNOWN = stickerFrom4;
        StickerFrom[] stickerFromArr = {stickerFrom, stickerFrom2, stickerFrom3, stickerFrom4};
        $VALUES = stickerFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerFromArr);
    }

    public static StickerFrom valueOf(String str) {
        return (StickerFrom) Enum.valueOf(StickerFrom.class, str);
    }

    public StickerFrom(String str, int i, int i2) {
        this.value = i2;
    }
}
