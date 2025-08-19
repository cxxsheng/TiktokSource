package com.ss.android.ugc.aweme.bizmodule.diamond.cache.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class TriggerAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerAction[] $VALUES;
    public static final TriggerAction COLD_START;
    public static final TriggerAction INPAGE;

    public static EnumEntries<TriggerAction> getEntries() {
        return $ENTRIES;
    }

    public static TriggerAction[] values() {
        return (TriggerAction[]) $VALUES.clone();
    }

    static {
        TriggerAction triggerAction = new TriggerAction("COLD_START", 0);
        COLD_START = triggerAction;
        TriggerAction triggerAction2 = new TriggerAction("INPAGE", 1);
        INPAGE = triggerAction2;
        TriggerAction[] triggerActionArr = {triggerAction, triggerAction2};
        $VALUES = triggerActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerActionArr);
    }

    public static TriggerAction valueOf(String str) {
        return (TriggerAction) Enum.valueOf(TriggerAction.class, str);
    }

    public TriggerAction(String str, int i) {
    }
}
