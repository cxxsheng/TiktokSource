package com.ss.android.ugc.aweme.sidebar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class SideBarConst$ModuleUiType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SideBarConst$ModuleUiType[] $VALUES;
    public static final SideBarConst$ModuleUiType BANNER_LYNX_CONTAINER;
    public static final SideBarConst$ModuleUiType BOTTOM_BUTTON_CELL;
    public static final SideBarConst$ModuleUiType CUSTOM_VIEW_MODULE;
    public static final SideBarConst$ModuleUiType GRID_LIST;
    public static final SideBarConst$ModuleUiType MORE_FUNCTION_VIEW_MODULE;
    public static final SideBarConst$ModuleUiType MORE_MODULE;
    public static final SideBarConst$ModuleUiType PAD_FIXED_POS_MODULE;
    public static final SideBarConst$ModuleUiType PROFILE_GRID_LIST;
    public static final SideBarConst$ModuleUiType PROFILE_VERTICAL_LIST;
    public static final SideBarConst$ModuleUiType SINGLE_LYNX;
    public static final SideBarConst$ModuleUiType TOP_AREA_HORIZONTAL;
    public static final SideBarConst$ModuleUiType TOP_AREA_HORIZONTAL_CAPSULE;
    public static final SideBarConst$ModuleUiType TOP_AREA_HORIZONTAL_IMPARTIAL;
    public static final SideBarConst$ModuleUiType VERTICAL_LIST;
    public final String value;

    public static EnumEntries<SideBarConst$ModuleUiType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SideBarConst$ModuleUiType[] values() {
        return (SideBarConst$ModuleUiType[]) $VALUES.clone();
    }

    static {
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType = new SideBarConst$ModuleUiType("SINGLE_LYNX", 0, "single_lynx");
        SINGLE_LYNX = sideBarConst$ModuleUiType;
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType2 = new SideBarConst$ModuleUiType("VERTICAL_LIST", 1, "vertical_list");
        VERTICAL_LIST = sideBarConst$ModuleUiType2;
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType3 = new SideBarConst$ModuleUiType("GRID_LIST", 2, "grid_list");
        GRID_LIST = sideBarConst$ModuleUiType3;
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType4 = new SideBarConst$ModuleUiType("CUSTOM_VIEW_MODULE", 3, "custom_view_module");
        CUSTOM_VIEW_MODULE = sideBarConst$ModuleUiType4;
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType5 = new SideBarConst$ModuleUiType("PAD_FIXED_POS_MODULE", 4, "pad_fixed_pos_module");
        PAD_FIXED_POS_MODULE = sideBarConst$ModuleUiType5;
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType6 = new SideBarConst$ModuleUiType("TOP_AREA_HORIZONTAL", 5, "top_area_horizontal");
        TOP_AREA_HORIZONTAL = sideBarConst$ModuleUiType6;
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType7 = new SideBarConst$ModuleUiType("TOP_AREA_HORIZONTAL_CAPSULE", 6, "top_area_horizontal_capsule");
        TOP_AREA_HORIZONTAL_CAPSULE = sideBarConst$ModuleUiType7;
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType8 = new SideBarConst$ModuleUiType("TOP_AREA_HORIZONTAL_IMPARTIAL", 7, "top_area_horizontal_impartial");
        TOP_AREA_HORIZONTAL_IMPARTIAL = sideBarConst$ModuleUiType8;
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType9 = new SideBarConst$ModuleUiType("BANNER_LYNX_CONTAINER", 8, "banner_lynx_container");
        BANNER_LYNX_CONTAINER = sideBarConst$ModuleUiType9;
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType10 = new SideBarConst$ModuleUiType("PROFILE_VERTICAL_LIST", 9, "profile_vertical_list");
        PROFILE_VERTICAL_LIST = sideBarConst$ModuleUiType10;
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType11 = new SideBarConst$ModuleUiType("PROFILE_GRID_LIST", 10, "profile_grid_list");
        PROFILE_GRID_LIST = sideBarConst$ModuleUiType11;
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType12 = new SideBarConst$ModuleUiType("MORE_MODULE", 11, "more_module");
        MORE_MODULE = sideBarConst$ModuleUiType12;
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType13 = new SideBarConst$ModuleUiType("MORE_FUNCTION_VIEW_MODULE", 12, "more_function_view_module");
        MORE_FUNCTION_VIEW_MODULE = sideBarConst$ModuleUiType13;
        SideBarConst$ModuleUiType sideBarConst$ModuleUiType14 = new SideBarConst$ModuleUiType("BOTTOM_BUTTON_CELL", 13, "bottom_button_cell");
        BOTTOM_BUTTON_CELL = sideBarConst$ModuleUiType14;
        SideBarConst$ModuleUiType[] sideBarConst$ModuleUiTypeArr = {sideBarConst$ModuleUiType, sideBarConst$ModuleUiType2, sideBarConst$ModuleUiType3, sideBarConst$ModuleUiType4, sideBarConst$ModuleUiType5, sideBarConst$ModuleUiType6, sideBarConst$ModuleUiType7, sideBarConst$ModuleUiType8, sideBarConst$ModuleUiType9, sideBarConst$ModuleUiType10, sideBarConst$ModuleUiType11, sideBarConst$ModuleUiType12, sideBarConst$ModuleUiType13, sideBarConst$ModuleUiType14};
        $VALUES = sideBarConst$ModuleUiTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sideBarConst$ModuleUiTypeArr);
    }

    public static SideBarConst$ModuleUiType valueOf(String str) {
        return (SideBarConst$ModuleUiType) Enum.valueOf(SideBarConst$ModuleUiType.class, str);
    }

    public SideBarConst$ModuleUiType(String str, int i, String str2) {
        this.value = str2;
    }
}
