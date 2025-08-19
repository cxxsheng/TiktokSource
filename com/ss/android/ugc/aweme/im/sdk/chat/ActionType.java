package com.ss.android.ugc.aweme.im.sdk.chat;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType DEFAULT;
    public static final ActionType OPEN_SCHEMA;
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
        ActionType actionType = new ActionType("DEFAULT", 0, 0);
        DEFAULT = actionType;
        ActionType actionType2 = new ActionType("OPEN_SCHEMA", 1, 1);
        OPEN_SCHEMA = actionType2;
        ActionType[] actionTypeArr = {actionType, actionType2};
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
