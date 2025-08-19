package com.bytedance.android.xr.interaction.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XRStickerOpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XRStickerOpType[] $VALUES;
    public static final XRStickerOpType TYPE_REQUEST;
    public static final XRStickerOpType TYPE_SELECT;
    public static final XRStickerOpType TYPE_UNKNOWN;
    public static final XRStickerOpType TYPE_UPDATE;
    public int value;

    public static EnumEntries<XRStickerOpType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XRStickerOpType[] values() {
        return (XRStickerOpType[]) $VALUES.clone();
    }

    static {
        XRStickerOpType xRStickerOpType = new XRStickerOpType("TYPE_SELECT", 0, 1);
        TYPE_SELECT = xRStickerOpType;
        XRStickerOpType xRStickerOpType2 = new XRStickerOpType("TYPE_REQUEST", 1, 2);
        TYPE_REQUEST = xRStickerOpType2;
        XRStickerOpType xRStickerOpType3 = new XRStickerOpType("TYPE_UPDATE", 2, 3);
        TYPE_UPDATE = xRStickerOpType3;
        XRStickerOpType xRStickerOpType4 = new XRStickerOpType("TYPE_UNKNOWN", 3, 0);
        TYPE_UNKNOWN = xRStickerOpType4;
        XRStickerOpType[] xRStickerOpTypeArr = {xRStickerOpType, xRStickerOpType2, xRStickerOpType3, xRStickerOpType4};
        $VALUES = xRStickerOpTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xRStickerOpTypeArr);
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public static XRStickerOpType valueOf(String str) {
        return (XRStickerOpType) Enum.valueOf(XRStickerOpType.class, str);
    }

    public XRStickerOpType(String str, int i, int i2) {
        this.value = i2;
    }
}
