package com.ss.android.ugc.aweme.im.group.api.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType BOOK;
    public static final ActionType CHAT_INVITE;
    public static final ActionType DEFAULT;
    public static final ActionType GROUP_SETTING_INVITE;
    public static final ActionType INCENTIVE_INVITE;
    public static final ActionType LOOK;
    public static final ActionType MANAGE;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("GROUP_SETTING_INVITE", 0);
        GROUP_SETTING_INVITE = actionType;
        ActionType actionType2 = new ActionType("MANAGE", 1);
        MANAGE = actionType2;
        ActionType actionType3 = new ActionType("CHAT_INVITE", 2);
        CHAT_INVITE = actionType3;
        ActionType actionType4 = new ActionType("BOOK", 3);
        BOOK = actionType4;
        ActionType actionType5 = new ActionType("LOOK", 4);
        LOOK = actionType5;
        ActionType actionType6 = new ActionType("INCENTIVE_INVITE", 5);
        INCENTIVE_INVITE = actionType6;
        ActionType actionType7 = new ActionType("DEFAULT", 6);
        DEFAULT = actionType7;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5, actionType6, actionType7};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i) {
    }
}
