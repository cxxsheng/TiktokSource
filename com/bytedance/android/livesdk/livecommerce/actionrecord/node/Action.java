package com.bytedance.android.livesdk.livecommerce.actionrecord.node;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class Action {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Action[] $VALUES;
    public static final Action ENTER_FROM_RELATED_INFO;
    public static final Action ENTER_FROM_RELATED_INFO_FAIL;
    public static final Action GOODS_CARD_HOT_ATMOSPHERE_DATA_ERR;
    public static final Action GOODS_CARD_PIC_FAIL;
    public static final Action GOODS_CARD_RELATED_INFO;
    public static final Action GOODS_CARD_RELATED_INFO_FAIL;
    public static final Action SHOP_LIST_DATA_FROM;
    public static final Action SHOP_LIST_HOT_ATMOSPHERE_DATA_ERR;
    public static final Action SHOP_LIST_OPEN;
    public static final Action SHOP_LIST_PIC_FAIL;
    public static final Action SHOP_LIST_RELATED_INFO;
    public static final Action SHOP_LIST_RELATED_INFO_FAIL;
    public final String action;
    public final String module;

    public static EnumEntries<Action> getEntries() {
        return $ENTRIES;
    }

    public final String getAction() {
        return this.action;
    }

    public final String getModule() {
        return this.module;
    }

    public static Action[] values() {
        return (Action[]) $VALUES.clone();
    }

    static {
        Action action = new Action("SHOP_LIST_OPEN", 0, "shop_list", "open_list");
        SHOP_LIST_OPEN = action;
        Action action2 = new Action("SHOP_LIST_PIC_FAIL", 1, "shop_list", "pic_fail");
        SHOP_LIST_PIC_FAIL = action2;
        Action action3 = new Action("SHOP_LIST_HOT_ATMOSPHERE_DATA_ERR", 2, "shop_list", "hot_atmosphere_data_err");
        SHOP_LIST_HOT_ATMOSPHERE_DATA_ERR = action3;
        Action action4 = new Action("SHOP_LIST_RELATED_INFO", 3, "shop_list", "request_related_info");
        SHOP_LIST_RELATED_INFO = action4;
        Action action5 = new Action("SHOP_LIST_RELATED_INFO_FAIL", 4, "shop_list", "request_related_info_exceed_max_length");
        SHOP_LIST_RELATED_INFO_FAIL = action5;
        Action action6 = new Action("SHOP_LIST_DATA_FROM", 5, "shop_list", "data_from");
        SHOP_LIST_DATA_FROM = action6;
        Action action7 = new Action("GOODS_CARD_PIC_FAIL", 6, "goods_card", "pic_fail");
        GOODS_CARD_PIC_FAIL = action7;
        Action action8 = new Action("GOODS_CARD_HOT_ATMOSPHERE_DATA_ERR", 7, "goods_card", "hot_atmosphere_data_err");
        GOODS_CARD_HOT_ATMOSPHERE_DATA_ERR = action8;
        Action action9 = new Action("GOODS_CARD_RELATED_INFO", 8, "goods_card", "request_related_info");
        GOODS_CARD_RELATED_INFO = action9;
        Action action10 = new Action("GOODS_CARD_RELATED_INFO_FAIL", 9, "goods_card", "request_related_info_exceed_max_length");
        GOODS_CARD_RELATED_INFO_FAIL = action10;
        Action action11 = new Action("ENTER_FROM_RELATED_INFO", 10, "enter_room", "request_related_info");
        ENTER_FROM_RELATED_INFO = action11;
        Action action12 = new Action("ENTER_FROM_RELATED_INFO_FAIL", 11, "enter_room", "request_related_info_exceed_max_length");
        ENTER_FROM_RELATED_INFO_FAIL = action12;
        Action[] actionArr = {action, action2, action3, action4, action5, action6, action7, action8, action9, action10, action11, action12};
        $VALUES = actionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionArr);
    }

    public static Action valueOf(String str) {
        return (Action) Enum.valueOf(Action.class, str);
    }

    public Action(String str, int i, String str2, String str3) {
        this.module = str2;
        this.action = str3;
    }
}
