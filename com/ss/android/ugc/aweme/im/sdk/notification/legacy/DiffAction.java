package com.ss.android.ugc.aweme.im.sdk.notification.legacy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DiffAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DiffAction[] $VALUES;
    public static final DiffAction ADD;
    public static final DiffAction REMOVE;

    public static EnumEntries<DiffAction> getEntries() {
        return $ENTRIES;
    }

    public static DiffAction[] values() {
        return (DiffAction[]) $VALUES.clone();
    }

    static {
        DiffAction diffAction = new DiffAction("ADD", 0);
        ADD = diffAction;
        DiffAction diffAction2 = new DiffAction("REMOVE", 1);
        REMOVE = diffAction2;
        DiffAction[] diffActionArr = {diffAction, diffAction2};
        $VALUES = diffActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(diffActionArr);
    }

    public static DiffAction valueOf(String str) {
        return (DiffAction) Enum.valueOf(DiffAction.class, str);
    }

    public DiffAction(String str, int i) {
    }
}
