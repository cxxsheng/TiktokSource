package com.bytedance.android.xr.interaction.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XRStickerActionFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XRStickerActionFrom[] $VALUES;
    public static final XRStickerActionFrom OTHER;
    public static final XRStickerActionFrom SELF;
    public int value;

    public static EnumEntries<XRStickerActionFrom> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XRStickerActionFrom[] values() {
        return (XRStickerActionFrom[]) $VALUES.clone();
    }

    static {
        XRStickerActionFrom xRStickerActionFrom = new XRStickerActionFrom("SELF", 0, 1);
        SELF = xRStickerActionFrom;
        XRStickerActionFrom xRStickerActionFrom2 = new XRStickerActionFrom("OTHER", 1, 2);
        OTHER = xRStickerActionFrom2;
        XRStickerActionFrom[] xRStickerActionFromArr = {xRStickerActionFrom, xRStickerActionFrom2};
        $VALUES = xRStickerActionFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xRStickerActionFromArr);
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public static XRStickerActionFrom valueOf(String str) {
        return (XRStickerActionFrom) Enum.valueOf(XRStickerActionFrom.class, str);
    }

    public XRStickerActionFrom(String str, int i, int i2) {
        this.value = i2;
    }
}
