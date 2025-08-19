package com.bytedance.android.xr.interaction.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XRStickerActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XRStickerActionType[] $VALUES;
    public static final XRStickerActionType CANCEL;
    public static final XRStickerActionType CHECK;
    public static final XRStickerActionType REPORT;
    public static final XRStickerActionType USE;
    public int value;

    public static EnumEntries<XRStickerActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XRStickerActionType[] values() {
        return (XRStickerActionType[]) $VALUES.clone();
    }

    static {
        XRStickerActionType xRStickerActionType = new XRStickerActionType("USE", 0, 1);
        USE = xRStickerActionType;
        XRStickerActionType xRStickerActionType2 = new XRStickerActionType("CANCEL", 1, 2);
        CANCEL = xRStickerActionType2;
        XRStickerActionType xRStickerActionType3 = new XRStickerActionType("REPORT", 2, 3);
        REPORT = xRStickerActionType3;
        XRStickerActionType xRStickerActionType4 = new XRStickerActionType("CHECK", 3, 4);
        CHECK = xRStickerActionType4;
        XRStickerActionType[] xRStickerActionTypeArr = {xRStickerActionType, xRStickerActionType2, xRStickerActionType3, xRStickerActionType4};
        $VALUES = xRStickerActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xRStickerActionTypeArr);
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public static XRStickerActionType valueOf(String str) {
        return (XRStickerActionType) Enum.valueOf(XRStickerActionType.class, str);
    }

    public XRStickerActionType(String str, int i, int i2) {
        this.value = i2;
    }
}
