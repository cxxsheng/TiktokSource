package com.bytedance.android.shopping.commentv3.action;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType ALERT;
    public static final ActionType CACHE_UPDATE;
    public static final ActionType COMMENT_REPLY;
    public static final ActionType ENTER_BIG_PIC;
    public static final ActionType ENTER_MEANINGLESS;
    public static final ActionType ENTER_PRODUCT_DETAIL;
    public static final ActionType FETCH;
    public static final ActionType FETCH_COMMENT;
    public static final ActionType FILTER_EXPAND;
    public static final ActionType GROUP;
    public static final ActionType OPEN_SCHEMA;
    public static final ActionType OPEN_SHEET_PANEL;
    public static final ActionType REFRESH;
    public static final ActionType SLICE_UPDATE;
    public static final ActionType STORE_UPDATE;
    public static final ActionType TOAST;
    public static final ActionType TRACKER;
    public final String type;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("GROUP", 0, "Group");
        GROUP = actionType;
        ActionType actionType2 = new ActionType("TRACKER", 1, "Tracker");
        TRACKER = actionType2;
        ActionType actionType3 = new ActionType("FETCH", 2, "Fetch");
        FETCH = actionType3;
        ActionType actionType4 = new ActionType("ALERT", 3, "Alert");
        ALERT = actionType4;
        ActionType actionType5 = new ActionType("TOAST", 4, "Toast");
        TOAST = actionType5;
        ActionType actionType6 = new ActionType("REFRESH", 5, "Refresh");
        REFRESH = actionType6;
        ActionType actionType7 = new ActionType("OPEN_SCHEMA", 6, "OpenSchema");
        OPEN_SCHEMA = actionType7;
        ActionType actionType8 = new ActionType("SLICE_UPDATE", 7, "SliceUpdate");
        SLICE_UPDATE = actionType8;
        ActionType actionType9 = new ActionType("STORE_UPDATE", 8, "StoreUpdate");
        STORE_UPDATE = actionType9;
        ActionType actionType10 = new ActionType("CACHE_UPDATE", 9, "CacheUpdate");
        CACHE_UPDATE = actionType10;
        ActionType actionType11 = new ActionType("FETCH_COMMENT", 10, "FetchComment");
        FETCH_COMMENT = actionType11;
        ActionType actionType12 = new ActionType("FILTER_EXPAND", 11, "ExpandAnim");
        FILTER_EXPAND = actionType12;
        ActionType actionType13 = new ActionType("ENTER_BIG_PIC", 12, "EnterBigPic");
        ENTER_BIG_PIC = actionType13;
        ActionType actionType14 = new ActionType("COMMENT_REPLY", 13, "OpenReplyPanel");
        COMMENT_REPLY = actionType14;
        ActionType actionType15 = new ActionType("ENTER_PRODUCT_DETAIL", 14, "EnterProductDetail");
        ENTER_PRODUCT_DETAIL = actionType15;
        ActionType actionType16 = new ActionType("ENTER_MEANINGLESS", 15, "EnterMeaninglessPage");
        ENTER_MEANINGLESS = actionType16;
        ActionType actionType17 = new ActionType("OPEN_SHEET_PANEL", 16, "OpenSheetPanel");
        OPEN_SHEET_PANEL = actionType17;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5, actionType6, actionType7, actionType8, actionType9, actionType10, actionType11, actionType12, actionType13, actionType14, actionType15, actionType16, actionType17};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i, String str2) {
        this.type = str2;
    }
}
