package com.ss.android.ugc.aweme.apibean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AutoBindBasicCheckEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AutoBindBasicCheckEnum[] $VALUES;
    public static final AutoBindBasicCheckEnum NO;
    public static final AutoBindBasicCheckEnum YES;
    public final int value;

    public static EnumEntries<AutoBindBasicCheckEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AutoBindBasicCheckEnum[] values() {
        return (AutoBindBasicCheckEnum[]) $VALUES.clone();
    }

    static {
        AutoBindBasicCheckEnum autoBindBasicCheckEnum = new AutoBindBasicCheckEnum("NO", 0, 0);
        NO = autoBindBasicCheckEnum;
        AutoBindBasicCheckEnum autoBindBasicCheckEnum2 = new AutoBindBasicCheckEnum("YES", 1, 1);
        YES = autoBindBasicCheckEnum2;
        AutoBindBasicCheckEnum[] autoBindBasicCheckEnumArr = {autoBindBasicCheckEnum, autoBindBasicCheckEnum2};
        $VALUES = autoBindBasicCheckEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(autoBindBasicCheckEnumArr);
    }

    public static AutoBindBasicCheckEnum valueOf(String str) {
        return (AutoBindBasicCheckEnum) Enum.valueOf(AutoBindBasicCheckEnum.class, str);
    }

    public AutoBindBasicCheckEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
