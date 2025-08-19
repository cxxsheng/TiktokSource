package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class SyncCMD {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SyncCMD[] $VALUES;
    public static final SyncCMD ACK;
    public static final SyncCMD ASK;
    public static final SyncCMD SYNC;
    public static final SyncCMD SYNC_ASK;
    public final String value;

    public static EnumEntries<SyncCMD> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SyncCMD[] values() {
        return (SyncCMD[]) $VALUES.clone();
    }

    static {
        SyncCMD syncCMD = new SyncCMD("ASK", 0, "ASK");
        ASK = syncCMD;
        SyncCMD syncCMD2 = new SyncCMD("SYNC", 1, "SYNC");
        SYNC = syncCMD2;
        SyncCMD syncCMD3 = new SyncCMD("SYNC_ASK", 2, "SYNC+ASK");
        SYNC_ASK = syncCMD3;
        SyncCMD syncCMD4 = new SyncCMD("ACK", 3, "ACK");
        ACK = syncCMD4;
        SyncCMD[] syncCMDArr = {syncCMD, syncCMD2, syncCMD3, syncCMD4};
        $VALUES = syncCMDArr;
        $ENTRIES = EnumEntriesKt.enumEntries(syncCMDArr);
    }

    public static SyncCMD valueOf(String str) {
        return (SyncCMD) Enum.valueOf(SyncCMD.class, str);
    }

    public SyncCMD(String str, int i, String str2) {
        this.value = str2;
    }
}
