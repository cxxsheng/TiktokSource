package com.bytedance.android.shopping.store.tabkit.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class Action {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Action[] $VALUES;
    public static final Action ON_CREATE;
    public static final Action ON_DESTROY;

    public static EnumEntries<Action> getEntries() {
        return $ENTRIES;
    }

    public static Action[] values() {
        return (Action[]) $VALUES.clone();
    }

    static {
        Action action = new Action("ON_CREATE", 0);
        ON_CREATE = action;
        Action action2 = new Action("ON_DESTROY", 1);
        ON_DESTROY = action2;
        Action[] actionArr = {action, action2};
        $VALUES = actionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionArr);
    }

    public static Action valueOf(String str) {
        return (Action) Enum.valueOf(Action.class, str);
    }

    public Action(String str, int i) {
    }
}
