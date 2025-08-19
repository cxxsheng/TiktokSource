package com.ss.android.ugc.aweme.privacy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class DismissAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DismissAction[] $VALUES;
    public static final DismissAction CANCEL;
    public static final DismissAction CLOSE;
    public static final DismissAction CONFIRM;

    public static EnumEntries<DismissAction> getEntries() {
        return $ENTRIES;
    }

    public static DismissAction[] values() {
        return (DismissAction[]) $VALUES.clone();
    }

    static {
        DismissAction dismissAction = new DismissAction("CANCEL", 0);
        CANCEL = dismissAction;
        DismissAction dismissAction2 = new DismissAction("CONFIRM", 1);
        CONFIRM = dismissAction2;
        DismissAction dismissAction3 = new DismissAction("CLOSE", 2);
        CLOSE = dismissAction3;
        DismissAction[] dismissActionArr = {dismissAction, dismissAction2, dismissAction3};
        $VALUES = dismissActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dismissActionArr);
    }

    public static DismissAction valueOf(String str) {
        return (DismissAction) Enum.valueOf(DismissAction.class, str);
    }

    public DismissAction(String str, int i) {
    }
}
