package com.bytedance.android.shopping.api.mall.categorytab.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class EnterPageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterPageType[] $VALUES;
    public static final EnterPageType MALL_APP_BACKGROUND;
    public static final EnterPageType MALL_AUTO_REFRESH;
    public static final EnterPageType MALL_BOTTOM_TAB;
    public static final EnterPageType MALL_GESTURE_BACK;
    public static final EnterPageType MALL_LANDING;
    public static final EnterPageType MALL_SLIDING_VIEW;
    public static final EnterPageType MALL_TAB_CATEGORY;
    public static final EnterPageType MALL_TAB_PANEL;
    public final String type;

    public static EnumEntries<EnterPageType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static EnterPageType[] values() {
        return (EnterPageType[]) $VALUES.clone();
    }

    static {
        EnterPageType enterPageType = new EnterPageType("MALL_TAB_CATEGORY", 0, "mall_tab_category");
        MALL_TAB_CATEGORY = enterPageType;
        EnterPageType enterPageType2 = new EnterPageType("MALL_TAB_PANEL", 1, "mall_tab_panel");
        MALL_TAB_PANEL = enterPageType2;
        EnterPageType enterPageType3 = new EnterPageType("MALL_SLIDING_VIEW", 2, "mall_sliding_view");
        MALL_SLIDING_VIEW = enterPageType3;
        EnterPageType enterPageType4 = new EnterPageType("MALL_LANDING", 3, "mall_landing");
        MALL_LANDING = enterPageType4;
        EnterPageType enterPageType5 = new EnterPageType("MALL_BOTTOM_TAB", 4, "mall_bottom_tab");
        MALL_BOTTOM_TAB = enterPageType5;
        EnterPageType enterPageType6 = new EnterPageType("MALL_APP_BACKGROUND", 5, "mall_app_background");
        MALL_APP_BACKGROUND = enterPageType6;
        EnterPageType enterPageType7 = new EnterPageType("MALL_GESTURE_BACK", 6, "mall_gesture_back");
        MALL_GESTURE_BACK = enterPageType7;
        EnterPageType enterPageType8 = new EnterPageType("MALL_AUTO_REFRESH", 7, "mall_auto_refresh");
        MALL_AUTO_REFRESH = enterPageType8;
        EnterPageType[] enterPageTypeArr = {enterPageType, enterPageType2, enterPageType3, enterPageType4, enterPageType5, enterPageType6, enterPageType7, enterPageType8};
        $VALUES = enterPageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterPageTypeArr);
    }

    public static EnterPageType valueOf(String str) {
        return (EnterPageType) Enum.valueOf(EnterPageType.class, str);
    }

    public EnterPageType(String str, int i, String str2) {
        this.type = str2;
    }
}
