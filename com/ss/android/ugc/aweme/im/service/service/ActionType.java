package com.ss.android.ugc.aweme.im.service.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType ACTION_TYPE_CALL_AUDIO;
    public static final ActionType ACTION_TYPE_CALL_VIDEO;
    public static final ActionType ACTION_TYPE_CHAT;
    public static final ActionType ACTION_TYPE_INTERACTIVE;
    public static final ActionType ACTION_TYPE_REPLY;
    public static final ActionType ACTION_TYPE_UNKNOWN;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("ACTION_TYPE_UNKNOWN", 0);
        ACTION_TYPE_UNKNOWN = actionType;
        ActionType actionType2 = new ActionType("ACTION_TYPE_CALL_VIDEO", 1);
        ACTION_TYPE_CALL_VIDEO = actionType2;
        ActionType actionType3 = new ActionType("ACTION_TYPE_CALL_AUDIO", 2);
        ACTION_TYPE_CALL_AUDIO = actionType3;
        ActionType actionType4 = new ActionType("ACTION_TYPE_REPLY", 3);
        ACTION_TYPE_REPLY = actionType4;
        ActionType actionType5 = new ActionType("ACTION_TYPE_CHAT", 4);
        ACTION_TYPE_CHAT = actionType5;
        ActionType actionType6 = new ActionType("ACTION_TYPE_INTERACTIVE", 5);
        ACTION_TYPE_INTERACTIVE = actionType6;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5, actionType6};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i) {
    }
}
