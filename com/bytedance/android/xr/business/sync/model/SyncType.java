package com.bytedance.android.xr.business.sync.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class SyncType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SyncType[] $VALUES;
    public static final SyncType ACTION;
    public static final SyncType BASIC_INFO;
    public static final SyncType ROOM_INFO;
    public final int value;

    public static EnumEntries<SyncType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SyncType[] values() {
        return (SyncType[]) $VALUES.clone();
    }

    static {
        SyncType syncType = new SyncType("BASIC_INFO", 0, 0);
        BASIC_INFO = syncType;
        SyncType syncType2 = new SyncType("ACTION", 1, 1);
        ACTION = syncType2;
        SyncType syncType3 = new SyncType("ROOM_INFO", 2, 2);
        ROOM_INFO = syncType3;
        SyncType[] syncTypeArr = {syncType, syncType2, syncType3};
        $VALUES = syncTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(syncTypeArr);
    }

    public static SyncType valueOf(String str) {
        return (SyncType) Enum.valueOf(SyncType.class, str);
    }

    public SyncType(String str, int i, int i2) {
        this.value = i2;
    }
}
