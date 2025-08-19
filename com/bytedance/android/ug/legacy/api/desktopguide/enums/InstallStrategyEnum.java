package com.bytedance.android.ug.legacy.api.desktopguide.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class InstallStrategyEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InstallStrategyEnum[] $VALUES;
    public static final InstallStrategyEnum ADD_POP;
    public static final InstallStrategyEnum ADD_POP_OPTIMIZE;
    public static final InstallStrategyEnum ADD_POP_WITH_OTHER;
    public static final InstallStrategyEnum ADD_SHORTCUT_AUTHORITY;
    public static final InstallStrategyEnum DIRECT_ADD;
    public static final InstallStrategyEnum INCENTIVE_LONG_PIC_TEACH;
    public static final InstallStrategyEnum LONG_PIC_TEACH;
    public static final InstallStrategyEnum MICRO_MID_DEFAULT;
    public static final InstallStrategyEnum MULTI_PIC_TEACH;
    public static final InstallStrategyEnum NO_POPUP_ADD;
    public static final InstallStrategyEnum PIP_WINDOW;
    public static final InstallStrategyEnum WIDGET_QUICK_ADDITION;
    public final String type;

    public static EnumEntries<InstallStrategyEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static InstallStrategyEnum[] values() {
        return (InstallStrategyEnum[]) $VALUES.clone();
    }

    static {
        InstallStrategyEnum installStrategyEnum = new InstallStrategyEnum("MICRO_MID_DEFAULT", 0, "micro_mid_default");
        MICRO_MID_DEFAULT = installStrategyEnum;
        InstallStrategyEnum installStrategyEnum2 = new InstallStrategyEnum("ADD_SHORTCUT_AUTHORITY", 1, "add_shortcut_authority");
        ADD_SHORTCUT_AUTHORITY = installStrategyEnum2;
        InstallStrategyEnum installStrategyEnum3 = new InstallStrategyEnum("LONG_PIC_TEACH", 2, "long_pic_teach");
        LONG_PIC_TEACH = installStrategyEnum3;
        InstallStrategyEnum installStrategyEnum4 = new InstallStrategyEnum("WIDGET_QUICK_ADDITION", 3, "widget_quick_addition");
        WIDGET_QUICK_ADDITION = installStrategyEnum4;
        InstallStrategyEnum installStrategyEnum5 = new InstallStrategyEnum("ADD_POP", 4, "add_pop");
        ADD_POP = installStrategyEnum5;
        InstallStrategyEnum installStrategyEnum6 = new InstallStrategyEnum("DIRECT_ADD", 5, "direct_add");
        DIRECT_ADD = installStrategyEnum6;
        InstallStrategyEnum installStrategyEnum7 = new InstallStrategyEnum("INCENTIVE_LONG_PIC_TEACH", 6, "incentive_long_pic_teach");
        INCENTIVE_LONG_PIC_TEACH = installStrategyEnum7;
        InstallStrategyEnum installStrategyEnum8 = new InstallStrategyEnum("ADD_POP_WITH_OTHER", 7, "add_pop_with_other");
        ADD_POP_WITH_OTHER = installStrategyEnum8;
        InstallStrategyEnum installStrategyEnum9 = new InstallStrategyEnum("PIP_WINDOW", 8, "pip_window");
        PIP_WINDOW = installStrategyEnum9;
        InstallStrategyEnum installStrategyEnum10 = new InstallStrategyEnum("MULTI_PIC_TEACH", 9, "multi_pic_teach");
        MULTI_PIC_TEACH = installStrategyEnum10;
        InstallStrategyEnum installStrategyEnum11 = new InstallStrategyEnum("ADD_POP_OPTIMIZE", 10, "add_pop_opti");
        ADD_POP_OPTIMIZE = installStrategyEnum11;
        InstallStrategyEnum installStrategyEnum12 = new InstallStrategyEnum("NO_POPUP_ADD", 11, "no_popup_add");
        NO_POPUP_ADD = installStrategyEnum12;
        InstallStrategyEnum[] installStrategyEnumArr = {installStrategyEnum, installStrategyEnum2, installStrategyEnum3, installStrategyEnum4, installStrategyEnum5, installStrategyEnum6, installStrategyEnum7, installStrategyEnum8, installStrategyEnum9, installStrategyEnum10, installStrategyEnum11, installStrategyEnum12};
        $VALUES = installStrategyEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(installStrategyEnumArr);
    }

    public static InstallStrategyEnum valueOf(String str) {
        return (InstallStrategyEnum) Enum.valueOf(InstallStrategyEnum.class, str);
    }

    public InstallStrategyEnum(String str, int i, String str2) {
        this.type = str2;
    }
}
