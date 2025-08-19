package com.bytedance.android.livesdk.rank.setting.participate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ParticipateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ParticipateStatus[] $VALUES;
    public static final ParticipateStatus Banned;
    public static final ParticipateStatus Exited;
    public static final ParticipateStatus Normal;
    public static final ParticipateStatus Rejoin;
    public final int value;

    public static EnumEntries<ParticipateStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ParticipateStatus[] values() {
        return (ParticipateStatus[]) $VALUES.clone();
    }

    static {
        ParticipateStatus participateStatus = new ParticipateStatus("Normal", 0, 0);
        Normal = participateStatus;
        ParticipateStatus participateStatus2 = new ParticipateStatus("Exited", 1, 1);
        Exited = participateStatus2;
        ParticipateStatus participateStatus3 = new ParticipateStatus("Rejoin", 2, 2);
        Rejoin = participateStatus3;
        ParticipateStatus participateStatus4 = new ParticipateStatus("Banned", 3, 3);
        Banned = participateStatus4;
        ParticipateStatus[] participateStatusArr = {participateStatus, participateStatus2, participateStatus3, participateStatus4};
        $VALUES = participateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(participateStatusArr);
    }

    public static ParticipateStatus valueOf(String str) {
        return (ParticipateStatus) Enum.valueOf(ParticipateStatus.class, str);
    }

    public ParticipateStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
