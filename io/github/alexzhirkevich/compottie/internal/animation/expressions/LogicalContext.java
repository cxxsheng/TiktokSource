package io.github.alexzhirkevich.compottie.internal.animation.expressions;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class LogicalContext {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LogicalContext[] $VALUES;
    public static final LogicalContext And;
    public static final LogicalContext Compare;
    public static final LogicalContext Or;

    public static EnumEntries<LogicalContext> getEntries() {
        return $ENTRIES;
    }

    public static LogicalContext[] values() {
        return (LogicalContext[]) $VALUES.clone();
    }

    static {
        LogicalContext logicalContext = new LogicalContext("And", 0);
        And = logicalContext;
        LogicalContext logicalContext2 = new LogicalContext("Or", 1);
        Or = logicalContext2;
        LogicalContext logicalContext3 = new LogicalContext("Compare", 2);
        Compare = logicalContext3;
        LogicalContext[] logicalContextArr = {logicalContext, logicalContext2, logicalContext3};
        $VALUES = logicalContextArr;
        $ENTRIES = EnumEntriesKt.enumEntries(logicalContextArr);
    }

    public static LogicalContext valueOf(String str) {
        return (LogicalContext) Enum.valueOf(LogicalContext.class, str);
    }

    public LogicalContext(String str, int i) {
    }
}
