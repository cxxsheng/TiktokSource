package com.ss.android.ugc.aweme.detail.ultra.context;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class TriggerMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerMethod[] $VALUES;
    public static final TriggerMethod AUTO;
    public static final TriggerMethod MANUAL;

    public static EnumEntries<TriggerMethod> getEntries() {
        return $ENTRIES;
    }

    public static TriggerMethod[] values() {
        return (TriggerMethod[]) $VALUES.clone();
    }

    static {
        TriggerMethod triggerMethod = new TriggerMethod("MANUAL", 0);
        MANUAL = triggerMethod;
        TriggerMethod triggerMethod2 = new TriggerMethod("AUTO", 1);
        AUTO = triggerMethod2;
        TriggerMethod[] triggerMethodArr = {triggerMethod, triggerMethod2};
        $VALUES = triggerMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerMethodArr);
    }

    public static TriggerMethod valueOf(String str) {
        return (TriggerMethod) Enum.valueOf(TriggerMethod.class, str);
    }

    public TriggerMethod(String str, int i) {
    }
}
