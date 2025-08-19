package com.bytedance.android.xr.business.rtcmanager.systemservice;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class RingMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RingMode[] $VALUES;
    public static final RingMode HANG_UP;
    public static final RingMode IDLE;
    public static final RingMode INCOMING;
    public static final RingMode ON_THE_CALL;

    public static EnumEntries<RingMode> getEntries() {
        return $ENTRIES;
    }

    public static RingMode[] values() {
        return (RingMode[]) $VALUES.clone();
    }

    static {
        RingMode ringMode = new RingMode("INCOMING", 0);
        INCOMING = ringMode;
        RingMode ringMode2 = new RingMode("ON_THE_CALL", 1);
        ON_THE_CALL = ringMode2;
        RingMode ringMode3 = new RingMode("HANG_UP", 2);
        HANG_UP = ringMode3;
        RingMode ringMode4 = new RingMode("IDLE", 3);
        IDLE = ringMode4;
        RingMode[] ringModeArr = {ringMode, ringMode2, ringMode3, ringMode4};
        $VALUES = ringModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ringModeArr);
    }

    public static RingMode valueOf(String str) {
        return (RingMode) Enum.valueOf(RingMode.class, str);
    }

    public RingMode(String str, int i) {
    }
}
