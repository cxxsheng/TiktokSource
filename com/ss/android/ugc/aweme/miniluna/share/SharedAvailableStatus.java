package com.ss.android.ugc.aweme.miniluna.share;

import X.C775220UMj;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SharedAvailableStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SharedAvailableStatus[] $VALUES;
    public static final C775220UMj Companion;
    public static final SharedAvailableStatus INVISIBLE;
    public static final SharedAvailableStatus NORMAL;
    public static final SharedAvailableStatus OFFLINE_PURCHASED_DIGITAL;
    public static final SharedAvailableStatus UNPLAYABLE;
    public static final SharedAvailableStatus VISIBLE_NOT_OPERATE;
    public final int status;

    public static EnumEntries<SharedAvailableStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static SharedAvailableStatus[] values() {
        return (SharedAvailableStatus[]) $VALUES.clone();
    }

    public final boolean canPlay() {
        if (this != NORMAL && this != OFFLINE_PURCHASED_DIGITAL) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0UMj] */
    static {
        SharedAvailableStatus sharedAvailableStatus = new SharedAvailableStatus("NORMAL", 0, 0);
        NORMAL = sharedAvailableStatus;
        SharedAvailableStatus sharedAvailableStatus2 = new SharedAvailableStatus("UNPLAYABLE", 1, 10);
        UNPLAYABLE = sharedAvailableStatus2;
        SharedAvailableStatus sharedAvailableStatus3 = new SharedAvailableStatus("INVISIBLE", 2, 20);
        INVISIBLE = sharedAvailableStatus3;
        SharedAvailableStatus sharedAvailableStatus4 = new SharedAvailableStatus("VISIBLE_NOT_OPERATE", 3, 30);
        VISIBLE_NOT_OPERATE = sharedAvailableStatus4;
        SharedAvailableStatus sharedAvailableStatus5 = new SharedAvailableStatus("OFFLINE_PURCHASED_DIGITAL", 4, 40);
        OFFLINE_PURCHASED_DIGITAL = sharedAvailableStatus5;
        SharedAvailableStatus[] sharedAvailableStatusArr = {sharedAvailableStatus, sharedAvailableStatus2, sharedAvailableStatus3, sharedAvailableStatus4, sharedAvailableStatus5};
        $VALUES = sharedAvailableStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sharedAvailableStatusArr);
        Companion = new Object() { // from class: X.0UMj
        };
    }

    public static SharedAvailableStatus valueOf(String str) {
        return (SharedAvailableStatus) Enum.valueOf(SharedAvailableStatus.class, str);
    }

    public SharedAvailableStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
