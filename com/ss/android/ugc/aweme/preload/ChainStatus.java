package com.ss.android.ugc.aweme.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class ChainStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChainStatus[] $VALUES;
    public static final ChainStatus BLOCK;
    public static final ChainStatus IGNORE;
    public static final ChainStatus PASS;

    public static EnumEntries<ChainStatus> getEntries() {
        return $ENTRIES;
    }

    public static ChainStatus[] values() {
        return (ChainStatus[]) $VALUES.clone();
    }

    static {
        ChainStatus chainStatus = new ChainStatus("BLOCK", 0);
        BLOCK = chainStatus;
        ChainStatus chainStatus2 = new ChainStatus("PASS", 1);
        PASS = chainStatus2;
        ChainStatus chainStatus3 = new ChainStatus("IGNORE", 2);
        IGNORE = chainStatus3;
        ChainStatus[] chainStatusArr = {chainStatus, chainStatus2, chainStatus3};
        $VALUES = chainStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chainStatusArr);
    }

    public static ChainStatus valueOf(String str) {
        return (ChainStatus) Enum.valueOf(ChainStatus.class, str);
    }

    public ChainStatus(String str, int i) {
    }
}
