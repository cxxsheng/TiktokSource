package com.bytedance.android.livesdkapi.depend.message;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class Action {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Action[] $VALUES;
    public static final Action ACTION_FINISH;
    public static final Action ACTION_START;
    public final int value;

    public static EnumEntries<Action> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static Action[] values() {
        return (Action[]) $VALUES.clone();
    }

    static {
        Action action = new Action("ACTION_START", 0, 0);
        ACTION_START = action;
        Action action2 = new Action("ACTION_FINISH", 1, 1);
        ACTION_FINISH = action2;
        Action[] actionArr = {action, action2};
        $VALUES = actionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionArr);
    }

    public static Action valueOf(String str) {
        return (Action) Enum.valueOf(Action.class, str);
    }

    public Action(String str, int i, int i2) {
        this.value = i2;
    }
}
