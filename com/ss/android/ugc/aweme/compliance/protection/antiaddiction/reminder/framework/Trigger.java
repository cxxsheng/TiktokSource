package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.framework;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class Trigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Trigger[] $VALUES;
    public static final Trigger AWEME_CHANGED;
    public static final Trigger STATISTIC_UPDATE;

    public static EnumEntries<Trigger> getEntries() {
        return $ENTRIES;
    }

    public static Trigger[] values() {
        return (Trigger[]) $VALUES.clone();
    }

    static {
        Trigger trigger = new Trigger("STATISTIC_UPDATE", 0);
        STATISTIC_UPDATE = trigger;
        Trigger trigger2 = new Trigger("AWEME_CHANGED", 1);
        AWEME_CHANGED = trigger2;
        Trigger[] triggerArr = {trigger, trigger2};
        $VALUES = triggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerArr);
    }

    public static Trigger valueOf(String str) {
        return (Trigger) Enum.valueOf(Trigger.class, str);
    }

    public Trigger(String str, int i) {
    }
}
