package com.ss.android.ugc.aweme.miniluna.idl.media;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class MiniLunaStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MiniLunaStatus[] $VALUES;
    public static final MiniLunaStatus MINI_LUNA_STATUS_DIVERSION;
    public final String status = "diversion";

    public static EnumEntries<MiniLunaStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static MiniLunaStatus[] values() {
        return (MiniLunaStatus[]) $VALUES.clone();
    }

    static {
        MiniLunaStatus miniLunaStatus = new MiniLunaStatus();
        MINI_LUNA_STATUS_DIVERSION = miniLunaStatus;
        MiniLunaStatus[] miniLunaStatusArr = {miniLunaStatus};
        $VALUES = miniLunaStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(miniLunaStatusArr);
    }

    public static MiniLunaStatus valueOf(String str) {
        return (MiniLunaStatus) Enum.valueOf(MiniLunaStatus.class, str);
    }
}
