package com.ss.android.ugc.aweme.collect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class CollectStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectStatus[] $VALUES;
    public static final CollectStatus COLLECTED;
    public static final CollectStatus UN_COLLECTED;
    public final int status;

    public static EnumEntries<CollectStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static CollectStatus[] values() {
        return (CollectStatus[]) $VALUES.clone();
    }

    static {
        CollectStatus collectStatus = new CollectStatus("COLLECTED", 0, 1);
        COLLECTED = collectStatus;
        CollectStatus collectStatus2 = new CollectStatus("UN_COLLECTED", 1, 0);
        UN_COLLECTED = collectStatus2;
        CollectStatus[] collectStatusArr = {collectStatus, collectStatus2};
        $VALUES = collectStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectStatusArr);
    }

    public static CollectStatus valueOf(String str) {
        return (CollectStatus) Enum.valueOf(CollectStatus.class, str);
    }

    public CollectStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
