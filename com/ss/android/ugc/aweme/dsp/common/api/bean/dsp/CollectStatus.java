package com.ss.android.ugc.aweme.dsp.common.api.bean.dsp;

import X.C2195781Apx;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class CollectStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectStatus[] $VALUES;
    public static final CollectStatus COLLECTED;
    public static final C2195781Apx Companion;
    public static final CollectStatus UNCOLLECTED;
    public final int statusValue;

    public static EnumEntries<CollectStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatusValue() {
        return this.statusValue;
    }

    public final boolean isCollected() {
        if (this == COLLECTED) {
            return true;
        }
        return false;
    }

    public static CollectStatus[] values() {
        return (CollectStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Apx] */
    static {
        CollectStatus collectStatus = new CollectStatus("COLLECTED", 0, 1);
        COLLECTED = collectStatus;
        CollectStatus collectStatus2 = new CollectStatus("UNCOLLECTED", 1, 0);
        UNCOLLECTED = collectStatus2;
        CollectStatus[] collectStatusArr = {collectStatus, collectStatus2};
        $VALUES = collectStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectStatusArr);
        Companion = new Object() { // from class: X.1Apx
        };
    }

    public static CollectStatus valueOf(String str) {
        return (CollectStatus) Enum.valueOf(CollectStatus.class, str);
    }

    public CollectStatus(String str, int i, int i2) {
        this.statusValue = i2;
    }
}
