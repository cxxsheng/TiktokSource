package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrSceneEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrSceneEnum[] $VALUES;
    public final int value;
    public static final XrSceneEnum CALLING = new XrSceneEnum("CALLING", 0, 1);
    public static final XrSceneEnum INTERACT = new XrSceneEnum("INTERACT", 1, 2);
    public static final XrSceneEnum CALLING_FLOAT_WINDOW = new XrSceneEnum("CALLING_FLOAT_WINDOW", 2, 4);
    public static final XrSceneEnum FEED_SHARE_FLOAT_WINDOW = new XrSceneEnum("FEED_SHARE_FLOAT_WINDOW", 3, 5);

    public static final /* synthetic */ XrSceneEnum[] $values() {
        return new XrSceneEnum[]{CALLING, INTERACT, CALLING_FLOAT_WINDOW, FEED_SHARE_FLOAT_WINDOW};
    }

    public static EnumEntries<XrSceneEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XrSceneEnum[] values() {
        return (XrSceneEnum[]) $VALUES.clone();
    }

    static {
        XrSceneEnum[] xrSceneEnumArr$values = $values();
        $VALUES = xrSceneEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(xrSceneEnumArr$values);
    }

    public static XrSceneEnum valueOf(String str) {
        return (XrSceneEnum) Enum.valueOf(XrSceneEnum.class, str);
    }

    public XrSceneEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
