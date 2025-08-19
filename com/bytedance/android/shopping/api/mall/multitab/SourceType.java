package com.bytedance.android.shopping.api.mall.multitab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class SourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SourceType[] $VALUES;
    public static final SourceType SWITCH_APP;
    public static final SourceType SWITCH_BOTTOM_TAB;
    public static final SourceType SWITCH_TOP_TAB_SLIDE;
    public static final SourceType SWITCH_TOP_TAB_TAP;
    public final String value;

    public static EnumEntries<SourceType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SourceType[] values() {
        return (SourceType[]) $VALUES.clone();
    }

    static {
        SourceType sourceType = new SourceType("SWITCH_APP", 0, "app");
        SWITCH_APP = sourceType;
        SourceType sourceType2 = new SourceType("SWITCH_BOTTOM_TAB", 1, "bottom_tab");
        SWITCH_BOTTOM_TAB = sourceType2;
        SourceType sourceType3 = new SourceType("SWITCH_TOP_TAB_TAP", 2, "multi_top_tab_tap");
        SWITCH_TOP_TAB_TAP = sourceType3;
        SourceType sourceType4 = new SourceType("SWITCH_TOP_TAB_SLIDE", 3, "multi_top_tab_slide");
        SWITCH_TOP_TAB_SLIDE = sourceType4;
        SourceType[] sourceTypeArr = {sourceType, sourceType2, sourceType3, sourceType4};
        $VALUES = sourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sourceTypeArr);
    }

    public static SourceType valueOf(String str) {
        return (SourceType) Enum.valueOf(SourceType.class, str);
    }

    public SourceType(String str, int i, String str2) {
        this.value = str2;
    }
}
