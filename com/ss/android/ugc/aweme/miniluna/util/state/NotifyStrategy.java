package com.ss.android.ugc.aweme.miniluna.util.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NotifyStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NotifyStrategy[] $VALUES;
    public static final NotifyStrategy FAKE;
    public static final NotifyStrategy STRICT;

    public static EnumEntries<NotifyStrategy> getEntries() {
        return $ENTRIES;
    }

    public static NotifyStrategy[] values() {
        return (NotifyStrategy[]) $VALUES.clone();
    }

    static {
        NotifyStrategy notifyStrategy = new NotifyStrategy("FAKE", 0);
        FAKE = notifyStrategy;
        NotifyStrategy notifyStrategy2 = new NotifyStrategy("STRICT", 1);
        STRICT = notifyStrategy2;
        NotifyStrategy[] notifyStrategyArr = {notifyStrategy, notifyStrategy2};
        $VALUES = notifyStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(notifyStrategyArr);
    }

    public static NotifyStrategy valueOf(String str) {
        return (NotifyStrategy) Enum.valueOf(NotifyStrategy.class, str);
    }

    public NotifyStrategy(String str, int i) {
    }
}
