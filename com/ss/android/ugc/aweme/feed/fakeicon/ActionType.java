package com.ss.android.ugc.aweme.feed.fakeicon;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType DIGG;
    public static final ActionType FINISH;
    public static final ActionType FOLLOW;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("FOLLOW", 0);
        FOLLOW = actionType;
        ActionType actionType2 = new ActionType("DIGG", 1);
        DIGG = actionType2;
        ActionType actionType3 = new ActionType("FINISH", 2);
        FINISH = actionType3;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i) {
    }
}
