package com.bytedance.gamecp.cloudgame_impl.hybrid;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class LynxLoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LynxLoadStatus[] $VALUES;
    public static final LynxLoadStatus FAILED;
    public static final LynxLoadStatus INIT;
    public static final LynxLoadStatus LOADING;
    public static final LynxLoadStatus SUCCESS;

    public static EnumEntries<LynxLoadStatus> getEntries() {
        return $ENTRIES;
    }

    public static LynxLoadStatus[] values() {
        return (LynxLoadStatus[]) $VALUES.clone();
    }

    static {
        LynxLoadStatus lynxLoadStatus = new LynxLoadStatus("INIT", 0);
        INIT = lynxLoadStatus;
        LynxLoadStatus lynxLoadStatus2 = new LynxLoadStatus("LOADING", 1);
        LOADING = lynxLoadStatus2;
        LynxLoadStatus lynxLoadStatus3 = new LynxLoadStatus("SUCCESS", 2);
        SUCCESS = lynxLoadStatus3;
        LynxLoadStatus lynxLoadStatus4 = new LynxLoadStatus("FAILED", 3);
        FAILED = lynxLoadStatus4;
        LynxLoadStatus[] lynxLoadStatusArr = {lynxLoadStatus, lynxLoadStatus2, lynxLoadStatus3, lynxLoadStatus4};
        $VALUES = lynxLoadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lynxLoadStatusArr);
    }

    public static LynxLoadStatus valueOf(String str) {
        return (LynxLoadStatus) Enum.valueOf(LynxLoadStatus.class, str);
    }

    public LynxLoadStatus(String str, int i) {
    }
}
