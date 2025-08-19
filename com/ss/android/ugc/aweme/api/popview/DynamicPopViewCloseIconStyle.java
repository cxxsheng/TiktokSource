package com.ss.android.ugc.aweme.api.popview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class DynamicPopViewCloseIconStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicPopViewCloseIconStyle[] $VALUES;
    public static final DynamicPopViewCloseIconStyle DARK;
    public static final DynamicPopViewCloseIconStyle LIGHT;
    public static final DynamicPopViewCloseIconStyle NO_CLOSE_ICON;
    public final int value;

    public static EnumEntries<DynamicPopViewCloseIconStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DynamicPopViewCloseIconStyle[] values() {
        return (DynamicPopViewCloseIconStyle[]) $VALUES.clone();
    }

    static {
        DynamicPopViewCloseIconStyle dynamicPopViewCloseIconStyle = new DynamicPopViewCloseIconStyle("LIGHT", 0, 0);
        LIGHT = dynamicPopViewCloseIconStyle;
        DynamicPopViewCloseIconStyle dynamicPopViewCloseIconStyle2 = new DynamicPopViewCloseIconStyle("DARK", 1, 1);
        DARK = dynamicPopViewCloseIconStyle2;
        DynamicPopViewCloseIconStyle dynamicPopViewCloseIconStyle3 = new DynamicPopViewCloseIconStyle("NO_CLOSE_ICON", 2, 2);
        NO_CLOSE_ICON = dynamicPopViewCloseIconStyle3;
        DynamicPopViewCloseIconStyle[] dynamicPopViewCloseIconStyleArr = {dynamicPopViewCloseIconStyle, dynamicPopViewCloseIconStyle2, dynamicPopViewCloseIconStyle3};
        $VALUES = dynamicPopViewCloseIconStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicPopViewCloseIconStyleArr);
    }

    public static DynamicPopViewCloseIconStyle valueOf(String str) {
        return (DynamicPopViewCloseIconStyle) Enum.valueOf(DynamicPopViewCloseIconStyle.class, str);
    }

    public DynamicPopViewCloseIconStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
