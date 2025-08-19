package com.ss.android.ugc.aweme.api.popview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class DynamicPopViewDialogStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicPopViewDialogStyle[] $VALUES;
    public static final DynamicPopViewDialogStyle NEGATIVE;
    public static final DynamicPopViewDialogStyle POSITIVE;
    public final int value;

    public static EnumEntries<DynamicPopViewDialogStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DynamicPopViewDialogStyle[] values() {
        return (DynamicPopViewDialogStyle[]) $VALUES.clone();
    }

    static {
        DynamicPopViewDialogStyle dynamicPopViewDialogStyle = new DynamicPopViewDialogStyle("POSITIVE", 0, 0);
        POSITIVE = dynamicPopViewDialogStyle;
        DynamicPopViewDialogStyle dynamicPopViewDialogStyle2 = new DynamicPopViewDialogStyle("NEGATIVE", 1, 1);
        NEGATIVE = dynamicPopViewDialogStyle2;
        DynamicPopViewDialogStyle[] dynamicPopViewDialogStyleArr = {dynamicPopViewDialogStyle, dynamicPopViewDialogStyle2};
        $VALUES = dynamicPopViewDialogStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicPopViewDialogStyleArr);
    }

    public static DynamicPopViewDialogStyle valueOf(String str) {
        return (DynamicPopViewDialogStyle) Enum.valueOf(DynamicPopViewDialogStyle.class, str);
    }

    public DynamicPopViewDialogStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
