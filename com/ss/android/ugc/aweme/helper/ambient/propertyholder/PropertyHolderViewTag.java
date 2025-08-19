package com.ss.android.ugc.aweme.helper.ambient.propertyholder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class PropertyHolderViewTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PropertyHolderViewTag[] $VALUES;
    public static final PropertyHolderViewTag BACK_ICON;
    public static final PropertyHolderViewTag CLEAR_BUTTON;
    public static final PropertyHolderViewTag GAP_STATUS_BAR;
    public static final PropertyHolderViewTag ICON_DIVIDER;
    public static final PropertyHolderViewTag INPUT_CONTAINER;
    public static final PropertyHolderViewTag INPUT_VIEW;
    public static final PropertyHolderViewTag LAYOUT_SEARCH_CONTAINER;
    public static final PropertyHolderViewTag LINE_DIVIDER;
    public static final PropertyHolderViewTag NESTED_REFRESH_LAYOUT;
    public static final PropertyHolderViewTag QUALITY_UPGRADE_BG;
    public static final PropertyHolderViewTag SCAN_BUTTON;
    public static final PropertyHolderViewTag SEARCH_BAR;
    public static final PropertyHolderViewTag SEARCH_BAR_BACKGROUND;
    public static final PropertyHolderViewTag SEARCH_BAR_ROOT;
    public static final PropertyHolderViewTag SEARCH_BUTTON;
    public static final PropertyHolderViewTag SEARCH_ICON;
    public static final PropertyHolderViewTag TAB_LAYOUT;

    public static EnumEntries<PropertyHolderViewTag> getEntries() {
        return $ENTRIES;
    }

    public static PropertyHolderViewTag[] values() {
        return (PropertyHolderViewTag[]) $VALUES.clone();
    }

    static {
        PropertyHolderViewTag propertyHolderViewTag = new PropertyHolderViewTag("BACK_ICON", 0);
        BACK_ICON = propertyHolderViewTag;
        PropertyHolderViewTag propertyHolderViewTag2 = new PropertyHolderViewTag("INPUT_VIEW", 1);
        INPUT_VIEW = propertyHolderViewTag2;
        PropertyHolderViewTag propertyHolderViewTag3 = new PropertyHolderViewTag("CLEAR_BUTTON", 2);
        CLEAR_BUTTON = propertyHolderViewTag3;
        PropertyHolderViewTag propertyHolderViewTag4 = new PropertyHolderViewTag("SCAN_BUTTON", 3);
        SCAN_BUTTON = propertyHolderViewTag4;
        PropertyHolderViewTag propertyHolderViewTag5 = new PropertyHolderViewTag("SEARCH_BUTTON", 4);
        SEARCH_BUTTON = propertyHolderViewTag5;
        PropertyHolderViewTag propertyHolderViewTag6 = new PropertyHolderViewTag("SEARCH_ICON", 5);
        SEARCH_ICON = propertyHolderViewTag6;
        PropertyHolderViewTag propertyHolderViewTag7 = new PropertyHolderViewTag("SEARCH_BAR", 6);
        SEARCH_BAR = propertyHolderViewTag7;
        PropertyHolderViewTag propertyHolderViewTag8 = new PropertyHolderViewTag("INPUT_CONTAINER", 7);
        INPUT_CONTAINER = propertyHolderViewTag8;
        PropertyHolderViewTag propertyHolderViewTag9 = new PropertyHolderViewTag("GAP_STATUS_BAR", 8);
        GAP_STATUS_BAR = propertyHolderViewTag9;
        PropertyHolderViewTag propertyHolderViewTag10 = new PropertyHolderViewTag("SEARCH_BAR_ROOT", 9);
        SEARCH_BAR_ROOT = propertyHolderViewTag10;
        PropertyHolderViewTag propertyHolderViewTag11 = new PropertyHolderViewTag("NESTED_REFRESH_LAYOUT", 10);
        NESTED_REFRESH_LAYOUT = propertyHolderViewTag11;
        PropertyHolderViewTag propertyHolderViewTag12 = new PropertyHolderViewTag("SEARCH_BAR_BACKGROUND", 11);
        SEARCH_BAR_BACKGROUND = propertyHolderViewTag12;
        PropertyHolderViewTag propertyHolderViewTag13 = new PropertyHolderViewTag("ICON_DIVIDER", 12);
        ICON_DIVIDER = propertyHolderViewTag13;
        PropertyHolderViewTag propertyHolderViewTag14 = new PropertyHolderViewTag("QUALITY_UPGRADE_BG", 13);
        QUALITY_UPGRADE_BG = propertyHolderViewTag14;
        PropertyHolderViewTag propertyHolderViewTag15 = new PropertyHolderViewTag("TAB_LAYOUT", 14);
        TAB_LAYOUT = propertyHolderViewTag15;
        PropertyHolderViewTag propertyHolderViewTag16 = new PropertyHolderViewTag("LINE_DIVIDER", 15);
        LINE_DIVIDER = propertyHolderViewTag16;
        PropertyHolderViewTag propertyHolderViewTag17 = new PropertyHolderViewTag("LAYOUT_SEARCH_CONTAINER", 16);
        LAYOUT_SEARCH_CONTAINER = propertyHolderViewTag17;
        PropertyHolderViewTag[] propertyHolderViewTagArr = {propertyHolderViewTag, propertyHolderViewTag2, propertyHolderViewTag3, propertyHolderViewTag4, propertyHolderViewTag5, propertyHolderViewTag6, propertyHolderViewTag7, propertyHolderViewTag8, propertyHolderViewTag9, propertyHolderViewTag10, propertyHolderViewTag11, propertyHolderViewTag12, propertyHolderViewTag13, propertyHolderViewTag14, propertyHolderViewTag15, propertyHolderViewTag16, propertyHolderViewTag17};
        $VALUES = propertyHolderViewTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(propertyHolderViewTagArr);
    }

    public static PropertyHolderViewTag valueOf(String str) {
        return (PropertyHolderViewTag) Enum.valueOf(PropertyHolderViewTag.class, str);
    }

    public PropertyHolderViewTag(String str, int i) {
    }
}
