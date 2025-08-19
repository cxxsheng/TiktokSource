package com.ss.android.ugc.aweme.tools.draft.security.events;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType ADD;
    public static final ActionType DELETE;
    public static final ActionType UPDATE;
    public final String action;
    public final int type;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public final String getAction() {
        return this.action;
    }

    public final int getType() {
        return this.type;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("ADD", 0, "add", 1);
        ADD = actionType;
        ActionType actionType2 = new ActionType("DELETE", 1, "delete", 2);
        DELETE = actionType2;
        ActionType actionType3 = new ActionType("UPDATE", 2, "update", 3);
        UPDATE = actionType3;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i, String str2, int i2) {
        this.action = str2;
        this.type = i2;
    }
}
