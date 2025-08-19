package com.bytedance.salamander.endlive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class REPLAY_STATUS {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ REPLAY_STATUS[] $VALUES;
    public static final REPLAY_STATUS NO_REPLAY;
    public static final REPLAY_STATUS REPLAY_CREATED;
    public static final REPLAY_STATUS REPLAY_GENERATING;
    public final int value;

    public static EnumEntries<REPLAY_STATUS> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static REPLAY_STATUS[] values() {
        return (REPLAY_STATUS[]) $VALUES.clone();
    }

    static {
        REPLAY_STATUS replay_status = new REPLAY_STATUS("NO_REPLAY", 0, 0);
        NO_REPLAY = replay_status;
        REPLAY_STATUS replay_status2 = new REPLAY_STATUS("REPLAY_GENERATING", 1, 1);
        REPLAY_GENERATING = replay_status2;
        REPLAY_STATUS replay_status3 = new REPLAY_STATUS("REPLAY_CREATED", 2, 2);
        REPLAY_CREATED = replay_status3;
        REPLAY_STATUS[] replay_statusArr = {replay_status, replay_status2, replay_status3};
        $VALUES = replay_statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replay_statusArr);
    }

    public static REPLAY_STATUS valueOf(String str) {
        return (REPLAY_STATUS) Enum.valueOf(REPLAY_STATUS.class, str);
    }

    public REPLAY_STATUS(String str, int i, int i2) {
        this.value = i2;
    }
}
