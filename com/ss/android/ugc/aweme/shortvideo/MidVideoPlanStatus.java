package com.ss.android.ugc.aweme.shortvideo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class MidVideoPlanStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MidVideoPlanStatus[] $VALUES;
    public static final MidVideoPlanStatus APPLYING;
    public static final MidVideoPlanStatus JOINED;
    public static final MidVideoPlanStatus NOT_JOINED;
    public final int value;

    public static EnumEntries<MidVideoPlanStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MidVideoPlanStatus[] values() {
        return (MidVideoPlanStatus[]) $VALUES.clone();
    }

    static {
        MidVideoPlanStatus midVideoPlanStatus = new MidVideoPlanStatus("JOINED", 0, 1);
        JOINED = midVideoPlanStatus;
        MidVideoPlanStatus midVideoPlanStatus2 = new MidVideoPlanStatus("APPLYING", 1, 2);
        APPLYING = midVideoPlanStatus2;
        MidVideoPlanStatus midVideoPlanStatus3 = new MidVideoPlanStatus("NOT_JOINED", 2, 3);
        NOT_JOINED = midVideoPlanStatus3;
        MidVideoPlanStatus[] midVideoPlanStatusArr = {midVideoPlanStatus, midVideoPlanStatus2, midVideoPlanStatus3};
        $VALUES = midVideoPlanStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(midVideoPlanStatusArr);
    }

    public static MidVideoPlanStatus valueOf(String str) {
        return (MidVideoPlanStatus) Enum.valueOf(MidVideoPlanStatus.class, str);
    }

    public MidVideoPlanStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
