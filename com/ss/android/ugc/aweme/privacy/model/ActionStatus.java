package com.ss.android.ugc.aweme.privacy.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ActionStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionStatus[] $VALUES;
    public static final ActionStatus GRAYED;
    public static final ActionStatus HIDDEN;
    public static final ActionStatus NORMAL;

    public static EnumEntries<ActionStatus> getEntries() {
        return $ENTRIES;
    }

    public static ActionStatus[] values() {
        return (ActionStatus[]) $VALUES.clone();
    }

    static {
        ActionStatus actionStatus = new ActionStatus("NORMAL", 0);
        NORMAL = actionStatus;
        ActionStatus actionStatus2 = new ActionStatus("GRAYED", 1);
        GRAYED = actionStatus2;
        ActionStatus actionStatus3 = new ActionStatus("HIDDEN", 2);
        HIDDEN = actionStatus3;
        ActionStatus[] actionStatusArr = {actionStatus, actionStatus2, actionStatus3};
        $VALUES = actionStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionStatusArr);
    }

    public static ActionStatus valueOf(String str) {
        return (ActionStatus) Enum.valueOf(ActionStatus.class, str);
    }

    public ActionStatus(String str, int i) {
    }
}
