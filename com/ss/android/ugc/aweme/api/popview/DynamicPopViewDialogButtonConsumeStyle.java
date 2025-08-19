package com.ss.android.ugc.aweme.api.popview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DynamicPopViewDialogButtonConsumeStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicPopViewDialogButtonConsumeStyle[] $VALUES;
    public static final DynamicPopViewDialogButtonConsumeStyle CONSUME;
    public static final DynamicPopViewDialogButtonConsumeStyle NOTHING;
    public final int value;

    public static EnumEntries<DynamicPopViewDialogButtonConsumeStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DynamicPopViewDialogButtonConsumeStyle[] values() {
        return (DynamicPopViewDialogButtonConsumeStyle[]) $VALUES.clone();
    }

    static {
        DynamicPopViewDialogButtonConsumeStyle dynamicPopViewDialogButtonConsumeStyle = new DynamicPopViewDialogButtonConsumeStyle("NOTHING", 0, 0);
        NOTHING = dynamicPopViewDialogButtonConsumeStyle;
        DynamicPopViewDialogButtonConsumeStyle dynamicPopViewDialogButtonConsumeStyle2 = new DynamicPopViewDialogButtonConsumeStyle("CONSUME", 1, 1);
        CONSUME = dynamicPopViewDialogButtonConsumeStyle2;
        DynamicPopViewDialogButtonConsumeStyle[] dynamicPopViewDialogButtonConsumeStyleArr = {dynamicPopViewDialogButtonConsumeStyle, dynamicPopViewDialogButtonConsumeStyle2};
        $VALUES = dynamicPopViewDialogButtonConsumeStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicPopViewDialogButtonConsumeStyleArr);
    }

    public static DynamicPopViewDialogButtonConsumeStyle valueOf(String str) {
        return (DynamicPopViewDialogButtonConsumeStyle) Enum.valueOf(DynamicPopViewDialogButtonConsumeStyle.class, str);
    }

    public DynamicPopViewDialogButtonConsumeStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
