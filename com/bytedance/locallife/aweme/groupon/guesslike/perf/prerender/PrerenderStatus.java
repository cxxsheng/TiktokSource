package com.bytedance.locallife.aweme.groupon.guesslike.perf.prerender;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PrerenderStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrerenderStatus[] $VALUES;
    public static final PrerenderStatus CARD_DATA_INVALID;
    public static final PrerenderStatus SCHEMA_INVALID;
    public static final PrerenderStatus SUCCESS_WITH_NEW;
    public static final PrerenderStatus SUCCESS_WITH_PRELOAD;

    public static EnumEntries<PrerenderStatus> getEntries() {
        return $ENTRIES;
    }

    public static PrerenderStatus[] values() {
        return (PrerenderStatus[]) $VALUES.clone();
    }

    static {
        PrerenderStatus prerenderStatus = new PrerenderStatus("SUCCESS_WITH_PRELOAD", 0);
        SUCCESS_WITH_PRELOAD = prerenderStatus;
        PrerenderStatus prerenderStatus2 = new PrerenderStatus("SUCCESS_WITH_NEW", 1);
        SUCCESS_WITH_NEW = prerenderStatus2;
        PrerenderStatus prerenderStatus3 = new PrerenderStatus("SCHEMA_INVALID", 2);
        SCHEMA_INVALID = prerenderStatus3;
        PrerenderStatus prerenderStatus4 = new PrerenderStatus("CARD_DATA_INVALID", 3);
        CARD_DATA_INVALID = prerenderStatus4;
        PrerenderStatus[] prerenderStatusArr = {prerenderStatus, prerenderStatus2, prerenderStatus3, prerenderStatus4};
        $VALUES = prerenderStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(prerenderStatusArr);
    }

    public static PrerenderStatus valueOf(String str) {
        return (PrerenderStatus) Enum.valueOf(PrerenderStatus.class, str);
    }

    public PrerenderStatus(String str, int i) {
    }
}
