package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header;

import X.C19243910Ag;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType APPOINTMENT;
    public static final C19243910Ag Companion;
    public static final ActionType NO_MATCH;
    public static final ActionType REFRESH;
    public static final ActionType REFRESH_OVER;
    public static final ActionType SCHEMA;
    public final int type;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.10Ag] */
    static {
        ActionType actionType = new ActionType("NO_MATCH", 0, -1);
        NO_MATCH = actionType;
        ActionType actionType2 = new ActionType("APPOINTMENT", 1, 0);
        APPOINTMENT = actionType2;
        ActionType actionType3 = new ActionType("REFRESH", 2, 1);
        REFRESH = actionType3;
        ActionType actionType4 = new ActionType("SCHEMA", 3, 2);
        SCHEMA = actionType4;
        ActionType actionType5 = new ActionType("REFRESH_OVER", 4, 3);
        REFRESH_OVER = actionType5;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
        Companion = new Object() { // from class: X.10Ag
        };
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i, int i2) {
        this.type = i2;
    }
}
