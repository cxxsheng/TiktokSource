package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UnlockType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UnlockType[] $VALUES;
    public static final UnlockType UNLOCK_PROGRESS;
    public final int type = 1;

    public static EnumEntries<UnlockType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static UnlockType[] values() {
        return (UnlockType[]) $VALUES.clone();
    }

    static {
        UnlockType unlockType = new UnlockType();
        UNLOCK_PROGRESS = unlockType;
        UnlockType[] unlockTypeArr = {unlockType};
        $VALUES = unlockTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(unlockTypeArr);
    }

    public static UnlockType valueOf(String str) {
        return (UnlockType) Enum.valueOf(UnlockType.class, str);
    }
}
