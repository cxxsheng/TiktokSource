package com.ss.android.ugc.aweme.search.ai.commonbiz.tts;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class EndStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EndStatus[] $VALUES;
    public static final EndStatus END_NETWORK_ERROR;
    public static final EndStatus END_NORMAL;
    public static final EndStatus NONE;
    public final int value;

    public static EnumEntries<EndStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EndStatus[] values() {
        return (EndStatus[]) $VALUES.clone();
    }

    static {
        EndStatus endStatus = new EndStatus("NONE", 0, 0);
        NONE = endStatus;
        EndStatus endStatus2 = new EndStatus("END_NORMAL", 1, 1);
        END_NORMAL = endStatus2;
        EndStatus endStatus3 = new EndStatus("END_NETWORK_ERROR", 2, 2);
        END_NETWORK_ERROR = endStatus3;
        EndStatus[] endStatusArr = {endStatus, endStatus2, endStatus3};
        $VALUES = endStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(endStatusArr);
    }

    public static EndStatus valueOf(String str) {
        return (EndStatus) Enum.valueOf(EndStatus.class, str);
    }

    public EndStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
