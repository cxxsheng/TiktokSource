package com.ss.android.ugc.aweme.im.business.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType CREATE_GROUP;
    public static final ActionType FORMAT;
    public static final ActionType FORMAT_V2;
    public static final ActionType JOIN_GROUP;
    public static final ActionType PET_AI;
    public final int value;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("JOIN_GROUP", 0, 1);
        JOIN_GROUP = actionType;
        ActionType actionType2 = new ActionType("CREATE_GROUP", 1, 2);
        CREATE_GROUP = actionType2;
        ActionType actionType3 = new ActionType("FORMAT", 2, 3);
        FORMAT = actionType3;
        ActionType actionType4 = new ActionType("FORMAT_V2", 3, 4);
        FORMAT_V2 = actionType4;
        ActionType actionType5 = new ActionType("PET_AI", 4, 5);
        PET_AI = actionType5;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i, int i2) {
        this.value = i2;
    }
}
