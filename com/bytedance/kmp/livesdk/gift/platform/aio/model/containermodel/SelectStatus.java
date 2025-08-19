package com.bytedance.kmp.livesdk.gift.platform.aio.model.containermodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class SelectStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectStatus[] $VALUES;
    public static final SelectStatus IDLE;
    public static final SelectStatus LONG_PRESS;
    public static final SelectStatus SELECT;
    public final long status;

    public static EnumEntries<SelectStatus> getEntries() {
        return $ENTRIES;
    }

    public final long getStatus() {
        return this.status;
    }

    public static SelectStatus[] values() {
        return (SelectStatus[]) $VALUES.clone();
    }

    static {
        SelectStatus selectStatus = new SelectStatus("IDLE", 0, 0L);
        IDLE = selectStatus;
        SelectStatus selectStatus2 = new SelectStatus("SELECT", 1, 1L);
        SELECT = selectStatus2;
        SelectStatus selectStatus3 = new SelectStatus("LONG_PRESS", 2, 2L);
        LONG_PRESS = selectStatus3;
        SelectStatus[] selectStatusArr = {selectStatus, selectStatus2, selectStatus3};
        $VALUES = selectStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectStatusArr);
    }

    public static SelectStatus valueOf(String str) {
        return (SelectStatus) Enum.valueOf(SelectStatus.class, str);
    }

    public SelectStatus(String str, int i, long j) {
        this.status = j;
    }
}
