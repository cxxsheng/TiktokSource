package com.ss.android.ugc.aweme.compliance.protection.digitalwellbeing.jsb;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ToolsItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ToolsItemType[] $VALUES;
    public static final ToolsItemType GET_MONEY_BACK;
    public static final ToolsItemType PARENTAL_PROTECTION;
    public static final ToolsItemType TEEN_MODE;
    public static final ToolsItemType TIME_MANAGEMENT;
    public final int type;

    public static EnumEntries<ToolsItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ToolsItemType[] values() {
        return (ToolsItemType[]) $VALUES.clone();
    }

    static {
        ToolsItemType toolsItemType = new ToolsItemType("TEEN_MODE", 0, 0);
        TEEN_MODE = toolsItemType;
        ToolsItemType toolsItemType2 = new ToolsItemType("TIME_MANAGEMENT", 1, 1);
        TIME_MANAGEMENT = toolsItemType2;
        ToolsItemType toolsItemType3 = new ToolsItemType("PARENTAL_PROTECTION", 2, 2);
        PARENTAL_PROTECTION = toolsItemType3;
        ToolsItemType toolsItemType4 = new ToolsItemType("GET_MONEY_BACK", 3, 3);
        GET_MONEY_BACK = toolsItemType4;
        ToolsItemType[] toolsItemTypeArr = {toolsItemType, toolsItemType2, toolsItemType3, toolsItemType4};
        $VALUES = toolsItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(toolsItemTypeArr);
    }

    public static ToolsItemType valueOf(String str) {
        return (ToolsItemType) Enum.valueOf(ToolsItemType.class, str);
    }

    public ToolsItemType(String str, int i, int i2) {
        this.type = i2;
    }
}
