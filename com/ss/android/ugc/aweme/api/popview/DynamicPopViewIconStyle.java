package com.ss.android.ugc.aweme.api.popview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class DynamicPopViewIconStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicPopViewIconStyle[] $VALUES;
    public static final DynamicPopViewIconStyle AVTAR_STYLE;
    public static final DynamicPopViewIconStyle BANNER_STYLE;
    public static final DynamicPopViewIconStyle ICON_STYLE;
    public static final DynamicPopViewIconStyle IMAGE_STYLE;
    public static final DynamicPopViewIconStyle NO_ICON;
    public final int value;

    public static EnumEntries<DynamicPopViewIconStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DynamicPopViewIconStyle[] values() {
        return (DynamicPopViewIconStyle[]) $VALUES.clone();
    }

    static {
        DynamicPopViewIconStyle dynamicPopViewIconStyle = new DynamicPopViewIconStyle("NO_ICON", 0, 0);
        NO_ICON = dynamicPopViewIconStyle;
        DynamicPopViewIconStyle dynamicPopViewIconStyle2 = new DynamicPopViewIconStyle("IMAGE_STYLE", 1, 1);
        IMAGE_STYLE = dynamicPopViewIconStyle2;
        DynamicPopViewIconStyle dynamicPopViewIconStyle3 = new DynamicPopViewIconStyle("BANNER_STYLE", 2, 2);
        BANNER_STYLE = dynamicPopViewIconStyle3;
        DynamicPopViewIconStyle dynamicPopViewIconStyle4 = new DynamicPopViewIconStyle("ICON_STYLE", 3, 3);
        ICON_STYLE = dynamicPopViewIconStyle4;
        DynamicPopViewIconStyle dynamicPopViewIconStyle5 = new DynamicPopViewIconStyle("AVTAR_STYLE", 4, 4);
        AVTAR_STYLE = dynamicPopViewIconStyle5;
        DynamicPopViewIconStyle[] dynamicPopViewIconStyleArr = {dynamicPopViewIconStyle, dynamicPopViewIconStyle2, dynamicPopViewIconStyle3, dynamicPopViewIconStyle4, dynamicPopViewIconStyle5};
        $VALUES = dynamicPopViewIconStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicPopViewIconStyleArr);
    }

    public static DynamicPopViewIconStyle valueOf(String str) {
        return (DynamicPopViewIconStyle) Enum.valueOf(DynamicPopViewIconStyle.class, str);
    }

    public DynamicPopViewIconStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
