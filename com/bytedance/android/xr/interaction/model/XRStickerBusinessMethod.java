package com.bytedance.android.xr.interaction.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XRStickerBusinessMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XRStickerBusinessMethod[] $VALUES;
    public static final XRStickerBusinessMethod OTHER;
    public static final XRStickerBusinessMethod SELF;
    public int value;

    public static EnumEntries<XRStickerBusinessMethod> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XRStickerBusinessMethod[] values() {
        return (XRStickerBusinessMethod[]) $VALUES.clone();
    }

    static {
        XRStickerBusinessMethod xRStickerBusinessMethod = new XRStickerBusinessMethod("SELF", 0, 1);
        SELF = xRStickerBusinessMethod;
        XRStickerBusinessMethod xRStickerBusinessMethod2 = new XRStickerBusinessMethod("OTHER", 1, 2);
        OTHER = xRStickerBusinessMethod2;
        XRStickerBusinessMethod[] xRStickerBusinessMethodArr = {xRStickerBusinessMethod, xRStickerBusinessMethod2};
        $VALUES = xRStickerBusinessMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xRStickerBusinessMethodArr);
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public static XRStickerBusinessMethod valueOf(String str) {
        return (XRStickerBusinessMethod) Enum.valueOf(XRStickerBusinessMethod.class, str);
    }

    public XRStickerBusinessMethod(String str, int i, int i2) {
        this.value = i2;
    }
}
