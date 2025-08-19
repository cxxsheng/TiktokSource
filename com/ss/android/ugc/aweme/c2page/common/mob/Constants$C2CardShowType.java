package com.ss.android.ugc.aweme.c2page.common.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class Constants$C2CardShowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Constants$C2CardShowType[] $VALUES;
    public static final Constants$C2CardShowType CACHE_BEFORE_REFRESH;
    public static final Constants$C2CardShowType DETAIL_PAGE_RETURN;
    public static final Constants$C2CardShowType HOT_INHERITANCE;
    public static final Constants$C2CardShowType HOT_ITEM_PLACEHOLDER;
    public static final Constants$C2CardShowType NEW_LOAD;
    public static final Constants$C2CardShowType OUT_OF_TIME_REFRESH;
    public static final Constants$C2CardShowType RETURN_DUAL_SCENE;
    public final String type;

    public static EnumEntries<Constants$C2CardShowType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static Constants$C2CardShowType[] values() {
        return (Constants$C2CardShowType[]) $VALUES.clone();
    }

    static {
        Constants$C2CardShowType constants$C2CardShowType = new Constants$C2CardShowType("RETURN_DUAL_SCENE", 0, "return_dual_scene");
        RETURN_DUAL_SCENE = constants$C2CardShowType;
        Constants$C2CardShowType constants$C2CardShowType2 = new Constants$C2CardShowType("DETAIL_PAGE_RETURN", 1, "detail_page_return");
        DETAIL_PAGE_RETURN = constants$C2CardShowType2;
        Constants$C2CardShowType constants$C2CardShowType3 = new Constants$C2CardShowType("CACHE_BEFORE_REFRESH", 2, "cache_before_refresh");
        CACHE_BEFORE_REFRESH = constants$C2CardShowType3;
        Constants$C2CardShowType constants$C2CardShowType4 = new Constants$C2CardShowType("OUT_OF_TIME_REFRESH", 3, "outoftime_refresh");
        OUT_OF_TIME_REFRESH = constants$C2CardShowType4;
        Constants$C2CardShowType constants$C2CardShowType5 = new Constants$C2CardShowType("NEW_LOAD", 4, "new_load");
        NEW_LOAD = constants$C2CardShowType5;
        Constants$C2CardShowType constants$C2CardShowType6 = new Constants$C2CardShowType("HOT_INHERITANCE", 5, "hot_inheritance");
        HOT_INHERITANCE = constants$C2CardShowType6;
        Constants$C2CardShowType constants$C2CardShowType7 = new Constants$C2CardShowType("HOT_ITEM_PLACEHOLDER", 6, "hot_item_placeholder");
        HOT_ITEM_PLACEHOLDER = constants$C2CardShowType7;
        Constants$C2CardShowType[] constants$C2CardShowTypeArr = {constants$C2CardShowType, constants$C2CardShowType2, constants$C2CardShowType3, constants$C2CardShowType4, constants$C2CardShowType5, constants$C2CardShowType6, constants$C2CardShowType7};
        $VALUES = constants$C2CardShowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(constants$C2CardShowTypeArr);
    }

    public static Constants$C2CardShowType valueOf(String str) {
        return (Constants$C2CardShowType) Enum.valueOf(Constants$C2CardShowType.class, str);
    }

    public Constants$C2CardShowType(String str, int i, String str2) {
        this.type = str2;
    }
}
