package com.bytedance.android.livesdk.livecommerce.promotioncard.dynamic.dynamicslotcarry.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ABType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ABType[] $VALUES;
    public static final ABType GOODS_LIST_RELATED_HORIZONTAL_MODULE;
    public static final ABType GOODS_LIST_RELATED_SEARCH_HINT;
    public static final ABType GOODS_LIST_RELATED_TAB_DEFAULT;
    public static final ABType GOODS_LIST_RELATED_TAB_HIGHLIGHT;
    public final String type;

    public static EnumEntries<ABType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ABType[] values() {
        return (ABType[]) $VALUES.clone();
    }

    static {
        ABType aBType = new ABType("GOODS_LIST_RELATED_HORIZONTAL_MODULE", 0, "goods_list_related_horizontal_module");
        GOODS_LIST_RELATED_HORIZONTAL_MODULE = aBType;
        ABType aBType2 = new ABType("GOODS_LIST_RELATED_TAB_DEFAULT", 1, "goods_list_related_tab_default");
        GOODS_LIST_RELATED_TAB_DEFAULT = aBType2;
        ABType aBType3 = new ABType("GOODS_LIST_RELATED_TAB_HIGHLIGHT", 2, "goods_list_related_tab_highlight");
        GOODS_LIST_RELATED_TAB_HIGHLIGHT = aBType3;
        ABType aBType4 = new ABType("GOODS_LIST_RELATED_SEARCH_HINT", 3, "goods_list_related_search_hint");
        GOODS_LIST_RELATED_SEARCH_HINT = aBType4;
        ABType[] aBTypeArr = {aBType, aBType2, aBType3, aBType4};
        $VALUES = aBTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aBTypeArr);
    }

    public static ABType valueOf(String str) {
        return (ABType) Enum.valueOf(ABType.class, str);
    }

    public ABType(String str, int i, String str2) {
        this.type = str2;
    }
}
