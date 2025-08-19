package com.bytedance.ies.security.traffic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NotifyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NotifyType[] $VALUES;
    public static final NotifyType ALL;
    public static final NotifyType LOSS;

    public static EnumEntries<NotifyType> getEntries() {
        return $ENTRIES;
    }

    public static NotifyType[] values() {
        return (NotifyType[]) $VALUES.clone();
    }

    static {
        NotifyType notifyType = new NotifyType("LOSS", 0);
        LOSS = notifyType;
        NotifyType notifyType2 = new NotifyType("ALL", 1);
        ALL = notifyType2;
        NotifyType[] notifyTypeArr = {notifyType, notifyType2};
        $VALUES = notifyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(notifyTypeArr);
    }

    public static NotifyType valueOf(String str) {
        return (NotifyType) Enum.valueOf(NotifyType.class, str);
    }

    public NotifyType(String str, int i) {
    }
}
