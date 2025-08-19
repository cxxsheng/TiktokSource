package com.ss.android.ugc.aweme.log;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType CANCEL;
    public static final ActionType COMPLETE;
    public static final ActionType ERROR;
    public static final ActionType START;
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
        ActionType actionType = new ActionType("START", 0, "on_subscribe");
        START = actionType;
        ActionType actionType2 = new ActionType("ERROR", 1, "on_error");
        ERROR = actionType2;
        ActionType actionType3 = new ActionType("COMPLETE", 2, "on_complete");
        COMPLETE = actionType3;
        ActionType actionType4 = new ActionType("CANCEL", 3, "on_dispose");
        CANCEL = actionType4;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4};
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
