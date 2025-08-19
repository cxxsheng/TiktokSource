package com.bytedance.android.xr.group.room;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class UpdateAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateAction[] $VALUES;
    public static final UpdateAction ADD;
    public static final UpdateAction DELETE;
    public static final UpdateAction UPDATE;

    public static EnumEntries<UpdateAction> getEntries() {
        return $ENTRIES;
    }

    public static UpdateAction[] values() {
        return (UpdateAction[]) $VALUES.clone();
    }

    static {
        UpdateAction updateAction = new UpdateAction("ADD", 0);
        ADD = updateAction;
        UpdateAction updateAction2 = new UpdateAction("DELETE", 1);
        DELETE = updateAction2;
        UpdateAction updateAction3 = new UpdateAction("UPDATE", 2);
        UPDATE = updateAction3;
        UpdateAction[] updateActionArr = {updateAction, updateAction2, updateAction3};
        $VALUES = updateActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateActionArr);
    }

    public static UpdateAction valueOf(String str) {
        return (UpdateAction) Enum.valueOf(UpdateAction.class, str);
    }

    public UpdateAction(String str, int i) {
    }
}
