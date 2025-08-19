package com.bytedance.kmp.livesdk.gift.platform.aio.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LockStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LockStatus[] $VALUES;
    public static final LockStatus IDLE;
    public static final LockStatus LOCK;
    public final int status;

    public static EnumEntries<LockStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static LockStatus[] values() {
        return (LockStatus[]) $VALUES.clone();
    }

    static {
        LockStatus lockStatus = new LockStatus("IDLE", 0, 0);
        IDLE = lockStatus;
        LockStatus lockStatus2 = new LockStatus("LOCK", 1, 1);
        LOCK = lockStatus2;
        LockStatus[] lockStatusArr = {lockStatus, lockStatus2};
        $VALUES = lockStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lockStatusArr);
    }

    public static LockStatus valueOf(String str) {
        return (LockStatus) Enum.valueOf(LockStatus.class, str);
    }

    public LockStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
