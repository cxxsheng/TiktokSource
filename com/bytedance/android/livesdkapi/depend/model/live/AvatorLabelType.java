package com.bytedance.android.livesdkapi.depend.model.live;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AvatorLabelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AvatorLabelType[] $VALUES;
    public final int value;
    public static final AvatorLabelType AvatorLabelTypeNone = new AvatorLabelType("AvatorLabelTypeNone", 0, 0);
    public static final AvatorLabelType AvatorLabelTypeName = new AvatorLabelType("AvatorLabelTypeName", 1, 1);
    public static final AvatorLabelType AvatorLabelTypeEarn = new AvatorLabelType("AvatorLabelTypeEarn", 2, 3);
    public static final AvatorLabelType AvatorLabelTypeDigg = new AvatorLabelType("AvatorLabelTypeDigg", 3, 4);
    public static final AvatorLabelType AvatorLabelTypeAuthentication = new AvatorLabelType("AvatorLabelTypeAuthentication", 4, 5);
    public static final AvatorLabelType AvatorLabelRichText = new AvatorLabelType("AvatorLabelRichText", 5, 7);

    public static final /* synthetic */ AvatorLabelType[] $values() {
        return new AvatorLabelType[]{AvatorLabelTypeNone, AvatorLabelTypeName, AvatorLabelTypeEarn, AvatorLabelTypeDigg, AvatorLabelTypeAuthentication, AvatorLabelRichText};
    }

    public static EnumEntries<AvatorLabelType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AvatorLabelType[] values() {
        return (AvatorLabelType[]) $VALUES.clone();
    }

    static {
        AvatorLabelType[] avatorLabelTypeArr$values = $values();
        $VALUES = avatorLabelTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(avatorLabelTypeArr$values);
    }

    public static AvatorLabelType valueOf(String str) {
        return (AvatorLabelType) Enum.valueOf(AvatorLabelType.class, str);
    }

    public AvatorLabelType(String str, int i, int i2) {
        this.value = i2;
    }
}
